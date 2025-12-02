import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class App {

    static final String FILE_NAME = "tarefas.txt";

    public static void main(String[] args) {

        ArrayList<String> tarefas = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        carregarTarefas(tarefas);

        while (true) {
            limparTela();

            System.out.println("\u001B[36m==============================\u001B[0m");
            System.out.println("        \u001B[33mLISTA DE TAREFAS\u001B[0m");
            System.out.println("\u001B[36m==============================\u001B[0m");

            System.out.println("\u001B[32m1\u001B[0m - Adicionar tarefa");
            System.out.println("\u001B[32m2\u001B[0m - Listar tarefas");
            System.out.println("\u001B[32m3\u001B[0m - Remover tarefa");
            System.out.println("\u001B[32m4\u001B[0m - Sair");
            System.out.print("\nEscolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("\nDigite a nova tarefa: ");
                    String nova = scanner.nextLine();
                    tarefas.add(nova);
                    salvarTarefas(tarefas);
                    System.out.println("\u001B[32m✔ Tarefa adicionada!\u001B[0m");
                    pausar(scanner);
                    break;

                case 2:
                    System.out.println("\n\u001B[35mSuas tarefas:\u001B[0m");
                    if (tarefas.isEmpty()) {
                        System.out.println("Nenhuma tarefa cadastrada.");
                    } else {
                        for (int i = 0; i < tarefas.size(); i++) {
                            System.out.println((i + 1) + " - " + tarefas.get(i));
                        }
                    }
                    pausar(scanner);
                    break;

                case 3:
                    if (tarefas.isEmpty()) {
                        System.out.println("Nenhuma tarefa para remover.");
                        pausar(scanner);
                        break;
                    }

                    System.out.println("\nDigite o número da tarefa para remover:");
                    for (int i = 0; i < tarefas.size(); i++) {
                        System.out.println((i + 1) + " - " + tarefas.get(i));
                    }
                    System.out.print("\nNúmero: ");
                    int idx = scanner.nextInt();
                    scanner.nextLine();

                    if (idx > 0 && idx <= tarefas.size()) {
                        System.out.println("\u001B[31m❌ Removida: " + tarefas.get(idx - 1) + "\u001B[0m");
                        tarefas.remove(idx - 1);
                        salvarTarefas(tarefas);
                    } else {
                        System.out.println("Número inválido.");
                    }
                    pausar(scanner);
                    break;

                case 4:
                    System.out.println("Saindo... até mais!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Opção inválida!");
                    pausar(scanner);
            }
        }
    }

    // ===============================
    // FUNÇÕES AUXILIARES
    // ===============================

    static void limparTela() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void pausar(Scanner scanner) {
        System.out.print("\nPressione ENTER para continuar...");
        scanner.nextLine();
    }

private static void salvarTarefas(ArrayList<String> tarefas) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter("tarefas.txt"))) {
        for (String tarefa : tarefas) {
            writer.write(tarefa);
            writer.newLine();
        }
        writer.flush();
        System.out.println("ARQUIVO SALVO EM: " + new java.io.File("tarefas.txt").getAbsolutePath());
    } catch (IOException e) {
        System.out.println("ERRO AO SALVAR: " + e.getMessage());
    }
}


    static void carregarTarefas(ArrayList<String> tarefas) {
        try {
            File arquivo = new File(FILE_NAME);
            if (!arquivo.exists()) return;

            Files.lines(Paths.get(FILE_NAME)).forEach(tarefas::add);

        } catch (IOException e) {
            System.out.println("Erro ao carregar tarefas.");
        }
    }
}
