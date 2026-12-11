package aer;

import java.util.Scanner;

public class AER605v2 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String linea;
        int v;
        int i;
        char letra;
        
        while ((letra = in.next().charAt(0)) != '.'){
            v = i = 0;
            
            do {
                if (letra == 'V')
                    v++;
                else if (letra == 'I')
                    i++;
            } while ((letra = in.next().charAt(0)) != '.');
            
            if (v > i)
                System.out.println("VERANO");
            else if (v < i)
                System.out.println("INVIERNO");
            else
                System.out.println("EMPATE");
        }
    }
}