package fnam;


import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class VentanaCamaras extends JFrame {

    public Juego juego;
    int camara = 1;
    private CardLayout card;
    public JPanel contenedor;

    public camara_base cam1;
    public camara_base cam2;
    public camara_base cam3;
    public camara_base cam4;
    public camara_base cam5;
    public camara_base cam6;
    public camara_base cam7;
    public camara_base cam8;
    public camara_base cam9;
    public camara_base cam10;
    public camara_base cam11;
    public camara_base cam12;

    public VentanaCamaras(Juego juego) {
        this.juego = juego;

        cam1 = new camara_base(this, "escenario", 1, 3, true,true,true,false,false);
        cam2 = new camara_base(this, "entrada", 2, 3, false,false,false,false,false);
        cam3 = new camara_base(this, "mesas", 3, 3, false,false,false,false,false);
        
        cam4 = new camara_base(this, "pasillo derecho", 4, 1, false,false,false,false,false);
        cam5 = new camara_base(this, "zona de juegos", 5, 3, false,false,false,false,false);
        cam6 = new camara_base(this, "grieta del maricon", 6, 3, false,false,false,true,true);
        
        cam7 = new camara_base(this, "arcade", 7, 3, false,false,false,false,false);
        cam8 = new camara_base(this, "zona de limpieza", 8, 2, false,false,false,false,false);
        cam9 = new camara_base(this, "cocina", 9, 2, false,false,false,false,false);
        
        cam10 = new camara_base(this, "pasillo del personal", 10, 1, false,false,false,false,false);
        cam11 = new camara_base(this, "partes y servicios", 11, 2, false,false,false,false,false);
        cam12 = new camara_base(this, "pasillo izquierdo", 12, 1, false,false,false,false,false);

        setTitle("Camaras");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        card = new CardLayout();
        contenedor = new JPanel(card);

        contenedor.add(cam1, "1");
        contenedor.add(cam2, "2");
        contenedor.add(cam3, "3");
        contenedor.add(cam4, "4");
        contenedor.add(cam5, "5");
        contenedor.add(cam6, "6");
        contenedor.add(cam7, "7");
        contenedor.add(cam8, "8");
        contenedor.add(cam9, "9");
        contenedor.add(cam10, "10");
        contenedor.add(cam11, "11");
        contenedor.add(cam12, "12");

        add(contenedor);

        setVisible(true);
    }

    public void setPantalla(int pantalla) {
        card.show(contenedor, String.valueOf(pantalla));
    }
}
