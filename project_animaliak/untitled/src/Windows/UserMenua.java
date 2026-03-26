package Windows;

import Konexioa.DBkonexioa;
import Objektuak.Erabiltzaileak.Erabiltzailea;

import javax.swing.*;
import java.awt.*;

public class UserMenua extends JFrame {

    private Erabiltzailea erabiltzailea;

    public UserMenua(Erabiltzailea erabiltzailea) {

        this.erabiltzailea = erabiltzailea;
        setTitle("Zubiri Animaliak");
        setSize(500, 400);
        setResizable(false);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Goikoa
        JPanel goikoPanela = new JPanel(new BorderLayout());

        // goiko profilare erabiltzailearena
        JPanel profila = new JPanel(new FlowLayout(FlowLayout.LEFT));

        ImageIcon icon = new ImageIcon(
                getClass().getResource("/argazkiak/erabiltzailea.png")
        );
        Image scaled = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        JLabel argazkiaLabel = new JLabel(new ImageIcon(scaled));

        JLabel izena = new JLabel(erabiltzailea != null ? erabiltzailea.getUsername() : "gonbidatua");

        profila.add(argazkiaLabel);
        profila.add(izena);

        goikoPanela.add(profila, BorderLayout.WEST);

        // Bueltatu botoia
        JButton bueltatu = new JButton("Bueltatu");
        bueltatu.addActionListener(e -> {
            new HasierakoMenua().setVisible(true);
            dispose();
        });
        JPanel eskubiPanela = new JPanel();
        eskubiPanela.add(bueltatu);
        goikoPanela.add(eskubiPanela, BorderLayout.EAST);
        add(goikoPanela, BorderLayout.NORTH);

        // Erdialdeko botoiak
        JPanel center = new JPanel();
        center.setLayout(new GridLayout(2, 1, 10, 10));

        JButton allAnimals = new JButton("Animali guztien zerrenda");
        JButton petsOnly = new JButton("bakarrik maskotak ikusi");

        center.add(allAnimals);
        center.add(petsOnly);

        add(center, BorderLayout.CENTER);

        // Datu basearen akzoiak
        DBkonexioa db = new DBkonexioa();

        allAnimals.addActionListener(e -> {
            java.util.List<Objektuak.Espeziea> lista = db.getEspecies(false);
            taulaErakutsi(lista);
        });

        petsOnly.addActionListener(e -> {
            java.util.List<Objektuak.Espeziea> lista = db.getEspecies(true);
            taulaErakutsi(lista);
        });

        setVisible(true);
    }

    private void taulaErakutsi(java.util.List<Objektuak.Espeziea> lista) {

        String[] zutabeak = {"Izen zientifikoa", "Izen arrunta", "Bizi iraupena", "Dieta", "Egoera"};

        javax.swing.table.DefaultTableModel modeloa =
                new javax.swing.table.DefaultTableModel(zutabeak, 0);

        for (Objektuak.Espeziea e : lista) {
            Object[] fila = {
                    e.getIzenZientifikoa(),
                    e.getIzenArrunta(),
                    e.getBiziIraupena(),
                    e.getDietType(),
                    e.getDomesticationStatus()
            };
            modeloa.addRow(fila);
        }

        JTable taula = new JTable(modeloa);
        JScrollPane scroll = new JScrollPane(taula);

        JFrame leihoa = new JFrame("Animaliak");
        leihoa.setSize(600, 400);
        leihoa.add(scroll);
        leihoa.setLocationRelativeTo(null);
        leihoa.setVisible(true);
    }
}