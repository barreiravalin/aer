package aer;

import java.util.Scanner;

public class AER165 {

    private static boolean esHyperpar(int n){
        int unidades;
        while (n != 0){
            unidades = n % 10;
            if (unidades % 2 != 0)
                return false;
            n /= 10;
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n;
        
        while ((n = in.nextInt()) >= 0)
            System.out.println(esHyperpar(n)? "SI" : "NO");
    }
}