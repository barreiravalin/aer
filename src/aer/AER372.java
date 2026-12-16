package aer;

import java.util.Scanner;

public class AER372 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        String frase;
        in.nextLine();
        
        while (casos-- > 0){
            frase = in.nextLine();

            if (frase.charAt(0) <= 'Z')
                System.out.print(Character.toUpperCase(frase.charAt(frase.length() - 1)));
            else
                System.out.print(Character.toLowerCase(frase.charAt(frase.length() - 1)));
            
            for (int i = frase.length() - 2; i >= 0; i--) 
                System.out.print(Character.toLowerCase(frase.charAt(i)));
            System.out.println();
        }
                
    }

}