package aer;

import java.util.Scanner;

public class AER611 {

    private static Scanner in = new Scanner(System.in);

    private static void solve() {
        int annoNombramiento;
        int numObras;
        int annoObra;
        int annoPrimeraObra;
        int contador;
        String nombreObra;
        String nombreObraPrimera;

        annoNombramiento = in.nextInt();
        in.nextLine();
        numObras = in.nextInt();
        annoPrimeraObra = 10000;
        nombreObraPrimera = "";
        contador = 0;

        for (int i = 0; i < numObras; i++) {
            annoObra = in.nextInt();
            nombreObra = in.nextLine().substring(1);

            if (annoObra >= annoNombramiento) {
                contador++;
                if (annoObra < annoPrimeraObra) {
                    annoPrimeraObra = annoObra;
                    nombreObraPrimera = nombreObra;
                }
            }
        }
        
        if (contador == numObras) {
            System.out.println("TODAS");
        } else if (nombreObraPrimera.isEmpty()) {
            System.out.println("NINGUNA");
        } else {
            System.out.println(nombreObraPrimera);
        }
    }

    public static void main(String[] args) {
        while (in.hasNext()) {
            solve();
        }
    }
}
