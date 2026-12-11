package aer;

import java.util.Scanner;

public class AER191 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        short numAcuarios;
        short capacidad;
        short diferencia;
        int acumulado;
        
        while (casos-- > 0){
            numAcuarios = in.nextShort();
            capacidad = in.nextShort();
            diferencia = in.nextShort();
            acumulado = 0;
            
            for (int i = 0; i < numAcuarios; i++) {
                acumulado += capacidad;
                capacidad -= diferencia;
            }
            
            System.out.println(acumulado);
        }
    }
}