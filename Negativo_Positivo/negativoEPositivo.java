package Negativo_Positivo;

import java.util.Scanner;

public class negativoEPositivo {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        
        System.out.println("Digite um número para ver se é Negativo ou Positivo: ");
        int numeroDigitado = leitura.nextInt();

        if(numeroDigitado >= 0){
            System.out.println("Positivo");
        }else{
            System.out.println("Negativo");
        }
    }
}
