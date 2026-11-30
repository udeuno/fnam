package personajes;

import fnam.*;

public class livi {

    Juego juego;
    int posicion = 0;
    int ataque = 0;
    private VentanaCamaras Camaras;
    public VentanaPrincipal Oficina;
    private int diff;

    camara_base[] ruta;

    camara_base ubicacion_actual;

    public livi(Juego juego, VentanaCamaras Camaras, VentanaPrincipal VentanaOficina, int diff) {
        this.juego = juego;
        this.Camaras = Camaras;
        this.Oficina = VentanaOficina;
        this.diff = diff;

        ruta = new camara_base[6];
        ruta[0] = Camaras.cam6;
        ruta[1] = Camaras.cam7;
        ruta[2] = Camaras.cam8;
        ruta[3] = Camaras.cam9;
        ruta[4] = Camaras.cam10;
        ruta[5] = Camaras.cam12;

    }

    public void mover(int R) {
        if (R <= diff && posicion < 6) {
            if (posicion <= 4) {
                ruta[posicion].livi = false;
                posicion++;
                ruta[posicion].livi = true;

            } else if (posicion == 5 && !Oficina.Ofi1.ude) {
                ruta[posicion].livi = false;
                posicion++;
                Oficina.Ofi1.livi = true;
                Oficina.Ofi1.AtaqueI();
            }
        } else if (posicion == 6) {
            ataque();
        }
    }

    private void ataque() {
        if (!Oficina.Ofi1.puertaI) {
            if (ataque == 0) {
                ataque = 1;
                System.out.println("livi ataco 1");
            } else if (ataque == 1) {
                ataque = 2;
                System.out.println("livi ataco 2");
            } else if (ataque == 2) {
                System.out.println("livi ataco 3");
                juego.perder("livi","livi ataca por la derecha, cierra su puerta para evitar su ataque");
            }
        } else {
            posicion = 0;
            ataque = 0;
            Oficina.Ofi1.puertaactualI = Oficina.Ofi1.puertaAbierta;
            ruta[posicion].livi = true;
            Oficina.Ofi1.livi = false;
            Oficina.Ofi1.repaint();
            System.out.println("livi se fue");
        }
    }
}
