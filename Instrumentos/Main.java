/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Instrumentos;

/**
 *
 * @author crist
 */


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Instrumento[] instrumentos = {
                new Guitarra(),
                new Piano(),
                new Bateria(),
                new Violin(),
                new Trompeta()
        };

        int opcion;
        do {
            System.out.println("\n MENU DE INSTRUMENTOS ");
            System.out.println("1. Tocar un instrumento");
            System.out.println("2. Ejecutar una cancion con un instrumento");
            System.out.println("3. Tocar todos los instrumentos a la vez");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    mostrarInstrumentos(instrumentos);
                    System.out.print("Elige un instrumento: ");
                    int idx = sc.nextInt() - 1;
                    if (idx >= 0 && idx < instrumentos.length) {
                        instrumentos[idx].tocar();
                    }
                    break;

                case 2:
                    mostrarInstrumentos(instrumentos);
                    System.out.print("Elige un instrumento: ");
                    idx = sc.nextInt() - 1;
                    if (idx >= 0 && idx < instrumentos.length) {
                        instrumentos[idx].ejecutarCancion();
                    }
                    break;

                case 3:
                    System.out.println(" Tocando todos los instrumentos al mismo tiempo ");
                    for (Instrumento inst : instrumentos) {
                        new Thread(() -> inst.tocar()).start(); // cada instrumento en su hilo
                    }
                    break;

                case 0:
                    System.out.println("¡Adios!");
                    break;

                default:
                    System.out.println("Opción invalida.");
            }
        } while (opcion != 0);
    }

    private static void mostrarInstrumentos(Instrumento[] instrumentos) {
        for (int i = 0; i < instrumentos.length; i++) {
            System.out.println((i + 1) + ". " + instrumentos[i].getNombre());
        }
    }
}


