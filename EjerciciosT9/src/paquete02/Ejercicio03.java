/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

/**
 *
 * @author reroes
 */
public class Ejercicio03 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        double suma = 0;
        double prom = 0;
        int arribaMedia = 0;
        int abajoMedia = 0;
        String mensajeFinal = "";

        for (int i = 0; i < arreglo.length; i++) {
            suma = suma + arreglo[i];
        }

        prom = suma / arreglo.length;

        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] > prom) {
                arribaMedia = arribaMedia + 1;
            } else {
                if (arreglo[i] < prom) {
                    abajoMedia = abajoMedia + 1;
                }
            }
        }

        mensajeFinal = String.format("Media Aritmetica: %.2f\n"
                + "Elementos arriba de la media: %d\n"
                + "Elementos abajo de la media: %d\n",
                prom,
                arribaMedia,
                abajoMedia);

        System.out.printf("%s", mensajeFinal);
    }
}
