package aer;

import java.util.Scanner;

public class AER355 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos;
        int anho;
        
        casos = in.nextInt();
        while (casos-- > 0){
            anho = in.nextInt();
            
            if ((anho % 4 == 0) &&
                (anho % 100 != 0 || anho % 400 == 0))
                System.out.println(29);
            else
                System.out.println(28);
        }
    }

}