package aer;

import java.util.Scanner;

public class AER608 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int numMedidas;
        int contador;
        boolean activo;
        int temperatura;
        
        while ((numMedidas = in.nextInt()) != 0){
            contador = 0;
            activo = true;
            
            for (int i = 0; i < numMedidas; i++) {
                temperatura = in.nextInt();
                if (temperatura <= 4 && activo){
                    contador++;
                    activo = false;
                } else if (temperatura > 6)
                    activo = true;
            }
            
            System.out.println(contador);
        }
    }

}