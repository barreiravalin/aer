package aer;

import java.util.Scanner;

public class AER300v1 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine();
        String palabra;
        
        while (casos-- > 0){
            palabra = in.nextLine();
            
            if (palabra.contains("a") &&
                palabra.contains("e") &&
                palabra.contains("i") &&
                palabra.contains("o") &&
                palabra.contains("u"))
                System.out.println("SI");
            else
                System.out.println("NO");
        }
    }

}