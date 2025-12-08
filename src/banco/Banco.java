package banco;

import modelos.Conta;
import java.util.Scanner;

public class Banco {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        BancoSistema banco = new BancoSistema();

        int opcao;

        do {
            System.out.println("\n==== MENU BANCO ====");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Transferir");
            System.out.println("5 - Listar contas");
            System.out.println("6 - Ver conta");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = in.nextInt();

            switch (opcao) {

                case 1:
                    Conta nova = banco.criarConta();
                    System.out.println("Conta criada: " + nova);
                    break;

                case 2:
                    System.out.print("Número da conta: ");
                    int contaDep = in.nextInt();
                    Conta c1 = banco.buscarConta(contaDep);

                    if (c1 != null) {
                        System.out.print("Valor: ");
                        double val = in.nextDouble();
                        c1.depositar(val);
                        System.out.println("Depósito realizado.");
                    } else {
                        System.out.println("Conta não encontrada.");
                    }
                    break;

                case 3:
                    System.out.print("Número da conta: ");
                    int contaSaq = in.nextInt();
                    Conta c2 = banco.buscarConta(contaSaq);

                    if (c2 != null) {
                        System.out.print("Valor: ");
                        double val = in.nextDouble();
                        if (c2.sacar(val)) {
                            System.out.println("Saque realizado.");
                        } else {
                            System.out.println("Saldo insuficiente.");
                        }
                    } else {
                        System.out.println("Conta não encontrada.");
                    }
                    break;

                case 4:
                    System.out.print("Conta origem: ");
                    int origem = in.nextInt();
                    System.out.print("Conta destino: ");
                    int destino = in.nextInt();

                    Conta co = banco.buscarConta(origem);
                    Conta cd = banco.buscarConta(destino);

                    if (co != null && cd != null) {
                        System.out.print("Valor: ");
                        double val = in.nextDouble();
                        if (co.sacar(val)) {
                            cd.depositar(val);
                            System.out.println("Transferência concluída.");
                        } else {
                            System.out.println("Saldo insuficiente.");
                        }
                    } else {
                        System.out.println("Conta inválida.");
                    }
                    break;

                case 5:
                    System.out.println("\n--- LISTA DE CONTAS ---");
                    for (Conta c : banco.getContas()) {
                        System.out.println(c);
                    }
                    break;

                case 6:
                    System.out.print("Número da conta: ");
                    int num = in.nextInt();
                    Conta encontrada = banco.buscarConta(num);
                    if (encontrada != null) {
                        System.out.println(encontrada);
                    } else {
                        System.out.println("Conta não encontrada.");
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }

        } while (opcao != 0);

        in.close();
    }
}
