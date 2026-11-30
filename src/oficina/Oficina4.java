package oficina;

import fnam.VentanaPrincipal;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JSlider;

public class Oficina4 extends JPanel {

    private VentanaPrincipal Ventana;
    JSlider arribaIzq;
    JSlider arribaDer;
    JSlider abajoIzq;
    JSlider abajoDer;

    public Oficina4(VentanaPrincipal ventana) {
        this.Ventana = ventana;

        setLayout(null);
        setSize(800, 600);

        JButton abajo = new JButton("abajo");
        abajo.setBounds(200, 510, 400, 50);

        abajo.addActionListener(e -> Ventana.setPantalla(1));

        arribaIzq = new JSlider(JSlider.VERTICAL, 0, 3, 3);
        arribaDer = new JSlider(JSlider.VERTICAL, 0, 3, 3);
        abajoIzq = new JSlider(JSlider.VERTICAL, 0, 3, 3);
        abajoDer = new JSlider(JSlider.VERTICAL, 0, 3, 3);

        arribaIzq.setBounds(200, 20, 80, 200);
        arribaDer.setBounds(500, 20, 80, 200);
        abajoIzq.setBounds(200, 260, 80, 200);
        abajoDer.setBounds(500, 260, 80, 200);

        arribaIzq.setEnabled(false);
        arribaDer.setEnabled(false);
        abajoIzq.setEnabled(false);
        abajoDer.setEnabled(false);

        JButton botonArribaIzq = new JButton("ajustar");
        JButton botonArribaDer = new JButton("ajustar");
        JButton botonAbajoIzq = new JButton("ajustar");
        JButton botonAbajoDer = new JButton("ajustar");

        botonArribaIzq.setBounds(200, 220, 80, 30);
        botonArribaDer.setBounds(500, 220, 80, 30);
        botonAbajoIzq.setBounds(200, 460, 80, 30);
        botonAbajoDer.setBounds(500, 460, 80, 30);

        botonArribaIzq.addActionListener(e -> {
            if (arribaIzq.getValue() < 3) {
                arribaIzq.setValue(arribaIzq.getValue() + 1);
            }
        });

        botonArribaDer.addActionListener(e -> {
            if (arribaDer.getValue() < 3) {
                arribaDer.setValue(arribaDer.getValue() + 1);
            }
        });

        botonAbajoIzq.addActionListener(e -> {
            if (abajoIzq.getValue() < 3) {
                abajoIzq.setValue(abajoIzq.getValue() + 1);
            }
        });

        botonAbajoDer.addActionListener(e -> {
            if (abajoDer.getValue() < 3) {
                abajoDer.setValue(abajoDer.getValue() + 1);
            }
        });

        add(botonArribaIzq);
        add(botonArribaDer);
        add(botonAbajoIzq);
        add(botonAbajoDer);

        add(arribaIzq);
        add(arribaDer);
        add(abajoIzq);
        add(abajoDer);

        add(abajo);
    }

    public void ataque(int r) {

        if (r == 1) {
            arribaIzq.setValue(arribaIzq.getValue() - 1);
            if (arribaIzq.getValue() == 0) {
                Ventana.juego.perder("milo","milo intentara aplastarte por arriba, vigila esas barras y no dejes que bajen");
            }
        }

        if (r == 2) {
            arribaDer.setValue(arribaDer.getValue() - 1);
            if (arribaDer.getValue() == 0) {
                Ventana.juego.perder("milo","milo intentara aplastarte por arriba, vigila esas barras y no dejes que bajen");
            }
        }

        if (r == 3) {
            abajoIzq.setValue(abajoIzq.getValue() - 1);
            if (abajoIzq.getValue() == 0) {
                Ventana.juego.perder("milo","milo intentara aplastarte por arriba, vigila esas barras y no dejes que bajen");
            }
        }

        if (r == 4) {
            abajoDer.setValue(abajoDer.getValue() - 1);
            if (abajoDer.getValue() == 0) {
                Ventana.juego.perder("milo" ,"milo intentara aplastarte por arriba, vigila esas barras y no dejes que bajen");
            }
        }
    }

}
