package Desafio;

import java.util.Scanner;

public class desafioAlura {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        String nomeDoDonoDaConta = "Isaque";
        String tipoDaConta = "Corrente";
        String menu = """
                 Operações

                1- Consultar saldos
                2- Receber valor
                3- Transferir valor
                4- Sair
                
                Digite a operação desejada:
                
                """;
        double saldo = 2500;
        double recebimentoTransferencia = 0;
        double valorTransferencia = 0;
        int operacao = 0;



        System.out.println("****************");
        System.out.println("DADOS DA CONTA\n");
        System.out.println(
            String.format("Títular da conta: %s", nomeDoDonoDaConta)
        );
        System.out.println(
            String.format("Tipo da conta: %s", tipoDaConta)
        );
        System.out.println(
            String.format("Total em conta: R$%.2f\n", saldo)
        );
        System.out.println("****************");


        while(operacao != 4){

            System.out.println(menu);
            operacao = leitura.nextInt();
                
            if (operacao == 1){
                System.out.println(
                    String.format("O seu saldo atual é de: R$%.2f\n", saldo)
                );
                System.out.println("-------------------");
            }
            
            else if (operacao == 2){
                System.out.println("Informe a quantia que deseja receber: ");
                recebimentoTransferencia = leitura.nextDouble();
                if (recebimentoTransferencia < 0){
                    System.out.println("Valor inexistente");
                    
                }else{
                    saldo += recebimentoTransferencia;
                    System.out.println("Saldo Atualizado!\n");
                    System.out.println("-------------------");
                }
            }
            
            else if(operacao == 3){
                System.out.println("Informe a quantia que deseja transferir: ");
                valorTransferencia = leitura.nextDouble();
                if (valorTransferencia > saldo) {
                    System.out.println("Não ha saldo para fazer a transferencia");
                }else if(valorTransferencia < 0){
                    System.out.println("Valor inválido");
                }else{
                    saldo -= valorTransferencia;
                    System.out.println("Saldo Atualizado!\n");
                    System.out.println("-------------------");
                }
            } 
        
            else if(operacao != 4){
                System.out.println("Opção inválida");
            }
        
        }
        leitura.close();
    }
}

    

