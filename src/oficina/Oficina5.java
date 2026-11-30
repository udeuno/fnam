package oficina;

import fnam.VentanaPrincipal;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Oficina5 extends JPanel {

    private VentanaPrincipal Ventana;
    public boolean puertaD =false;
    public boolean puertaI =false;

    public Oficina5(VentanaPrincipal ventana) {
        this.Ventana=ventana;
        
        setLayout(null);
        setSize(800, 600);

        JButton arriba = new JButton("arriba");
        arriba.setBounds(200, 0, 400, 50);

        arriba.addActionListener(e -> {
            Ventana.setPantalla(1);
            ventana.escondido = false;
        });
        
        JLabel label1 = new JLabel("estas debajo del escritorio");
        label1.setBounds(320, 200, 175, 40);
        
        add(label1);
        add(arriba);
    }

}
