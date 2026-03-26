package Windows;

import Objektuak.Erabiltzaileak.Bezeroa;
import Objektuak.Erabiltzaileak.Erabiltzailea;

import javax.swing.*;
import java.awt.*;

public class BezeroMenua extends JFrame {

    private Bezeroa bezeroa;

    public BezeroMenua(Erabiltzailea erabiltzailea) {

        this.bezeroa = new Bezeroa(erabiltzailea);

        setTitle("Bezero Menua");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Goiko panela
        JPanel topPanel = new JPanel(new BorderLayout());
        // Goikoa panelean erabiltzailea
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        // Erabiltzailearen irudia (Berez hoberana izango zen edukitzea datu basean irudi guztiak
        //Erabiltzaile bakoitzak bere irudia edukitzea, baina momentuz prototipo bat denez
        //Irudia rolaren arabera bat izango da, errazteko gauzak
        ImageIcon icon = new ImageIcon("src/argazkiak/bezeroa.png");
        Image img = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(img));
        JLabel userLabel = new JLabel("Bezeroa: " + bezeroa.getUsername());
        leftPanel.add(imageLabel);
        leftPanel.add(userLabel);

        // irten botoia
        JButton irtenButton = new JButton("Irten");
        irtenButton.addActionListener(e -> {
            new HasierakoMenua().setVisible(true);
            dispose();
        });
        topPanel.add(leftPanel, BorderLayout.WEST);
        topPanel.add(irtenButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Erdialdeko panela
        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        JButton ikusiAnimaliak = new JButton("Ikusi dauzkan animaliak");
        JButton gehituMaskota = new JButton("Maskota bat gehitu");
        JButton kenduMaskota = new JButton("Maskota kendu");
        centerPanel.add(ikusiAnimaliak);
        centerPanel.add(gehituMaskota);
        centerPanel.add(kenduMaskota);
        add(centerPanel, BorderLayout.CENTER);
        setVisible(true);
    }
}