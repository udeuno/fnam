package fnam;

import java.awt.CardLayout;
import javax.swing.JFrame;

import javax.swing.JPanel;
import oficina.*;

public class VentanaPrincipal extends JFrame {

    private CardLayout card;
    private JPanel contenedor;
    public Juego juego;
    public Oficina1 Ofi1;
    public Oficina2 Ofi2;
    public Oficina3 Ofi3;
    public Oficina4 Ofi4;
    public Oficina5 Ofi5;
    public boolean escondido=false;

    public int pantalla = 1;

    public VentanaPrincipal(Juego juego) {
        this.juego = juego;

        Ofi1 = new Oficina1(this);
        Ofi2 = new Oficina2(this);
        Ofi3 = new Oficina3(this);
        Ofi4 = new Oficina4(this);
        Ofi5 = new Oficina5(this);

        setTitle("oficina");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        card = new CardLayout();
        contenedor = new JPanel(card);

        contenedor.add(Ofi1, "1");
        contenedor.add(Ofi2, "2");
        contenedor.add(Ofi3, "3");
        contenedor.add(Ofi4, "4");
        contenedor.add(Ofi5, "5");

        add(contenedor);

        setVisible(true);
    }

    public void setPantalla(int pantalla) {
        card.show(contenedor, String.valueOf(pantalla));
    }
}
