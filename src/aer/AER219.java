package aer;

import java.util.Scanner;

public class AER219 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        int numDecimos;
        int decimo;
        int contador;
        
        while (casos-- > 0){
            contador = 0;
            numDecimos = in.nextInt();
            
            while (numDecimos-- > 0){
                decimo = in.nextInt();
                if (decimo % 2 == 0)
                    contador++;
            }
            
            System.out.println(contador);
        }
    }
}