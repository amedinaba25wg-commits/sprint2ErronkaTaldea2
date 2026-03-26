package Windows;

import Konexioa.DBkonexioa;
import Objektuak.Erabiltzaileak.Erabiltzailea;

import javax.swing.*;
import java.awt.*;

public class SaioaHasiMenua extends JFrame {

    public SaioaHasiMenua() {
        super("Animaliak saioa hasi");

        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(350, 250);
        setLocationRelativeTo(null);
        //Goikoa
        JPanel goiburua = new JPanel();
        JLabel titulua = new JLabel("Saioa hasi");
        goiburua.add(titulua);
        add(goiburua, BorderLayout.NORTH);

        //Erdialdeko panela
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        JTextField txtErabiltzailea = new JTextField();
        txtErabiltzailea.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        JPasswordField txtPasahitza = new JPasswordField();
        txtPasahitza.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        panel.add(new JLabel("Erabiltzailea:"));
        panel.add(txtErabiltzailea);
        panel.add(Box.createVerticalStrut(10));
        panel.add(new JLabel("Pasahitza:"));
        panel.add(txtPasahitza);
        add(panel, BorderLayout.CENTER);

        // Beheko botoiak
        JPanel botoiak = new JPanel(new FlowLayout());
        JButton loginBtn = new JButton("Saioa hasi");
        JButton bueltatuBtn = new JButton("Bueltatu");
        botoiak.add(loginBtn);
        botoiak.add(bueltatuBtn);
        add(botoiak, BorderLayout.SOUTH);

        // Logeatzeko
        loginBtn.addActionListener(e -> {

            String erabiltzailea = txtErabiltzailea.getText();
            String pasahitza = new String(txtPasahitza.getPassword());
            DBkonexioa db = new DBkonexioa();
            Erabiltzailea user = db.login(erabiltzailea, pasahitza);
            if (user != null) {
                JOptionPane.showMessageDialog(this,
                        "Ongi etorri: " + user.getUsername());

                if ("admin".equals(user.getMota())) {
                    new AdminMenua(user);
                }
                else if ("zoologist".equals(user.getMota())) {
                    new ZoologoMenua(user);
                }
                else if ("bezero".equals(user.getMota())) {
                    new BezeroMenua(user);
                }
                else {
                    Erabiltzailea gonbidatua = new Erabiltzailea(
                            0,
                            "Gonbidatua",
                            null,
                            "user"
                    );
                    new UserMenua(gonbidatua);
                }
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Erabiltzailea edo pasahitza okerra");
            }
        });

        // BUELTATU Botoia
        bueltatuBtn.addActionListener(e -> {
            new HasierakoMenua().setVisible(true);
            dispose();
        });

        setVisible(true);
    }
}