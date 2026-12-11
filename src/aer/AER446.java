package aer;

import java.util.Scanner;

public class AER446 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        int casos = in.nextInt();
        String nieto;
        String nietoActual = "";
        int numNietos;
        boolean abuelaVerdadera;
        
        while (casos-- > 0){
            abuelaVerdadera = true;
            nieto = in.next();
            
            numNietos = in.nextInt();

            for (int i = 0; i < numNietos; i++) {
                nietoActual = in.next();

                if (nietoActual.equals(nieto) && i < numNietos - 1){
                    in.nextLine();
                    abuelaVerdadera = false;
                    break;
                }
            }
            
            // La abuela es falsa si:
            //      1) Si solo hay un nieto.
            //      2) Si nombra al nieto antes del final.
            //      3) Si el último nieto que nombra no es igual al nieto que debe nombrar.
            if (numNietos == 1 || !abuelaVerdadera || !nietoActual.equals(nieto))
                System.out.println("FALSA");
            else 
                System.out.println("VERDADERA");
        }
    }

}