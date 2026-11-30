package personajes;

import fnam.*;

public class caro {

    Juego juego;
    int posicion = 0;
    int ataque = 0;
    private VentanaCamaras Camaras;
    public VentanaPrincipal Oficina;
    private int diff;

    camara_base[] ruta;

    public caro(Juego juego, VentanaCamaras Camaras, VentanaPrincipal VentanaOficina, int diff) {
        this.juego = juego;
        this.Camaras = Camaras;
        this.Oficina = VentanaOficina;
        this.diff = diff;

        ruta = new camara_base[4];
        ruta[0] = Camaras.cam6;
        ruta[1] = Camaras.cam5;
        ruta[2] = Camaras.cam3;
        ruta[3] = Camaras.cam4;
    }

    public void mover(int R) {
        if (R <= diff && posicion < 4) {
            if (posicion <= 2) {
                ruta[posicion].caro = false;
                posicion++;
                ruta[posicion].caro = true;

            } else if (posicion == 3 && !Oficina.Ofi1.ude) {
                ruta[posicion].caro = false;
                posicion++;
                Oficina.Ofi1.caro = true;
                Oficina.Ofi1.AtaqueD();
            }
        } else if (posicion == 4) {
            ataque();
        }

    }

    private void ataque() {
        if (!Oficina.Ofi1.puertaD) {
            if (ataque == 0) {
                ataque = 1;
                System.out.println("caro ataco 1");
            } else if (ataque == 1) {
                ataque = 2;
                System.out.println("caro ataco 2");
            } else if (ataque == 2) {
                System.out.println("caro ataco 3");
                juego.perder("caro","caro ataca por la puerta derecha, cierrara cuando la veas");
            }
        } else {
            posicion = 0;
            ataque = 0;
            Oficina.Ofi1.puertaactualD = Oficina.Ofi1.puertaAbierta;
            ruta[posicion].caro = true;
            Oficina.Ofi1.caro = false;
            Oficina.Ofi1.repaint();
            System.out.println("caro se fue");
        }
    }
}
