package aer;

import java.util.Scanner;

public class AER300v2 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine();
        String palabra;
        boolean a, e, i, o, u;
        char letra;
        
        while (casos-- > 0){
            palabra = in.nextLine();
            a = e = i = o = u = false;
            
            for (int j = 0; j < palabra.length(); j++) {
                letra = palabra.charAt(j);
                
                if (letra == 'a')
                    a = true;
                else if (letra == 'e')
                    e = true;
                else if (letra == 'i')
                    i = true;
                else if (letra == 'o')
                    o = true;
                else if (letra == 'u')
                    u = true;
            }
            System.out.println((a && e && i && o && u)? "SI" : "NO");
        }
    }

}