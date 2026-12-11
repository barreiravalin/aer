package aer;

import java.util.Scanner;

public class AER121 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int envoltorios;    // Nº de envoltorios necesarios para obtener un regalo.
        int regalo;         // Nº de chicles de regalo.
        int chicles;        // Nº de chicles que se compran inicialmente.
        
        int contador;       // Contador de chicles que como.
        int envoltoriosRestantes;
        int chiclesAnterior;
        
        envoltorios = in.nextInt();
        regalo = in.nextInt();
        chicles = in.nextInt();
        
        while (true){
            if (envoltorios == 0 && regalo == 0 && chicles == 0)
                break;
            
            if (regalo >= envoltorios && chicles >= envoltorios)
                System.out.println("RUINA");
            else if (regalo == 0)
                System.out.println(chicles + " " + chicles);
            else {
                contador = 0;
                envoltoriosRestantes = 0;
                
                // Mientras los chicles que tengo más los envoltorios
                // que no pude intercambiar en pasos anteriores
                // sean >= que los envoltorios que me hacen falta
                // para hacer un intercambio, sigo trabajando.
                while (chicles + envoltoriosRestantes >= envoltorios){
                    contador += chicles;
                    chiclesAnterior = chicles;
                    
                    chicles = (chicles + envoltoriosRestantes) / envoltorios * regalo;
                    envoltoriosRestantes = (chiclesAnterior + envoltoriosRestantes) % envoltorios;
                }
                contador += chicles;
                envoltoriosRestantes += chicles;
                
                System.out.println(contador + " " + envoltoriosRestantes);
            }
            
            envoltorios = in.nextInt();
            regalo = in.nextInt();
            chicles = in.nextInt(); 
        }
    }
}