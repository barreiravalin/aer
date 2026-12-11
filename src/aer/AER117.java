package aer;

import java.util.Scanner;

public class AER117 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        String nombre;
        
        while (casos-- > 0){
            in.next(); // Lee hasta un enter o un espacio.
            nombre = in.next();
            System.out.println("Hola. " + nombre);
        }
    }

}