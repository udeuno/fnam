package personajes;

import fnam.Juego;
import fnam.VentanaCamaras;
import fnam.VentanaPrincipal;
import fnam.camara_base;

public class derek {

    Juego juego;
    int posicion = 1;
    int ataque = 0;
    private VentanaCamaras Camaras;
    public VentanaPrincipal Oficina;
    private int diff;

    camara_base ubicacion_actual;

    public derek(Juego juego, VentanaCamaras Camaras, VentanaPrincipal VentanaOficina, int diff) {
        this.juego = juego;
        this.Camaras = Camaras;
        this.Oficina = VentanaOficina;
        this.diff = diff;

        ubicacion_actual = Camaras.cam1;
    }

    public void mover(int R) {
        if (R <= diff) {
            if (posicion == 1) {
                ubicacion_actual.derek = false;
                ubicacion_actual = Camaras.cam2;
                ubicacion_actual.derek = true;
                posicion++;
            } else if (posicion == 2) {
                ubicacion_actual.derek = false;
                ubicacion_actual = null;
                Oficina.Ofi2.derek = true;
                posicion++;
                Oficina.Ofi2.repaint();
                Oficina.Ofi2.labelC.setText("<html><pre>" + Oficina.Ofi2.ventanaAbiertaActual + "</pre></html>");
            }
        }
        if (posicion == 3) {
            ataque();
        }
    }

    private void ataque() {
        if (!Oficina.Ofi2.cortina) {
            if (ataque == 0) {
                ataque = 1;
            } else if (ataque == 1) {
                ataque = 2;
            }else if (ataque == 2) {
                ataque = 3;
            } else if (ataque == 3) {
                juego.perder("derek", "derek te atacara por la derecha, si cierras la cortina no sabra donde estas");
            }
        } else {
            posicion = 1;
            ataque = 0;
            ubicacion_actual = Camaras.cam1;
            Oficina.Ofi2.derek = false;
            Oficina.Ofi2.repaint();
            if (!Oficina.Ofi2.cortina) {
                Oficina.Ofi2.labelC.setText("<html><pre>" + Oficina.Ofi2.ventanaAbiertaActual + "</pre></html>");
            }
            ubicacion_actual.derek = true;
            System.out.println("derek se fue");
        }

    }
}
