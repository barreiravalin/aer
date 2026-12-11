package aer;

import java.util.Scanner;

public class AER694v2 {

    private static String getAcronimo(String frase){
        StringBuilder sb = new StringBuilder();

        if (Character.isUpperCase(frase.charAt(0)))
            sb.append(frase.charAt(0));
        
        for (int i = 1; i < frase.length(); i++) 
            if (Character.isUpperCase(frase.charAt(i)) &&
                frase.charAt(i - 1) == ' ')
                sb.append(frase.charAt(i));
        
        return sb.toString();
    }
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine();
        
        while (casos-- > 0)
            System.out.println(getAcronimo(in.nextLine()));
    }
}