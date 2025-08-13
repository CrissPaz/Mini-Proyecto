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

public class Violin extends Instrumento {

    public Violin() {
        super("Violin");
    }

    @Override
    public void tocar() {
        System.out.println("Tocando Violin");
        ReproductorSonido.reproducir("sounds/violin.wav");
    }
}

