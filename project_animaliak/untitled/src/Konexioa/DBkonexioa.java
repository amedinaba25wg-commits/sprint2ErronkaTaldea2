package Konexioa;

import Objektuak.Erabiltzaileak.Erabiltzailea;

import java.sql.*;

public class DBkonexioa {

    String projectDir = System.getProperty("user.dir").replace("\\", "/");
    final private String DB_URL = "jdbc:oracle:thin:@zubirimanteo2026_high?TNS_ADMIN=" + projectDir + "/wallet";
    final private String DB_ERABILTZAILEA = "TEAM02_01_25_26";
    final private String DB_PASAHITZA = "ZubiriManteo2026";

    private Connection kon;

    public DBkonexioa() {
        try {
            System.out.println("Datu basean sartzen...");
            kon = DriverManager.getConnection(DB_URL, DB_ERABILTZAILEA, DB_PASAHITZA);
            System.out.println("Konexioa eginda!");
        } catch (SQLException e) {
            System.out.println("Errorea datu basera konektatzean: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void itxi() {
        try {
            if (kon != null) {
                kon.close();
                System.out.println("Datu basetik deskonektatuta.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Erabiltzailea login(String username, String password) {

        String sql = "SELECT USER_ID, USERNAME, PASSWORD, ROLE FROM USERS WHERE USERNAME = ? AND PASSWORD = ?";

        try (PreparedStatement ps = kon.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String role = rs.getString("ROLE");
                if (role != null) role = role.trim();

                return new Erabiltzailea(
                        rs.getInt("USER_ID"),
                        rs.getString("USERNAME"),
                        rs.getString("PASSWORD"),
                        role
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public Connection getKon() {
        return kon;
    }

    // ==========================================
    // ESPEZIE GUZTIAK
    // ==========================================
    public java.util.List<Objektuak.Espeziea> getEspecies(boolean bakarrikDomestic) {

        java.util.List<Objektuak.Espeziea> lista = new java.util.ArrayList<>();

        String sql = bakarrikDomestic
                ? "SELECT * FROM SPECIES WHERE DOMESTICATION_STATUS = 'Domestic'"
                : "SELECT * FROM SPECIES";

        try (PreparedStatement ps = kon.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Objektuak.Espeziea e = new Objektuak.Espeziea(
                        rs.getString("SCIENTIFIC_NAME"),
                        rs.getString("GENUS_ID"),
                        rs.getString("SCIENTIST_ID")
                );

                e.setIzenArrunta(rs.getString("COMMON_NAME"));
                e.setBiziIraupena(rs.getInt("AVG_LIFE_SPAN"));
                e.setDietType(rs.getString("DIET_TYPE"));
                e.setDomesticationStatus(rs.getString("DOMESTICATION_STATUS"));

                lista.add(e);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ==========================================
    // ZOOLOGOAREN ESPEZIEAK
    // ==========================================
    public java.util.List<Objektuak.Espeziea> getEspeciesByZoologo(int userId) {

        java.util.List<Objektuak.Espeziea> lista = new java.util.ArrayList<>();

        String sql = "SELECT * FROM SPECIES WHERE SCIENTIST_ID = ?";

        try (PreparedStatement ps = kon.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Objektuak.Espeziea e = new Objektuak.Espeziea(
                        rs.getString("SCIENTIFIC_NAME"),
                        rs.getString("GENUS_ID"),
                        rs.getString("SCIENTIST_ID")
                );

                e.setIzenArrunta(rs.getString("COMMON_NAME"));
                e.setBiziIraupena(rs.getInt("AVG_LIFE_SPAN"));
                e.setDietType(rs.getString("DIET_TYPE"));
                e.setDomesticationStatus(rs.getString("DOMESTICATION_STATUS"));

                lista.add(e);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ==========================================
    // INSERT
    // ==========================================
    public void insertEspecie(String scientificName, String izenArrunta, int scientistId) {

        String sql = "INSERT INTO SPECIES (SCIENTIFIC_NAME, COMMON_NAME, SCIENTIST_ID) VALUES (?, ?, ?)";

        try (PreparedStatement ps = kon.prepareStatement(sql)) {

            ps.setString(1, scientificName);
            ps.setString(2, izenArrunta);  // ← ahora sí existe
            ps.setInt(3, scientistId);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ==========================================
    // DELETE
    // ==========================================
    public void deleteEspecie(String scientificName) {

        String sql = "DELETE FROM SPECIES WHERE SCIENTIFIC_NAME = ?";

        try (PreparedStatement ps = kon.prepareStatement(sql)) {

            ps.setString(1, scientificName);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ==========================================
    // UPDATE
    // ==========================================
    public void updateEspecie(String scientificName, String izenArruntaBerria) {

        String sql = "UPDATE SPECIES SET COMMON_NAME = ? WHERE SCIENTIFIC_NAME = ?";

        try (PreparedStatement ps = kon.prepareStatement(sql)) {

            ps.setString(1, izenArruntaBerria);
            ps.setString(2, scientificName);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}