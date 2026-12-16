package aer;

import java.util.Scanner;

public class AER523 {

    private static boolean esAnterior(String matriculaEdu, String matricula){
        int numeroEdu;
        int numeroOtra;
        String letrasEdu;
        String letrasOtra;
        
        letrasEdu = matriculaEdu.substring(4);
        letrasOtra = matricula.substring(4);
        
        if (letrasEdu.equals(letrasOtra)){
            numeroEdu = Integer.parseInt(matriculaEdu.substring(0, 4));
            numeroOtra = Integer.parseInt(matricula.substring(0, 4));
            
            return numeroOtra < numeroEdu;
        } else 
            return letrasEdu.compareTo(letrasOtra) > 0;
    }
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        String matriculaEdu;
        String matricula;
        int anteriores;
        int posteriores;
        
        while (casos-- > 0){
            anteriores = posteriores = 0;
            matriculaEdu = in.next();
            
            while (!(matricula = in.next()).equals("0"))
                if (esAnterior(matriculaEdu, matricula))
                    anteriores++;
                else
                    posteriores++;
            
            System.out.println(anteriores + " " + posteriores);
        }
    }
}