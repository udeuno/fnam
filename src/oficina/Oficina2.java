package oficina;

import fnam.VentanaPrincipal;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Oficina2 extends JPanel {

    public JLabel labelC;
    private VentanaPrincipal Ventana;
    public boolean cortina = false;
    public boolean derek=false;
    String ventanaCortinasAbiertas = 
        " |||||                         ||||| \n" +
        " |||||  _____________________  ||||| \n" +
        " ||||| |                     | ||||| \n" +
        " ||||| |                     | ||||| \n" +
        " ||||| |                     | ||||| \n" +
        " ||||| |                     | ||||| \n" +
        " ||||| |_____________________| ||||| \n" +
        " |||||                         ||||| \n";
    
    String ventanaCortinasAbiertasDerek =
    " |||||                         ||||| \n" +
    " |||||  _____________________  ||||| \n" +
    " ||||| |        .-\"\"\"-.      | ||||| \n" +
    " ||||| |       |  o   o |    | ||||| \n" +
    " ||||| |       |   ___> |    | ||||| \n" +
    " ||||| |        \\  ---  /    | ||||| \n" +
    " ||||| |         |  |  |     | ||||| \n" +
    " ||||| |_________|__|__|_____| ||||| \n" +
    " |||||                         ||||| \n";

    String ventanaCortinasCerradas =
        " ||||||||||||||||||||||||||||||||||||| \n" +
        " ||||||||||||||||||||||||||||||||||||| \n" +
        " ||||||||||||||||||||||||||||||||||||| \n" +
        " ||||||||||||||||||||||||||||||||||||| \n" +
        " ||||||||||||||||||||||||||||||||||||| \n" +
        " ||||||||||||||||||||||||||||||||||||| \n" +
        " ||||||||||||||||||||||||||||||||||||| \n" +
        " ||||||||||||||||||||||||||||||||||||| \n";
    
    public String ventanaAbiertaActual=ventanaCortinasAbiertas;
    
    
    public Oficina2(VentanaPrincipal ventana) {
        this.Ventana = ventana;

        setLayout(null);
        setSize(800, 600);

        JButton izquierda = new JButton("<-");
        izquierda.setBounds(0, 60, 50, 400);

        labelC = new JLabel("<html><pre>" + ventanaAbiertaActual + "</pre></html>");
        labelC.setBounds(300, 100, 300, 300);

        JButton botonC = new JButton("Cambiar");
        botonC.setBounds(310, 323, 120, 40);

        botonC.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                labelC.setText("<html><pre>" + ventanaCortinasCerradas + "</pre></html>");
                cortina=true;
            }

            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                labelC.setText("<html><pre>" + ventanaAbiertaActual + "</pre></html>");                
                cortina = false;
            }
        });
        
        izquierda.addActionListener(e -> Ventana.setPantalla(1));

        add(izquierda);
        add(botonC);
        add(labelC);
    }

    @Override
    public void repaint() {
        if(derek){
            ventanaAbiertaActual=ventanaCortinasAbiertasDerek;
        }else{
            ventanaAbiertaActual=ventanaCortinasAbiertas;
        }
        
        super.repaint(); 
    }

}
