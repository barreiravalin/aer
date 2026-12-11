package aer;

import java.util.Scanner;

public class AER300v3 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine();
        String palabra;
        char letra;
        int res;
        
        while (casos-- > 0){
            palabra = in.nextLine();
            res = 0;
            
            for (int j = 0; j < palabra.length(); j++) {
                letra = palabra.charAt(j);
                
                if (letra == 'a')
                    res = res | 1;
                else if (letra == 'e')
                    res = res | 2;
                else if (letra == 'i')
                    res = res | 4;
                else if (letra == 'o')
                    res = res | 8;
                else if (letra == 'u')
                    res = res | 16;
            }
            System.out.println((res == 31)? "SI" : "NO");
        }
    }

}