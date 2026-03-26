package Windows;

import Konexioa.DBkonexioa;
import Objektuak.Erabiltzaileak.Erabiltzailea;
import Objektuak.Erabiltzaileak.Zoologoa;
import Objektuak.Espeziea;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ZoologoMenua extends JFrame {

    private Zoologoa zoologoa;
    private Erabiltzailea erabiltzailea;
    private DBkonexioa db;

    public ZoologoMenua(Erabiltzailea erabiltzailea) {

        this.erabiltzailea = erabiltzailea;
        this.zoologoa = new Zoologoa(erabiltzailea);
        this.db = new DBkonexioa();

        setTitle("Zoologo Menua");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Goiko panela
        JPanel topPanel = new JPanel(new BorderLayout());

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        ImageIcon icon = new ImageIcon(getClass().getResource("/argazkiak/zoologoa.png"));
        Image img = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(img));

        JLabel userLabel = new JLabel("Zoologoa: " + zoologoa.getUsername());

        leftPanel.add(imageLabel);
        leftPanel.add(userLabel);

        JButton irtenButton = new JButton("Irten");
        irtenButton.addActionListener(e -> {
            new HasierakoMenua().setVisible(true);
            dispose();
        });

        topPanel.add(leftPanel, BorderLayout.WEST);
        topPanel.add(irtenButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Erdialdeko botoiak
        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 10, 10));

        JButton listaOsoaButton = new JButton("Ikusi espezien lista osoa");
        JButton nireEspezieakButton = new JButton("Ikusi dagozkion espezieak");

        centerPanel.add(listaOsoaButton);
        centerPanel.add(nireEspezieakButton);

        add(centerPanel, BorderLayout.CENTER);

        // Ekintzak

        // Espezie guztiak
        listaOsoaButton.addActionListener(e -> {
            List<Espeziea> lista = db.getEspecies(false);
            taulaErakutsi(lista);
        });

        // Nire espezieak (CRUD)
        nireEspezieakButton.addActionListener(e -> {
            mostrarPanelEspecies();
        });

        setVisible(true);
    }

    // Taula erakutsi
    private void taulaErakutsi(List<Espeziea> lista) {

        String[] zutabeak = {"Zientifikoa", "Arrunta", "Bizi iraupena", "Dieta", "Domestikazioa", "Genus ID"};

        javax.swing.table.DefaultTableModel modeloa =
                new javax.swing.table.DefaultTableModel(zutabeak, 0);

        for (Espeziea e : lista) {
            Object[] fila = {
                    e.getIzenZientifikoa(),
                    e.getIzenArrunta(),
                    e.getBiziIraupena(),
                    e.getDietType(),
                    e.getDomesticationStatus(),
                    e.getGenus()
            };
            modeloa.addRow(fila);
        }

        JTable taula = new JTable(modeloa);
        JScrollPane scroll = new JScrollPane(taula);

        JDialog dialog = new JDialog(this, "Espezien lista", true);
        dialog.setSize(600, 400);
        dialog.add(scroll);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    // CRUD panela (nire espezieak)
    private void mostrarPanelEspecies() {

        JDialog dialog = new JDialog(this, "Nire espezieak", true);
        dialog.setSize(700, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        // Zutabeak
        String[] zutabeak = {
                "Zientifikoa",
                "Arrunta",
                "Bizi iraupena",
                "Dieta",
                "Domestikazioa",
                "Genus ID"
        };

        javax.swing.table.DefaultTableModel modeloa =
                new javax.swing.table.DefaultTableModel(zutabeak, 0);

        // DATUAK (zure metodo berdina erabiliz)
        List<Espeziea> lista =
                db.getEspeciesByZoologo(erabiltzailea.getId_erabiltzailea());

        for (Espeziea e : lista) {
            Object[] fila = {
                    e.getIzenZientifikoa(),
                    e.getIzenArrunta(),
                    e.getBiziIraupena(),
                    e.getDietType(),
                    e.getDomesticationStatus(),
                    e.getGenus()
            };
            modeloa.addRow(fila);
        }

        JTable taula = new JTable(modeloa);
        JScrollPane scroll = new JScrollPane(taula);

        // =========================
        // BOTONES
        // =========================
        JPanel panelBotones = new JPanel();

        JButton addButton = new JButton("+");
        JButton removeButton = new JButton("-");
        JButton editButton = new JButton("Editatu");

        // GEHITU
        addButton.addActionListener(e -> {

            String izenZientifikoa = JOptionPane.showInputDialog("Izen zientifikoa:");
            String izenArrunta = JOptionPane.showInputDialog("Izen arrunta:");

            if (izenZientifikoa != null && izenArrunta != null &&
                    !izenZientifikoa.isEmpty() && !izenArrunta.isEmpty()) {

                db.insertEspecie(
                        izenZientifikoa,
                        izenArrunta,
                        erabiltzailea.getId_erabiltzailea()
                );

                dialog.dispose();
                mostrarPanelEspecies();
            }
        });

        // EZABATU
        removeButton.addActionListener(e -> {
            int fila = taula.getSelectedRow();

            if (fila != -1) {
                String scientificName = (String) taula.getValueAt(fila, 0);

                db.deleteEspecie(scientificName);

                modeloa.removeRow(fila);
            }
        });

        // EDITATU
        editButton.addActionListener(e -> {
            int fila = taula.getSelectedRow();

            if (fila != -1) {
                String scientificName = (String) taula.getValueAt(fila, 0);
                String unekoa = (String) taula.getValueAt(fila, 1);

                String berria = JOptionPane.showInputDialog("Izen berria:", unekoa);

                if (berria != null && !berria.isEmpty()) {
                    db.updateEspecie(scientificName, berria);

                    modeloa.setValueAt(berria, fila, 1);
                }
            }
        });

        panelBotones.add(addButton);
        panelBotones.add(removeButton);
        panelBotones.add(editButton);

        dialog.add(scroll, BorderLayout.CENTER);
        dialog.add(panelBotones, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }
}