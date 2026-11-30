package fnam;

import fnam.VentanaCamaras;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class camara_base extends JPanel {

    private VentanaCamaras Ventana;
    public boolean Eluz = false;
    int camara;
    int grupo;
    public String Nombre;
    JLabel luz = new JLabel("");

    public boolean milo;
    public boolean ude;
    public boolean derek;
    public boolean livi;
    public boolean caro;

    JLabel lmilo;
    JLabel lude;
    JLabel lderek;
    JLabel llivi;
    JLabel lcaro;

    public camara_base(VentanaCamaras ventana, String ubicacion, int camara, int grupo, boolean milo, boolean ude, boolean derek, boolean livi, boolean caro) {
        this.Ventana = ventana;
        this.grupo = grupo;
        this.Nombre = ubicacion;
        this.camara = camara;
        this.milo = milo;
        this.ude = ude;
        this.derek = derek;
        this.livi = livi;
        this.caro = caro;

        setLayout(null);
        setSize(800, 600);

        ImageIcon iconoOriginal = new ImageIcon(getClass().getResource("/Recursos/mapaFnam.png"));
        Image imagenEscalada = iconoOriginal.getImage()
                .getScaledInstance(200, 175, Image.SCALE_SMOOTH);

        JLabel mapa = new JLabel(new ImageIcon(imagenEscalada));
        mapa.setBounds(550, 350, 200, 175);
        add(mapa);

        JButton camara01 = new JButton("");
        JButton camara02 = new JButton("");
        JButton camara03 = new JButton("");
        JButton camara04 = new JButton("");
        JButton camara05 = new JButton("");
        JButton camara06 = new JButton("");
        JButton camara07 = new JButton("");
        JButton camara08 = new JButton("");
        JButton camara09 = new JButton("");
        JButton camara10 = new JButton("");
        JButton camara11 = new JButton("");
        JButton camara12 = new JButton("");

        camara01.setText(null);
        camara02.setText(null);
        camara03.setText(null);
        camara04.setText(null);
        camara05.setText(null);
        camara06.setText(null);
        camara07.setText(null);
        camara08.setText(null);
        camara09.setText(null);
        camara10.setText(null);
        camara11.setText(null);
        camara12.setText(null);

        ImageIcon cam01 = new ImageIcon(getClass().getResource("/Recursos/cams/cam01.png"));

        camara01.setIcon(cam01);
        camara02.setIcon(cam01);
        camara03.setIcon(cam01);
        camara04.setIcon(cam01);
        camara05.setIcon(cam01);
        camara06.setIcon(cam01);
        camara07.setIcon(cam01);
        camara08.setIcon(cam01);
        camara09.setIcon(cam01);
        camara10.setIcon(cam01);
        camara11.setIcon(cam01);
        camara12.setIcon(cam01);

        camara01.setBounds(710, 475, 40, 25);
        camara02.setBounds(680, 510, 40, 25);
        camara03.setBounds(680, 420, 40, 25);
        camara04.setBounds(620, 460, 40, 25);
        camara05.setBounds(710, 360, 40, 25);
        camara06.setBounds(660, 350, 40, 25);
        camara07.setBounds(600, 360, 40, 25);
        camara08.setBounds(565, 400, 40, 25);
        camara09.setBounds(555, 350, 40, 25);
        camara10.setBounds(520, 400, 40, 25);
        camara11.setBounds(565, 430, 40, 25);
        camara12.setBounds(530, 460, 40, 25);

        camara01.setOpaque(false);
        camara02.setOpaque(false);
        camara03.setOpaque(false);
        camara04.setOpaque(false);
        camara05.setOpaque(false);
        camara06.setOpaque(false);
        camara07.setOpaque(false);
        camara08.setOpaque(false);
        camara09.setOpaque(false);
        camara10.setOpaque(false);
        camara11.setOpaque(false);
        camara12.setOpaque(false);

        camara01.setContentAreaFilled(false);
        camara02.setContentAreaFilled(false);
        camara03.setContentAreaFilled(false);
        camara04.setContentAreaFilled(false);
        camara05.setContentAreaFilled(false);
        camara06.setContentAreaFilled(false);
        camara07.setContentAreaFilled(false);
        camara08.setContentAreaFilled(false);
        camara09.setContentAreaFilled(false);
        camara10.setContentAreaFilled(false);
        camara11.setContentAreaFilled(false);
        camara12.setContentAreaFilled(false);

        camara01.addActionListener(e -> Ventana.setPantalla(1));
        camara02.addActionListener(e -> Ventana.setPantalla(2));
        camara03.addActionListener(e -> Ventana.setPantalla(3));
        camara04.addActionListener(e -> Ventana.setPantalla(4));
        camara05.addActionListener(e -> Ventana.setPantalla(5));
        camara06.addActionListener(e -> Ventana.setPantalla(6));
        camara07.addActionListener(e -> Ventana.setPantalla(7));
        camara08.addActionListener(e -> Ventana.setPantalla(8));
        camara09.addActionListener(e -> Ventana.setPantalla(9));
        camara10.addActionListener(e -> Ventana.setPantalla(10));
        camara11.addActionListener(e -> Ventana.setPantalla(11));
        camara12.addActionListener(e -> Ventana.setPantalla(12));

        add(camara01);
        add(camara02);
        add(camara03);
        add(camara04);
        add(camara05);
        add(camara06);
        add(camara07);
        add(camara08);
        add(camara09);
        add(camara10);
        add(camara11);
        add(camara12);

        lmilo = new JLabel("");
        lude = new JLabel("");
        lderek = new JLabel("");
        llivi = new JLabel("");
        lcaro = new JLabel("");

        lmilo.setBounds(10, 100, 200, 30);
        lude.setBounds(10, 130, 200, 30);
        lderek.setBounds(10, 160, 200, 30);
        llivi.setBounds(10, 190, 200, 30);
        lcaro.setBounds(10, 220, 200, 30);

        add(lmilo);
        add(lude);
        add(lderek);
        add(llivi);
        add(lcaro);

        JLabel label = new JLabel(ubicacion);
        label.setBounds(10, 10, 200, 30);
        add(label);

        luz.setBounds(10, 40, 200, 30);
        add(luz);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        comprobacion_dibujo();
    }

    public void comprobacion_dibujo() {
        if (grupo == 1) {
            Eluz = Ventana.juego.luz1;
        } else if (grupo == 2) {
            Eluz = Ventana.juego.luz2;
        } else if (grupo == 3) {
            Eluz = Ventana.juego.luz3;
        }

        if (Eluz == true) {
            luz.setText("hay luz");
            dibujar_gente();
        } else {
            luz.setText("no hay luz");
            lmilo.setText("");
            lude.setText("");
            lderek.setText("");
            llivi.setText("");
            lcaro.setText("");
        }
    }

    public void dibujar_gente() {
        if (milo) {
            lmilo.setText("milo esta aqui");
        } else {
            lmilo.setText("");
        }

        if (ude) {
            lude.setText("ude esta aqui");
        } else {
            lude.setText("");
        }

        if (derek) {
            lderek.setText("derek esta aqui");
        } else {
            lderek.setText("");
        }

        if (livi) {
            llivi.setText("livi esta aqui");
        } else {
            llivi.setText("");
        }

        if (caro) {
            lcaro.setText("caro esta aqui");
        } else {
            lcaro.setText("");
        }
    }

}
