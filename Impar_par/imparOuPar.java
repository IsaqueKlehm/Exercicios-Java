package Impar_par;

import java.util.Scanner;

public class imparOuPar {
    public static void main(String[] args) {
         Scanner leitura = new Scanner(System.in);
         System.out.println("Digite um numero para ver se é impar ou par: ");
         int numeroEscolhido = leitura.nextInt();
         
         if(numeroEscolhido % 2 == 0){
            System.out.println("Número par");
         }else{
            System.out.println("Número Ímpar");
         }
    }

    
}
