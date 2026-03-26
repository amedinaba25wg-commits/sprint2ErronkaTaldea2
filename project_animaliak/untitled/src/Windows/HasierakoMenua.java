package Windows;

import Objektuak.Erabiltzaileak.Erabiltzailea;

import javax.swing.*;
import java.awt.*;

public class HasierakoMenua extends JFrame {

    public HasierakoMenua() {

        setTitle("ZubiriAnimaliak");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Goiburua
        JLabel titulua = new JLabel("ZubiriAnimaliak", SwingConstants.CENTER);
        titulua.setFont(new Font("Arial", Font.BOLD, 24));
        titulua.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(titulua, BorderLayout.NORTH);

        // Erdikoa
        JPanel erdialdekoPanela = new JPanel();
        erdialdekoPanela.setLayout(new BoxLayout(erdialdekoPanela, BoxLayout.Y_AXIS));

        // irudia
        ImageIcon iconoOriginal = new ImageIcon(getClass().getResource("/Windows/logoa.png"));
        ImageIcon icono = new ImageIcon(
                iconoOriginal.getImage().getScaledInstance(320, 200, java.awt.Image.SCALE_SMOOTH)
        );
        JLabel imagen = new JLabel(icono);
        imagen.setAlignmentX(Component.CENTER_ALIGNMENT);

        erdialdekoPanela.add(imagen);
        erdialdekoPanela.add(Box.createRigidArea(new Dimension(0, 20)));

        // Botones
        JButton loginBotoia = new JButton("Saioa hasi");
        JButton erregistratuBotoia = new JButton("erregistratu");
        JButton gonbidatuBotoia = new JButton("Gonbidatua bezala sartu");

        loginBotoia.setAlignmentX(Component.CENTER_ALIGNMENT);
        erregistratuBotoia.setAlignmentX(Component.CENTER_ALIGNMENT);
        gonbidatuBotoia.setAlignmentX(Component.CENTER_ALIGNMENT);

        erdialdekoPanela.add(loginBotoia);
        erdialdekoPanela.add(Box.createRigidArea(new Dimension(0, 10)));
        erdialdekoPanela.add(erregistratuBotoia);
        erdialdekoPanela.add(Box.createRigidArea(new Dimension(0, 10)));
        erdialdekoPanela.add(gonbidatuBotoia);

        add(erdialdekoPanela, BorderLayout.CENTER);

        // Loginarekin konexioak
        loginBotoia.addActionListener(e -> {
            new SaioaHasiMenua();
            dispose();
        });
        erregistratuBotoia.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Erregistratzeko botoia oraindik erakitzen daude");
        });

        gonbidatuBotoia.addActionListener(e -> {

            Erabiltzailea gonbidatua = new Erabiltzailea(
                    0,
                    "Gonbidatua",
                    null,
                    "user"
            );

            new UserMenua(gonbidatua).setVisible(true);
            dispose();
        });
    }
}
