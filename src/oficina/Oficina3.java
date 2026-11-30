package oficina;

import fnam.VentanaPrincipal;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JPanel;

public class Oficina3 extends JPanel {

    private VentanaPrincipal Ventana;
    JCheckBox luz1;
    JCheckBox luz2;
    JCheckBox luz3;

    public Oficina3(VentanaPrincipal ventana) {
        this.Ventana = ventana;

        setLayout(null);
        setSize(800, 600);

        JButton derecha = new JButton("->");
        derecha.setBounds(735, 60, 50, 400);
        derecha.addActionListener(e -> Ventana.setPantalla(1));

        add(derecha);

        luz1 = new JCheckBox("Luz pasillos y trastienda");
        luz2 = new JCheckBox("Luz personal");
        luz3 = new JCheckBox("Luz clientes");

        luz1.setBounds(50, 50, 200, 25);
        luz2.setBounds(50, 80, 100, 25);
        luz3.setBounds(50, 110, 100, 25);

        luz1.addItemListener(e -> {
            ventana.juego.luz1 = luz1.isSelected();
            ventana.juego.VentanaCamaras.contenedor.repaint();
        });
        luz2.addItemListener(e -> {
            ventana.juego.luz2 = luz2.isSelected();
            ventana.juego.VentanaCamaras.contenedor.repaint();
        });
        luz3.addItemListener(e -> {
            ventana.juego.luz3 = luz3.isSelected();
            ventana.juego.VentanaCamaras.contenedor.repaint();
        });

        add(luz1);
        add(luz2);
        add(luz3);

    }

}
