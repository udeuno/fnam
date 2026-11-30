package fnam;

import java.util.Random;
import personajes.*;

public class logica extends Thread {

    private Juego juego;
    private VentanaCamaras Camaras;
    public VentanaPrincipal VentanaOficina;
    public int DiffDerek;
    public int Diffmilo;
    public int Diffude;
    public int Difflivi;
    public int Diffcaro;
    derek derek;
    livi livi;
    caro caro;
    milo milo;
    ude ude;

    boolean[] Gasto_Energia;

    public logica(Juego juego, VentanaCamaras Camaras, VentanaPrincipal VentanaOficina, int d,int l,int c,int m,int u) {
        this.juego = juego;
        this.Camaras = Camaras;
        this.VentanaOficina = VentanaOficina;
        this.DiffDerek=d;
        this.Difflivi=l;
        this.Diffcaro=c;
        this.Diffmilo=m;
        this.Diffude=u;

        derek = new derek(juego, Camaras, VentanaOficina,DiffDerek);
        livi = new livi(juego, Camaras, VentanaOficina,Difflivi);
        caro = new caro(juego, Camaras, VentanaOficina,Diffcaro);
        milo = new milo(juego, Camaras, VentanaOficina,Diffmilo);
        ude = new ude(juego, Camaras, VentanaOficina,Diffude);
    }

    @Override
    public void run() {
        Random rand = new Random();

        int contador5s = 0;
        int contador60s = 0;

        Gasto_Energia = new boolean[5];

        while (juego.jugando) {

            Gasto_Energia[0] = juego.luz1;
            Gasto_Energia[1] = juego.luz2;
            Gasto_Energia[2] = juego.luz3;
            Gasto_Energia[3] = VentanaOficina.Ofi1.puertaD;
            Gasto_Energia[4] = VentanaOficina.Ofi1.puertaI;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                break;
            }

            contador5s++;
            contador60s++;

            for (int i = 0; i < Gasto_Energia.length; i++) {
                if (Gasto_Energia[i]) {
                    juego.energia = juego.energia - 0.1f;
                }
            }
            VentanaOficina.Ofi1.energia.setText((int) juego.energia + "%");
            if (juego.energia <= 0) {
                juego.perder("falta de energia","vigila como gastas tu energia");
            }

            if (contador5s >= 5) {
                contador5s = 0;
                moverAnimatronicos(rand);
            }

            if (contador60s >= 60) {
                contador60s = 0;
                juego.hora++;
                VentanaOficina.Ofi1.hora.setText(juego.hora + "am");

                if (juego.hora >= 6) {
                    juego.ganar();
                }
            }

        }
    }

    private void moverAnimatronicos(Random rand) {
        System.out.println("Chequeando movimiento de animatrónicos...");


            derek.mover(rand.nextInt(20) + 1);

            caro.mover(rand.nextInt(20) + 1);

            livi.mover(rand.nextInt(20) + 1);
  
            ude.mover(rand.nextInt(20) + 1);

            milo.mover(rand.nextInt(20) + 1);
            
            Camaras.repaint();

    }

}
