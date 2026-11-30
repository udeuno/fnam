package personajes;

import fnam.Juego;
import fnam.VentanaCamaras;
import fnam.VentanaPrincipal;
import fnam.camara_base;
import java.util.Random;

public class ude {

    Juego juego;
    int posicion = 0;
    int ataque = 0;
    private VentanaCamaras Camaras;
    public VentanaPrincipal Oficina;
    Random rand = new Random();
    camara_base posicionActual;
    private int diff;
    private boolean atacando;

    public ude(Juego juego, VentanaCamaras Camaras, VentanaPrincipal VentanaOficina, int diff) {
        this.juego = juego;
        this.Camaras = Camaras;
        this.Oficina = VentanaOficina;
        this.diff = diff;
        posicionActual = Camaras.cam1;
    }

    public void mover(int R) {
        if (atacando) {
            ataque();
        } else if (R < diff) {
            posicionActual.ude = false;
            actualizarPosicion();

        }
        if (!atacando) {
            posicionActual.ude = true;
        }
    }

    public void actualizarPosicion() {

        if (posicionActual == Camaras.cam1) { // cam1 -> cam2 o cam3
            if ((rand.nextInt(100) + 1) < (4 * diff)) {
                posicionActual = Camaras.cam3;
            } else {
                posicionActual = Camaras.cam2;
            }

        } else if (posicionActual == Camaras.cam2) { // cam2 -> cam1 o cam3
            if ((rand.nextInt(100) + 1) < (4 * diff)) {
                posicionActual = Camaras.cam3;
            } else {
                posicionActual = Camaras.cam1;
            }

        } else if (posicionActual == Camaras.cam3) { // cam3 -> cam1, cam2, cam4, cam5

            if ((rand.nextInt(100) + 1) < (4 * diff)) {

                if ((rand.nextInt(100) + 1) < (4 * diff)) {
                    posicionActual = Camaras.cam5;
                } else {
                    posicionActual = Camaras.cam4;
                }
            } else {
                if ((rand.nextInt(100) + 1) < (4 * diff)) {
                    posicionActual = Camaras.cam2;
                } else {
                    posicionActual = Camaras.cam1;
                }
            }

        } else if (posicionActual == Camaras.cam4) { // cam4 -> atacar o cam3
            if ((rand.nextInt(100) + 1) < (4 * diff)) {
                if (!Oficina.Ofi1.caro && !Oficina.Ofi1.livi) {
                    atacando = true;
                }
            } else {
                posicionActual = Camaras.cam3;
            }

        } else if (posicionActual == Camaras.cam5) { // cam5 -> cam3, cam8, cam7

            if ((rand.nextInt(100) + 1) > (4 * diff)) {
                posicionActual = Camaras.cam3;
            } else {
                if ((rand.nextInt(100) + 1) < (4 * diff)) {
                    posicionActual = Camaras.cam8;
                } else {
                    posicionActual = Camaras.cam7;
                }
            }
        } else if (posicionActual == Camaras.cam7) { // cam7 -> cam8, cam5, cam9

            if ((rand.nextInt(100) + 1) < (4 * diff)) {
                posicionActual = Camaras.cam9;
            } else {
                if ((rand.nextInt(100) + 1) < (4 * diff)) {
                    posicionActual = Camaras.cam8;
                } else {
                    posicionActual = Camaras.cam5;
                }
            }
        } else if (posicionActual == Camaras.cam8) { // cam8 -> cam5 o cam7
            if ((rand.nextInt(100) + 1) < (4 * diff)) {
                posicionActual = Camaras.cam7;
            } else {
                posicionActual = Camaras.cam5;
            }

        } else if (posicionActual == Camaras.cam9) { // cam9 -> cam10
            posicionActual = Camaras.cam10;

        } else if (posicionActual == Camaras.cam10) { // cam10 -> cam12
            posicionActual = Camaras.cam12;

        } else if (posicionActual == Camaras.cam12) { // cam12 -> ataque
            if (!Oficina.Ofi1.caro && !Oficina.Ofi1.livi) {
                atacando = true;
                Oficina.Ofi1.ude=true;
            }
        }

    }

    private void ataque() {
        if (!Oficina.Ofi1.puertaI && !Oficina.Ofi1.puertaD && !Oficina.escondido) {
            if (ataque == 0) {
                ataque = 1;
                System.out.println("ude ataco 1");
            } else if (ataque == 1) {
                ataque = 2;
                System.out.println("ude ataco 2");
            } else if (ataque == 2) {
                System.out.println("ude ataco 3");
                juego.perder("ude", "ude puede atacar por ambas puertas, vigila por donde viene por las camaras, si desaparece escondete debajo");
            }
        } else {
            atacando = false;
            ataque = 0;
            posicionActual = Camaras.cam3;
            posicionActual.ude = true;
        }
    }
}
