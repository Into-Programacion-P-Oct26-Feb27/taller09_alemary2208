/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete01;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        System.out.println("Ingrese el numero de marcas de autos que desea guardar:");
        int marca = entrada.nextInt();
        entrada.nextLine();

        String[] numero = new String[marca];
        int contador = 0;

        while (contador < marca) {
            System.out.print("Ingrese la marca para la posición " + contador + ": ");
            String marcaIngresada = entrada.nextLine();

            char inicial = marcaIngresada.toUpperCase().charAt(0);

            if (inicial == 'A' || inicial == 'C' || inicial == 'T') {
                System.out.println("Marca no válida (No debe empezar con A, C o T). Intente con otra.");
            } else {
                numero[contador] = marcaIngresada;
                contador = contador + 1;
            }
            String mensajeFinal = "";
        }

        System.out.println("\n--- Marcas registradas correctamente ---");
        int posicion = 0;
        while (posicion < marca) {
            System.out.println("Posición " + posicion + ": " + numero[posicion]);
            posicion = posicion + 1;

        }
    }
}
