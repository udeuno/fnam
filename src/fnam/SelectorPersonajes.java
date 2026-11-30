package fnam;

import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import sun.java2d.Disposer;

public class SelectorPersonajes {

    // Variables
    int livi = 0, caro = 0, derek = 0, milo = 0, ude = 0;

    public SelectorPersonajes() {

        JFrame ventana = new JFrame("Selector");
        ventana.setSize(400, 400);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));

        panel.add(crearFila("livi"));
        panel.add(crearFila("caro"));
        panel.add(crearFila("derek"));
        panel.add(crearFila("milo"));
        panel.add(crearFila("ude"));

        JButton jugar = new JButton("Jugar");
        jugar.addActionListener(e -> {
            new Juego(derek, livi, caro, milo, ude, 6);
            ventana.dispose();
        });

        panel.add(jugar);

        ventana.add(panel);
        ventana.setVisible(true);
    }

    private JPanel crearFila(String nombre) {

        JPanel fila = new JPanel(new FlowLayout());

        JLabel nombreLabel = new JLabel(nombre);
        JLabel valorLabel = new JLabel("0");

        JButton mas = new JButton("+");
        JButton menos = new JButton("-");

        // EVENTOS con variables reales
        mas.addActionListener(e -> {
            int valor = getValor(nombre);

            if (valor < 20) {
                valor++;
                setValor(nombre, valor);
                valorLabel.setText(String.valueOf(valor));
            }
        });

        menos.addActionListener(e -> {
            int valor = getValor(nombre);

            if (valor > 0) {
                valor--;
                setValor(nombre, valor);
                valorLabel.setText(String.valueOf(valor));
            }
        });

        fila.add(nombreLabel);
        fila.add(valorLabel);
        fila.add(mas);
        fila.add(menos);

        return fila;
    }

    // Obtener valor según nombre
    private int getValor(String nombre) {
        switch (nombre) {
            case "livi":
                return livi;
            case "caro":
                return caro;
            case "derek":
                return derek;
            case "milo":
                return milo;
            case "ude":
                return ude;
        }
        return 0;
    }

    // Asignar valor según nombre
    private void setValor(String nombre, int valor) {
        switch (nombre) {
            case "livi":
                livi = valor;
                break;
            case "caro":
                caro = valor;
                break;
            case "derek":
                derek = valor;
                break;
            case "milo":
                milo = valor;
                break;
            case "ude":
                ude = valor;
                break;
        }
    }
}
