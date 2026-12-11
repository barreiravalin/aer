package aer;

import java.util.Scanner;

public class AER471 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        int inicio;
        int pinchazo;
        
        while(casos-- > 0){
            inicio = in.nextInt();
            pinchazo = in.nextInt();
            
            pinchazo -= inicio;
            if (pinchazo < 0)
                pinchazo += 360;
            
            if (pinchazo == 0 || pinchazo == 180)
                System.out.println("DA IGUAL");
            else if (pinchazo < 180)
                System.out.println("ASCENDENTE");
            else
                System.out.println("DESCENDENTE");
        }
    }

}