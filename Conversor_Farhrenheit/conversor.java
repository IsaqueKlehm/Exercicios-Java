package Conversor_Farhrenheit;

public class conversor {
    public static void main(String[] args) {
        double celsius = 30.4;
        double fah = (celsius * 1.8) + 32;
        System.out.println(fah);
        int fahr = (int) fah;
        System.out.println(
            String.format("A temperatura em Celsius são %.2f oC e a temperatura em Fahrenheint é: %d F", celsius, fahr)
        );
// ------------------------------------------
        double pi = 3.14159;
        int altura = 1;
        System.out.println(
            String.format("Numero pi é: %.2f", pi)
        );

        double altura2 = 1.89;
        System.out.println(
            String.format("Altura: %.2f", altura2)
        );
//---------------------------------------------        
        StringBuilder sb = new StringBuilder();

        for (int i = 1 ; i<=5; i++){
            sb.append("Número: ").append(i).append("\n");
        }
        System.out.println(sb.toString());

//--------------------------------------------

        double nota1 = 8;
        double nota2 = 5;
        int media = (int) (nota1+nota2)/2;
        System.out.println(
            String.format("A média é de: %d", media)
        );

        char palavra1 = 'O';
        String palavra2 = "la";

        System.out.println(
            String.format("E a frase formada é: %s%s", palavra1, palavra2)
        );

        double precoProduto = 8.99;
        int quantidade = 2;
        double valortotal = precoProduto * quantidade;

        System.out.println(
            String.format("O valor total é de: R$%.2f", valortotal)
        );

        double valorEmDolares = 12;
        double valorEmReais = 4.94;
        double conversao = valorEmDolares*valorEmReais;

        System.out.println(
            String.format("O valor total de Reais convertidos foram de: R$%.2f", conversao)
        );

        double precoOriginal = 12.99;
        double percentualDesconto = 10; // 10% de desconto
        double desconto = (percentualDesconto/100)*precoOriginal;
        double valorTotal = precoOriginal-desconto;
        System.out.println(
            String.format("O valor do desconto é de: R$%.2f\nE o preço final ficou: R$%.2f", desconto, valorTotal)
        );















    }
}
