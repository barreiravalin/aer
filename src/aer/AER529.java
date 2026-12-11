package aer;

import java.util.Scanner;

public class AER529 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine(); // Vaciar el Enter
        String entrada;
        int usuariosDentro;
        int max;
        
        while (casos-- > 0){
            entrada = in.nextLine();
            usuariosDentro = 0;
            max = 0;
            
            for (int i = 0; i < entrada.length(); i++) {
                if (entrada.charAt(i) == 'I') {
                    usuariosDentro++;
                    if (usuariosDentro > max)
                        max = usuariosDentro;
                } else 
                    if (usuariosDentro > 0)
                        usuariosDentro--;
                    else
                        max++;
            }
            
            System.out.println(max);
        }
    }
}