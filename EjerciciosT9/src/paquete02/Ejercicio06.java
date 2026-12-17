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
public class Ejercicio06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String[] cafes = {"Cafa tradicional", "Cafa frances", "Cafa aleman"};
        double[] precios = {1.5, 2.1, 2.3};

        String cadenaAcumuladora = "El usuario ha comprado:\n\n";
        double totalPagar = 0;
        boolean bandera = true;
        int opcion;
        int tazas;
        double subtotal;
        String salir;

        while (bandera) {
            System.out.println("Seleccione el producto que desea comprar:");
            System.out.println("1. Cafe tradicional ($1.5)");
            System.out.println("2. Cafe frances ($2.1)");
            System.out.println("3. Cafe aleman ($2.3)");
            System.out.print("Opcion: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.printf("Ingrese el numero de tazas de %s: ", cafes[0]);
                    tazas = entrada.nextInt();
                    subtotal = tazas * precios[0];
                    totalPagar = totalPagar + subtotal;
                    cadenaAcumuladora = String.format("%s%s (%d t), valor a cancelar $%.1f\n",
                            cadenaAcumuladora, cafes[0], tazas, subtotal);
                    break;

                case 2:
                    System.out.printf("Ingrese el numero de tazas de %s: ", cafes[1]);
                    tazas = entrada.nextInt();
                    subtotal = tazas * precios[1];
                    totalPagar = totalPagar + subtotal;
                    cadenaAcumuladora = String.format("%s%s (%d t), valor a cancelar $%.1f\n",
                            cadenaAcumuladora, cafes[1], tazas, subtotal);
                    break;

                case 3:
                    System.out.printf("Ingrese el numero de tazas de %s: ", cafes[2]);
                    tazas = entrada.nextInt();
                    subtotal = tazas * precios[2];
                    totalPagar = totalPagar + subtotal;
                    cadenaAcumuladora = String.format("%s%s (%d t), valor a cancelar $%.1f\n",
                            cadenaAcumuladora, cafes[2], tazas, subtotal);
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

            entrada.nextLine();
            System.out.print("¿Desea ingresar otro pedido? (si/no): ");
            salir = entrada.nextLine();

            if (salir.equalsIgnoreCase("no")) {
                bandera = false;
            }
            System.out.println();
        }

        cadenaAcumuladora = String.format("%s\nTotal a pagar: %.1f",
                cadenaAcumuladora, totalPagar);
        System.out.println(cadenaAcumuladora);
    }
}
