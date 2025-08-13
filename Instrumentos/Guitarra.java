/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author crist
 */
package Instrumentos;

import Instrumentos.ReproductorSonido;
import Instrumentos.Instrumento;

public class Guitarra extends Instrumento {

    public Guitarra() {
        super("Guitarra");
    }

    @Override
    public void tocar() {
        System.out.println("Tocando guitarra 🎸");
        ReproductorSonido.reproducir("sounds/guitarra.wav");
    }
}

