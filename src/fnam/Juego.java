package fnam;

import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.JOptionPane;

public class Juego {

    public VentanaPrincipal VentanaOficina;
    public VentanaCamaras VentanaCamaras;
    public boolean luz1 = false;
    public boolean luz2 = false;
    public boolean luz3 = false;
    public int hora = 0;
    public boolean jugando = true;
    public boolean ataqueDerek, ataqueMilo, ataqueLivi, ataqueCaro, ataqueUde = false;
    public float energia = 100f;

    public Juego(int d, int l, int c, int m, int u, int noche) {

        VentanaOficina = new VentanaPrincipal(this);
        VentanaCamaras = new VentanaCamaras(this);
        logica hilo = new logica(this, VentanaCamaras, VentanaOficina, d, l, c, m, u);
        hilo.start();
        llamada(noche);
    }

    public void ganar() {
        jugando = false;
        JOptionPane.showMessageDialog(null, "ganaste");
        new selector();
    }

    public void perder(String personaje, String consejo) {
        jugando = false;
        JOptionPane.showMessageDialog(null, "perdiste por: " + personaje);
        JOptionPane.showMessageDialog(null, "consejo: " + consejo);
        VentanaOficina.dispose();
        VentanaCamaras.dispose();
        new selector();
    }

    private void llamada(int noche) {
        try {
            File archivo;
            AudioInputStream audio;
            if (noche == 1) {
                audio = AudioSystem.getAudioInputStream(
                        getClass().getResource("/Recursos/llamada_Noche_1.wav")
                );
            } else if (noche == 2) {
                audio = AudioSystem.getAudioInputStream(
                        getClass().getResource("/Recursos/llamada_Noche_2.wav")
                );
            } else if (noche == 3) {
                audio = AudioSystem.getAudioInputStream(
                        getClass().getResource("/Recursos/llamada_Noche_3.wav")
                );
            } else if (noche == 4) {
                audio = AudioSystem.getAudioInputStream(
                        getClass().getResource("/Recursos/llamada_Noche_4.wav")
                );
            } else if (noche == 5) {
                audio = AudioSystem.getAudioInputStream(
                        getClass().getResource("/Recursos/llamada_Noche_5.wav")
                );
            } else {
                audio = AudioSystem.getAudioInputStream(
                        getClass().getResource("/Recursos/llamada_Noche_6.wav")
                );
            }

            Clip clip = AudioSystem.getClip();
            clip.open(audio);
            clip.start();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
