package aer;

import java.util.Scanner;

public class AER605v1 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String linea;
        int v;
        int i;
        
        // Mientras la línea de entrada no sea igual a un punto
        // la procesamos.
        while (!(linea = in.nextLine()).equals(".")) {
            i = 0;
            v = 0;
            // La i indica la posición dentro de "linea"
            // de cada una de sus letras.
            for (int j = 0; j < linea.length() - 2; j += 2) 
                if (linea.charAt(j) == 'I')
                    i++;
                else if (linea.charAt(j) == 'V')
                    v++;
            
            if (v > i)
                System.out.println("VERANO");
            else if (v < i)
                System.out.println("INVIERNO");
            else
                System.out.println("EMPATE");
        }
    }
}