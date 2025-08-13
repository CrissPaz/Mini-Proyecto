package Instrumentos;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author crist
 */


public abstract class Instrumento {
    protected String nombre;

    public Instrumento(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El instrumento debe tener un nombre");
        }
        this.nombre = nombre;
    }

    public abstract void tocar();

    public void ejecutarCancion() {
        System.out.println(nombre + " esta ejecutando una cancion...");
        tocar();
    }

    public String getNombre() {
        return nombre;
    }
}

