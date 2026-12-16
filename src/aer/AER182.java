package aer;

import java.util.Scanner;

public class AER182 {

    private static int getSiguiente(int n){
        int res = 1;
                
        while (n != 0){
            res *= n % 10;
            n /= 10;
        }
        
        return res;
    }
    
    private static int getPersistencia(int n){
        int pasos = 0;
        
        while (n > 9){
            n = getSiguiente(n);
            pasos++;
        }
        
        return pasos;
    }
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        
        while (casos-- > 0)
            System.out.println(getPersistencia(in.nextInt()));
    }

}