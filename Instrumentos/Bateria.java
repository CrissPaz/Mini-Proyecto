package Instrumentos;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author crist
 */



import Instrumentos.ReproductorSonido;
import Instrumentos.Instrumento;

public class Bateria extends Instrumento {

    public Bateria() {
        super("Bateria");
    }

    @Override
    public void tocar() {
        System.out.println("Tocando la Bateria");
        ReproductorSonido.reproducir("sounds/bateria.wav");
    }
}


