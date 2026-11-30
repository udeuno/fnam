package fnam;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class selector extends JFrame {

    public selector() {

        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.setLayout(
                new BorderLayout());

        // Texto superior
        JLabel titulo = new JLabel("Elige que noche jugar", SwingConstants.CENTER);

        titulo.setFont(
                new Font("Arial", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        // Panel de botones
        JPanel botones = new JPanel();

        botones.setLayout(
                new GridLayout(4, 2, 10, 10));

        JButton n1 = new JButton("Noche 1");
        JButton n2 = new JButton("Noche 2");
        JButton n3 = new JButton("Noche 3");
        JButton n4 = new JButton("Noche 4");
        JButton n5 = new JButton("Noche 5");
        JButton n6 = new JButton("Noche 6");
        JButton custom = new JButton("Custom");

        n1.addActionListener(e -> noche1());
        n2.addActionListener(e -> noche2());
        n3.addActionListener(e -> noche3());
        n4.addActionListener(e -> noche4());
        n5.addActionListener(e -> noche5());
        n6.addActionListener(e -> noche6());
        custom.addActionListener(e -> custom());

        botones.add(n1);
        botones.add(n2);
        botones.add(n3);
        botones.add(n4);
        botones.add(n5);
        botones.add(n6);
        botones.add(custom);

        panel.add(botones, BorderLayout.CENTER);

        add(panel);

        setVisible(true);
    }

    private void noche1() {
        new Juego(0, 7, 5, 0, 0, 1);
        dispose();
    }


    private void noche2() {
        new Juego(4, 10, 8, 0, 0, 2);
        dispose();
    }

    private void noche3() {
        new Juego(6, 13, 11, 10, 0, 3);
        dispose();
    }

    private void noche4() {
        new Juego(8, 15, 13, 12, 13, 4);
        dispose();
    }

    private void noche5() {
        new Juego(10, 17, 15, 14, 15, 5);
        dispose();
    }

    private void noche6() {
        new Juego(12, 19, 17, 16, 17, 6);
        dispose();
    }

    private void custom() {
        new SelectorPersonajes();
        dispose();
    }
}
