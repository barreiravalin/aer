package aer;

import java.util.Scanner;

public class AER116 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        byte casos;
        
        casos = in.nextByte();
        for (int i = 0; i < casos; i++) 
            System.out.println("Hola mundo.");
    }

}