package aer;

import java.util.Scanner;

public class AER456 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        int cuadraditos;
        int necesito;
        int numTabletas;
        
        while (casos-- > 0){
            cuadraditos = in.nextInt() * in.nextInt();
            necesito = in.nextInt();
            
            numTabletas = necesito / cuadraditos;
            if (necesito % cuadraditos != 0)
                numTabletas++;
            
            System.out.println(numTabletas);
        }
    }

}