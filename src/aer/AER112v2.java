package aer;

import java.util.Scanner;

public class AER112v2 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int metros;     // metros recorridos
        int limite;     // km/h
        int segundos;   // tiempo en recorrer la distancia
        double velocidad;
        
        metros = in.nextInt();
        limite = in.nextInt();
        segundos = in.nextInt();
               
        while (metros != 0 || limite != 0 || segundos != 0){
            
            // Condición de datos erroneos
            if (metros <= 0 || limite <= 0 || segundos <= 0)
                System.out.println("ERROR");
            else {
                // Velocidad convertida a km/h
                velocidad = (double)metros / segundos * 3.6;
                if (velocidad <= limite)
                    System.out.println("OK");
                else if (velocidad < limite * 1.2)
                    System.out.println("MULTA");
                else
                    System.out.println("PUNTOS");
            }
            metros = in.nextInt();
            limite = in.nextInt();
            segundos = in.nextInt();
        }
    }

}