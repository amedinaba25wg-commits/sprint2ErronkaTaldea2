package Datuak;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatuBasea {

    // Orakle
    // Datuak
    private static final String ORACLE_HOST = "POD";
    private static final String ORACLE_PORTUA = "1521";
    private static final String ORACLE_SERBITZUA = "G68775243B6E1BA_ZUBIRIMANTEO2026_low.adb.oraclecloud.com";    // ej: XEPDB1
    private static final String ORACLE_ERABILTZAILEA = "Team02_01_25_26";
    private static final String ORACLE_PASAHITZA = "ZubiriManteo2026";

    //URL sortu
    private static final String ORACLE_URL =
            "jdbc:oracle:thin:@//" + ORACLE_HOST + ":" + ORACLE_PORTUA + "/" + ORACLE_SERBITZUA;

    public static Connection getOracleConnection() throws SQLException {
        return DriverManager.getConnection(ORACLE_URL, ORACLE_ERABILTZAILEA, ORACLE_PASAHITZA);
    }

    // MY SQL lokala
    private static final String MYSQL_URL = "jdbc:mysql://localhost:3306/species";
    private static final String MYSQL_ERABILTZAILEA = "root";
    private static final String MYSQL_PASAHITZA = "root";

    public static Connection getMySQLConnection() throws SQLException {
        return DriverManager.getConnection(MYSQL_URL, MYSQL_ERABILTZAILEA, MYSQL_PASAHITZA);
    }
}