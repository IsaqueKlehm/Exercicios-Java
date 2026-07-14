package Tabuada;

import java.util.Scanner;

public class tabuada {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite o numero para ver a tabuada dele: ");
        int numeroDaTabuada = leitura.nextInt();

        for (int i = 0; i <= 10; i++) {
            int valor = numeroDaTabuada * i;
            System.out.println(
                String.format("\n%d * %d = %d", numeroDaTabuada, i, valor)
            );
        }
    }
}
