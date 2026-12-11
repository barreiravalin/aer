package aer;

import java.util.Scanner;

public class AER576 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int tiempo;
        int acumulado;
        int numDefiniciones;
        int h, m, s;
        
        while ((tiempo = in.nextInt()) != 0){
            acumulado = 0;
            
            while ((numDefiniciones = in.nextInt()) != 0)
                acumulado += numDefiniciones * tiempo;

            h = acumulado / 3_600;
            acumulado %= 3_600;
            
            m = acumulado / 60;
            s = acumulado % 60;
            
            System.out.printf("%02d:%02d:%02d\n", h, m, s);
        }
    }

}