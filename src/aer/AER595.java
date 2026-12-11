package aer;

import java.util.Scanner;

public class AER595 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
                
        for (int i = 0; i < casos; i++) 
            System.out.println(in.nextInt() / 100);
    }

}