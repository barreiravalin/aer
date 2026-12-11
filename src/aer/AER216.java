package aer;

import java.util.Scanner;

public class AER216 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        int contadorGotas;
        int h, m, s;
        
        while (casos-- > 0){
            contadorGotas = in.nextInt();
            
            h = contadorGotas / 3_600;
            contadorGotas %= 3_600;
            
            m = contadorGotas / 60;
            s = contadorGotas % 60;
            
            System.out.printf("%02d:%02d:%02d\n", h, m, s);
            
//            if (h < 10)
//                System.out.print(0);
//            System.out.print(h);
//            
//            System.out.print(":");
//            if (m < 10)
//                System.out.print(0);
//            System.out.print(m);
//            System.out.print(":");
//            if (s < 10)
//                System.out.print(0);
//            System.out.println(s);
        }
    }

}