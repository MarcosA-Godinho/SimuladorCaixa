import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // CONSTANTE para a opção do menu
        final int TABUADA = 1;
        final int caixaEltronico = 2;
        final int numerosYaZ = 3;

        System.out.println("========SIMULADOR DE APLICATIVOS========");
        System.out.println("|         ESCOLHA UM APLICATIVO        |");
        System.out.println("| 1 - TABUADA                          |");
        System.out.println("| 2 - SIMULADOR CAIXA ELETRÔNICO       |");
        System.out.println("| 3 - GERAR X NÚMEROS DE Y A Z         |");
        System.out.println("========================================");
        System.out.println("OPÇÃO ESCOLHIDA: ");
        // A escolha do usuário é uma VARIÁVEL, não uma constante
        int opcaoEscolhida = entrada.nextInt();

        //INICIO DO PROGRAMA TABUADA
        // Estrutura if/else principal para controlar o fluxo do programa
        if (opcaoEscolhida == TABUADA) {
            // --- Bloco de código para a Tabuada ---
            System.out.println("\nOLÁ, VOCÊ ENTROU EM TABUADA!");
            System.out.println("Digite um número de 1 a 10:");
            int n = entrada.nextInt();

            // Validação do número da tabuada
            if (n < 1 || n > 10) {
                System.out.println("Número inválido. O número deve ser entre 1 e 10.");
            } else {
                System.out.println("\n--- Tabuada do " + n + " ---");
                for (int numero = 1; numero <= 10; numero++) {
                    int resultado = n * numero;
                    System.out.println(n + " x " + numero + " = " + resultado);
                }
            }
            // FINAL DO PROGRAMA TABUADA

            // INICIO DO PROGRAMA CAIXA ELETRONICO
        } else if (opcaoEscolhida == caixaEltronico) {

            final double SALDO_INICIAL = 1500.00;
            double SALDO_ATUAL = SALDO_INICIAL;
            final int SACAR = 1;
            final int DEPOSITAR = 2;
            final int CONSULTAR = 3;
            double DEPOSITADO = 0;
            double SACADO = 0;

            System.out.println("****** CAIXA ELETRÔNICO *******");
            System.out.println("*Escolha a operação desejada: *");
            System.out.println("*1 - SACAR                    *");
            System.out.println("*2 - DEPOSITAR                *");
            System.out.println("*3 - COSULTAR SALDO           *");
            System.out.println("*******************************");
            System.out.println("DIGITE AQUI: ");
            //System.out.println("");
            int OPCAO_ESCOLHIDA = entrada.nextInt();

            if (OPCAO_ESCOLHIDA > 3) {
                System.out.print("Opção inválida. Por favor, escolha uma operação válida!");
            }

            if (OPCAO_ESCOLHIDA == SACAR) {
                System.out.print("Qual valor você deseja sacar?\n");
                System.out.print("R$");
                SACADO = entrada.nextDouble();
                if (SACADO > SALDO_ATUAL) {
                    System.out.print("Saldo insuficiente para esta operação!");
                } else if (SACADO < 0) {
                    System.out.print("Valor de saque inválido");
                } else if (SACADO % 10 != 0) {
                } else {
                    SALDO_ATUAL -= SACADO;
                    System.out.print("Saque de R$" + SACADO + " realizado com sucesso.\n");
                    System.out.print("Seu novo saldo é: R$" + SALDO_ATUAL);
                }
            }

            //REALIZA DEPOSITO
            if (OPCAO_ESCOLHIDA == DEPOSITAR) {
                System.out.println("Qual valor você deseja depositar?");
                System.out.print("R$");
                DEPOSITADO = entrada.nextDouble();
                if (DEPOSITADO < 0) { //ESSE IF NEGA DEPOSITO COM VALOR NEGATIVO
                    System.out.print("Valor de depósito inválido.");
                } else { //ESSE ELSE LIBERA O DEPOSITO E SOMA COM SALDO ATUAL CASO O VALOR DO DEPOSITO SE JA POSITIVO
                    SALDO_ATUAL = SALDO_ATUAL + DEPOSITADO;
                    System.out.print("Depósito de R$" + DEPOSITADO + " realizado com sucesso!");
                    System.out.print("Seu novo saldo é: R$" + SALDO_ATUAL);
                }
            }
            //CONSULTA O SALDO DA ATUAL DA CONTA
            if (OPCAO_ESCOLHIDA == CONSULTAR) {
                System.out.println("Seu saldo atual é: R$" + SALDO_ATUAL);
            }
            //FINAL DO PROGRAMA CAIXA ELETRÔNICO

        } else if (opcaoEscolhida == numerosYaZ) {
            int numeroInicial;
            int numeroFinal;
            int controle;
            System.out.println("DIGITE O N° INTEIRO INICIAL:");
            numeroInicial = entrada.nextInt();
            System.out.println("DIGITE O N° INTEIRO FINAL:");
            numeroFinal = entrada.nextInt();
            System.out.println("________INICIO DA CONTAGEM________");
            for (controle = numeroInicial; numeroInicial <= numeroFinal; numeroInicial++) {
                System.out.println(numeroInicial);
            }
            System.out.println("O NÚMERO INICIAL DIGITADO É: " + controle + ". " + "O NÚMERO FINAL DIGITADO É: " + numeroFinal + ".");
        } else {
            // --- Bloco de código para qualquer outra opção ---
            System.out.println("\nOPÇÃO INVÁLIDA! Programa encerrado.");
            System.out.println("DIGITE UMA OPPÇÃO VALIDA:");

        }
    }
}