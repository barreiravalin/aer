package aer;

import java.util.Scanner;

public class AER506 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        int minima;
        int maxima;
        
        while (casos-- > 0){
            maxima = in.nextInt();
            in.next();
            minima = in.nextInt();

//            if (minima <= maxima)
//                System.out.println("BIEN");
//            else
//                System.out.println("MAL");
            
            System.out.println((minima <= maxima) ? "BIEN" : "MAL");
        }
    }

}