/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author crist
 */
package Instrumentos;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class ReproductorSonido {

    public static void reproducir(String rutaSonido) {
        try {
            File archivo = new File(rutaSonido);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(archivo);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

            // Esperar a que termine el sonido
            Thread.sleep(clip.getMicrosecondLength() / 1000);

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException | InterruptedException e) {
            System.out.println("Error al reproducir el sonido: " + e.getMessage());
        }
    }
}

