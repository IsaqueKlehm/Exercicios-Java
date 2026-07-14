package Escolha_Quadrado_Circulo;
import java.util.Scanner;

public class calculaQuadradoOuCirculo {

    public static void main(String[] args) {
        Scanner leitura = new Scanner (System.in);

        System.out.println("1. Calcular área do quadrado e 2. Calcular área do círculo. ");
        int numeroDaEscolha = leitura.nextInt();

        if (numeroDaEscolha == 1) {
            System.out.println("Digite a área do quadrado: ");
            double areaQuadrado = leitura.nextDouble();
            System.out.println(
                String.format("A área do quadrado é de: %.2f cm2", Math.pow(areaQuadrado, 2))
            );
        }else{
            System.out.println("Digite a área do círculo: ");
            double areaCirculo = leitura.nextDouble();
            double areaTotalCirculo = Math.PI*(Math.pow(areaCirculo, 2));
            System.out.println(
                String.format("A área do círculo é de: %.2f cm2", areaTotalCirculo)
            );
        }
    }
}