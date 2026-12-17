/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio07 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        double[] numeros = new double[10];
        double suma = 0;
        double promedio;
        double diferencia;

        for (int i = 0; i < numeros.length; i++) {
            System.out.printf("Ingrese el numero %d: ", (i + 1));
            numeros[i] = entrada.nextDouble();
            suma = suma + numeros[i];
        }

        promedio = suma / numeros.length;

        System.out.printf("\nEl promedio numerico es: %.2f\n\n", promedio);

        for (int i = 0; i < numeros.length; i++) {
            diferencia = numeros[i] - promedio;
            System.out.printf("Numero: %.2f - Diferencia con el promedio: %.2f\n",
                    numeros[i], diferencia);
        }
    }
}
