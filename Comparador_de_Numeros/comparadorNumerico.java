package Comparador_de_Numeros;

import java.util.Scanner;

public class comparadorNumerico {
    public static void main(String[] args) {
        
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite o primeiro número para comparar: ");
        int primeiroNumero = leitura.nextInt();
        System.out.println("Digite o segundo número para comparar: ");
        int segundoNumero = leitura.nextInt();

        if (primeiroNumero == segundoNumero) {
            System.out.println("Números iguais");
        }else if (primeiroNumero > segundoNumero){
            System.out.println("SÃO DIFERENTES! O primeiro número é maior que o segundo número");
        }else{
            System.out.println("SÃO DIFERENTES! O segundo número é maior que o primeiro número");
        }
    }
}
