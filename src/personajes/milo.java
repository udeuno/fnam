package personajes;

import fnam.*;
import java.util.Random;

public class milo {

    Juego juego;
    int posicion = 0;
    int ataque = 0;
    private VentanaCamaras Camaras;
    public VentanaPrincipal Oficina;
    Random rand = new Random();
    camara_base posicionActual;
    private int diff;

    public milo(Juego juego, VentanaCamaras Camaras, VentanaPrincipal VentanaOficina, int diff) {
        this.juego = juego;
        this.Camaras = Camaras;
        this.Oficina = VentanaOficina;
        this.diff = diff;
        posicionActual = Camaras.cam1;
    }

    public void mover(int R) {
        if (posicionActual == Camaras.cam11) {
            ataque();
        } else if (R <= diff) {
            posicionActual.milo = false;
            actualizarPosicion();
            posicionActual.milo = true;
        }
    }

    private void ataque() {
        Oficina.Ofi4.ataque(rand.nextInt(4) + 1);
    }

    private void actualizarPosicion() {
        if (posicionActual == Camaras.cam1) {
            posicionActual = Camaras.cam3;
        } else if (posicionActual == Camaras.cam3) {
            if ((rand.nextInt(100) + 1) < (4 * diff)) {
                posicionActual = Camaras.cam5;
            } else {
                posicionActual = Camaras.cam7;
            }
        } else if (posicionActual == Camaras.cam5) {
            posicionActual = Camaras.cam3;
        } else if (posicionActual == Camaras.cam7) {
            if ((rand.nextInt(100) + 1) > (4 * diff)) {
                posicionActual = Camaras.cam3;
            } else {
                if ((rand.nextInt(100) + 1) > (4 * diff)) {
                    posicionActual = Camaras.cam8;
                } else {
                    posicionActual = Camaras.cam9;
                }
            }
        } else if (posicionActual == Camaras.cam8) {
            posicionActual = Camaras.cam7;
        } else if (posicionActual == Camaras.cam9) {
            posicionActual = Camaras.cam10;
        } else if (posicionActual == Camaras.cam10) {
            posicionActual = Camaras.cam11;
        }
    }
}
