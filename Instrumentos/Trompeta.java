/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Instrumentos;

/**
 *
 * @author crist
 */


import Instrumentos.ReproductorSonido;
import Instrumentos.Instrumento;

public class Trompeta extends Instrumento {

    public Trompeta() {
        super("Trompeta");
    }

    @Override
    public void tocar() {
        System.out.println("Tocando Trompeta");
        ReproductorSonido.reproducir("sounds/trompeta.wav");
    }
}


