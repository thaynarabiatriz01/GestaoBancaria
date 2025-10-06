import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); //
        List<Conta> contasCadastradas = new ArrayList<>();
        int opcao = -1;

        do {
            System.out.println("\n=== BANCO DA THAY ===");
            System.out.println("Escolha o tipo de conta para cadastrar:");
            System.out.println("1 -> Conta Corrente");
            System.out.println("2 -> Conta Poupança");
            System.out.println("3 -> Conta Investimento");
            System.out.println("0 -> Encerrar o programa");
            System.out.print("Opção: ");


            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Opção inválida. Digite um número.");
                scanner.nextLine();
                continue;
            }

            if (opcao == 0) {
                break;
            }

            if (opcao >= 1 && opcao <= 3) {

                System.out.print("Digite o número da conta: ");
                String numero = scanner.nextLine();
                System.out.print("Digite o nome do titular: ");
                String titular = scanner.nextLine();
                System.out.print("Digite o saldo inicial: R$ ");
                double saldo = scanner.nextDouble();
                scanner.nextLine();


                Conta novaConta = null;

                switch (opcao) {
                    case 1:
                        System.out.print("Limite do Cheque Especial: R$ ");
                        double limite = scanner.nextDouble();
                        scanner.nextLine();
                        novaConta = new ContaCorrente(numero, titular, saldo, limite); //


                        ((ContaCorrente) novaConta).mostrarDados(true);
                        System.out.println("--- Dados Básicos: ---");
                        novaConta.mostrarDados();
                        break;
                    case 2:
                        System.out.print("Taxa de Rendimento Mensal (%): ");
                        double taxaRendimento = scanner.nextDouble();
                        scanner.nextLine();
                        novaConta = new ContaPoupanca(numero, titular, saldo, taxaRendimento); //


                        System.out.println("--- Taxa Anual: ---");
                        ((ContaPoupanca) novaConta).mostrarDados(true);
                        System.out.println("--- Dados Básicos: ---");
                        novaConta.mostrarDados();
                        break;
                    case 3:
                        System.out.print("Taxa de Administração (%): ");
                        double taxaAdmin = scanner.nextDouble();
                        scanner.nextLine();
                        novaConta = new ContaInvestimento(numero, titular, saldo, taxaAdmin); //


                        System.out.println("--- Saldo Líquido: ---");
                        ((ContaInvestimento) novaConta).mostrarDados(true);
                        System.out.println("--- Dados Básicos: ---");
                        novaConta.mostrarDados();
                        break;
                }


                if (novaConta != null) {
                    System.out.println("--- Projeção 5%: ---");
                    novaConta.mostrarDados(5.0);
                    contasCadastradas.add(novaConta);
                }

            } else {
                System.out.println("Opção inválida. Por favor, escolha 1, 2, 3 ou 0.");
            }

        } while (opcao != 0);

        
        System.out.println("\n------------------------------------------------------");
        System.out.println("Sistema encerrado. Total de contas cadastradas: " + contasCadastradas.size());
        System.out.println("------------------------------------------------------");

        scanner.close();
    }
}