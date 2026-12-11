package aer;

import java.util.Scanner;

public class AER438 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String palabra;
        int letras;
        int exclamaciones;
        
        // in.hasNext() devuelve true si hay datos 
        // pendientes de ser procesados. false en caso
        // contrario.
        while (in.hasNext()){
            // Cada iteración representa una palabra.
            // Para cada palabra inicializamos los contadores.
            letras = 0;
            exclamaciones = 0;
            palabra = in.nextLine();
            
            for (int i = palabra.length() - 1; i >= 0; i--) {
                if (Character.isLetter(palabra.charAt(i)))
                    letras++;
                else if (palabra.charAt(i) == '!') 
                    exclamaciones++;
            }
            
            System.out.println((exclamaciones > letras)? "ESGRITO" : "escrito");
        }
    }
}