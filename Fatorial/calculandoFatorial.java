package Fatorial;

import java.util.Scanner;

public class calculandoFatorial {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        
        System.out.println("Digite um numero para ver o fatorial: ");
        int numeroFatorial = leitura.nextInt();

        int fatorial = 1;

        for (int i = 1; i <=5; i++){
            fatorial *=i;
            System.out.println(fatorial);
        }
        }

    }
    
