package oficina;

import javax.swing.*;
import fnam.VentanaPrincipal;
import java.awt.Graphics;

public class Oficina1 extends JPanel {

    private JLabel labelD;
    private JLabel labelI;
    private VentanaPrincipal Ventana;
    public boolean puertaD = false;
    public boolean puertaI = false;
    public JLabel hora;
    public JLabel energia;

    public boolean livi = false;
    public boolean caro = false;
    public boolean ude=false;

    public String puertaAbierta
            = " abierto\n"
            + " ██████████████\n"
            + " ██████████████\n"
            + " ██████████████\n"
            + " ██████████████\n"
            + " ██████████████\n"
            + " ██████████████\n"
            + " ██████████████\n"
            + " ██████████████\n"
            + " ██████████████\n";

    String alguienEnPuerta
            = " abierto\n"
            + " ██████████████\n"
            + " ██████████████\n"
            + " ██████  ██████\n"
            + " ██████ (• •)██\n"
            + " ██████ /█ ████\n"
            + " ██████  █ ████\n"
            + " ██████ / \\████\n"
            + " ██████████████\n"
            + " ██████████████\n";

    String puertaCerrada
            = " Cerrado\n"
            + " ██████████████ \n"
            + " █ ██ ████ ██ ██ \n"
            + " █ ██ ████ ██ ██ \n"
            + " ██████████████ \n"
            + " █ ██ ████ ██ ██ \n"
            + " █ ██ ████ ██ ██ \n"
            + " ██████████████ \n"
            + " █ ██ ████ ██ ██ \n"
            + " ██████████████ \n";

    public String puertaactualD = puertaAbierta;
    public String puertaactualI = puertaAbierta;

    public Oficina1(VentanaPrincipal ventana) {
        this.Ventana = ventana;

        setLayout(null);
        setSize(800, 600);

        JButton izquierda = new JButton("<-");
        izquierda.setBounds(0, 60, 50, 400);

        JButton derecha = new JButton("->");
        derecha.setBounds(735, 60, 50, 400);

        JButton arriba = new JButton("arriba");
        arriba.setBounds(200, 0, 400, 50);

        JButton abajo = new JButton("abajo");
        abajo.setBounds(200, 510, 400, 50);

        labelD = new JLabel("<html><pre>" + puertaAbierta + "</pre></html>");
        labelD.setBounds(400, 100, 300, 300);
        labelI = new JLabel("<html><pre>" + puertaAbierta + "</pre></html>");
        labelI.setBounds(200, 100, 300, 300);

        JButton botonD = new JButton("Cambiar");
        botonD.setBounds(400, 350, 120, 40);
        JButton botonI = new JButton("Cambiar");
        botonI.setBounds(200, 350, 120, 40);

        botonD.addActionListener(e -> cambiarEstadoD());
        botonI.addActionListener(e -> cambiarEstadoI());

        izquierda.addActionListener(e -> Ventana.setPantalla(3));
        derecha.addActionListener(e -> Ventana.setPantalla(2));
        arriba.addActionListener(e -> Ventana.setPantalla(4));
        abajo.addActionListener(e -> {
            Ventana.setPantalla(5);
            Ventana.escondido = true;
        });

        hora = new JLabel("12 am");
        hora.setBounds(750, 10, 200, 30);
        add(hora);

        energia = new JLabel("12 am");
        energia.setBounds(20, 10, 200, 30);
        add(energia);

        add(izquierda);
        add(derecha);
        add(arriba);
        add(abajo);

        add(botonD);
        add(botonI);
        add(labelD);
        add(labelI);
    }

    private void cambiarEstadoD() {
        if (!puertaD) {
            labelD.setText("<html><pre>" + puertaCerrada + "</pre></html>");
            puertaD = true;
        } else {
            labelD.setText("<html><pre>" + puertaactualD + "</pre></html>");
            puertaD = false;
        }
    }

    private void cambiarEstadoI() {
        if (!puertaI) {
            labelI.setText("<html><pre>" + puertaCerrada + "</pre></html>");
            puertaI = true;

        } else {
            labelI.setText("<html><pre>" + puertaactualI + "</pre></html>");
            puertaI = false;
        }
    }

    public void AtaqueD() {
        puertaactualD = alguienEnPuerta;
        if (!puertaD) {
            labelD.setText("<html><pre>" + puertaactualD + "</pre></html>");
        }
    }

    public void AtaqueI() {
        puertaactualI = alguienEnPuerta;
        if (!puertaI) {
            labelI.setText("<html><pre>" + puertaactualI + "</pre></html>");
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
    }
}
