package Windows;

import Objektuak.Erabiltzaileak.Erabiltzailea;

import javax.swing.*;
import java.awt.*;

public class AdminMenua extends JFrame {

    private Erabiltzailea erabiltzailea;

    public AdminMenua(Erabiltzailea erabiltzailea) {

        super("Administrariaren menua");
        this.erabiltzailea = erabiltzailea;
        setLayout(new BorderLayout());
        setSize(300, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Goikoa
        JPanel goikoPanela = new JPanel(new BorderLayout());
        JLabel adminLabel = new JLabel(
                "Administratzailea: " + erabiltzailea.getUsername()
        );
        JButton logout = new JButton("Saioa itxi");
        goikoPanela.add(adminLabel, BorderLayout.WEST);
        goikoPanela.add(logout, BorderLayout.EAST);
        add(goikoPanela, BorderLayout.NORTH);

        // Erdialdeko botoiak
        JPanel erdikoZatia = new JPanel(new GridLayout(4, 1));
        JButton ikusiBotoia = new JButton("Erabiltzaileak ikusi");
        JButton gehituBotoia = new JButton("Erabiltzailea gehitu");
        JButton ezabatuBotoia = new JButton("Erabiltzailea ezabatu");
        JButton rolakEditatu = new JButton("Erabiltzaileen rolak editatu");
        erdikoZatia.add(ikusiBotoia);
        erdikoZatia.add(gehituBotoia);
        erdikoZatia.add(ezabatuBotoia);
        erdikoZatia.add(rolakEditatu);

        add(erdikoZatia, BorderLayout.CENTER);

        // LogOut egiteko
        logout.addActionListener(e -> {
            dispose();
            new SaioaHasiMenua();
        });

        setVisible(true);
    }
}