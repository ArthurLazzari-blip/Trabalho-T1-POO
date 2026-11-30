import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static ArvoreBinaria<Jogo> backlog = new ArvoreBinaria<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();
            try {
                opcao = Integer.parseInt(scanner.nextLine());
                processarOpcao(opcao);
            } catch (NumberFormatException e) {
                System.out.println("Ops! Por favor, digite apenas o número de uma das opções.");
            }
        }
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n<<< GERENCIADOR DE BACKLOG DE JOGOS >>>");
        System.out.println("O que você deseja fazer?");
        System.out.println("1 - Adicionar um jogo novo");
        System.out.println("2 - Remover um jogo zerado");
        System.out.println("3 - Buscar um jogo pelo ID");
        System.out.println("4 - Ver todos os jogos (por ordem de ID)");
        System.out.println("5 - Ver os jogos ordenados (Quick Sort)");
        System.out.println("0 - Sair");
        System.out.print("Opção escolha: ");
    }

    private static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                cadastrarJogo();
                break;
            case 2:
                removerJogo();
                break;
            case 3:
                buscarJogo();
                break;
            case 4:
                listarInOrdem();
                break;
            case 5:
                exibirOrdenadoQuickSort();
                break;
            case 0:
                System.out.println("Até logo! Boa jogatina!");
                break;
            default:
                System.out.println("Essa opção não existe!");
        }
    }

    private static void cadastrarJogo() {
        System.out.println("\nVamos cadastrar um jogo novo!");
        try {
            System.out.print("Qual será o ID do jogo? ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Qual é o nome do jogo? ");
            String nome = scanner.nextLine();

            System.out.print("Em qual plataforma você vai jogar? ");
            String plataforma = scanner.nextLine();

            System.out.print("Qual a data meta para zerar (dd/mm/aaaa)? ");
            String dataStr = scanner.nextLine();

            System.out.println("Qual a prioridade dele?");
            System.out.println("1 - Alta\n2 - Média\n3 - Baixa");
            System.out.print("Escolha: ");
            int prioOpcao = Integer.parseInt(scanner.nextLine());

            Prioridade prioridade;
            switch (prioOpcao) {
                case 1:
                    prioridade = Prioridade.ALTA;
                    break;
                case 2:
                    prioridade = Prioridade.MEDIA;
                    break;
                case 3:
                    prioridade = Prioridade.BAIXA;
                    break;
                default:
                    System.out.println("Essa opção não existe! A prioridade foi configurada como média.");
                    prioridade = Prioridade.MEDIA;
            }

            Jogo novoJogo = new Jogo(id, nome, dataStr, prioridade, plataforma);
            if (backlog.insert(novoJogo)) {
                System.out.println("O jogo foi adicionado ao seu backlog!");
            } else {
                System.out.println("Já há um jogo cadastrado com esse ID.");
            }

        } catch (NumberFormatException e) {
            System.out.println("O ID e a prioridade precisam ser números inteiros.");
        } catch (DateTimeParseException e) {
            System.out.println("Data não encontrada. Use o formato dia/mês/ano (ex: 20/12/2026).");
        }
    }

    private static void removerJogo() {
        if (backlog.isEmpty()) {
            System.out.println("Não há jogos cadastrados no momento.");
            return;
        }

        try {
            System.out.print("Qual o ID do jogo que você quer remover? ");
            int id = Integer.parseInt(scanner.nextLine());

            Jogo chaveBusca = new Jogo(id, "", "01/01/2000", Prioridade.MEDIA, "");
            if (backlog.delete(chaveBusca)) {
                System.out.println("O jogo foi removido da lista.");
            } else {
                System.out.println("Não existe um jogo com esse ID.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Digite apenas o número do ID.");
        }
    }

    private static void buscarJogo() {
        if (backlog.isEmpty()) {
            System.out.println("Não há jogos cadastrados no momento.");
            return;
        }

        try {
            System.out.print("Qual o ID do jogo? ");
            int id = Integer.parseInt(scanner.nextLine());

            Jogo chaveBusca = new Jogo(id, "", "01/01/2000", Prioridade.MEDIA, "");
            Jogo encontrado = backlog.search(chaveBusca);

            if (encontrado != null) {
                System.out.println("Jogo:");
                System.out.println(encontrado);
            } else {
                System.out.println("Nenhum jogo com esse ID foi encontrado.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Digite apenas o número do ID.");
        }
    }

    private static void listarInOrdem() {
        if (backlog.isEmpty()) {
            System.out.println("Não há jogos cadastrados no momento.");
            return;
        }
        System.out.println("\nAqui estão seus jogos (organizados pelo ID):");
        backlog.inorder();
    }

    private static void exibirOrdenadoQuickSort() {
        if (backlog.isEmpty()) {
            System.out.println("Não há jogos cadastrados no momento.");
            return;
        }

        System.out.println("\nDe que forma deseja ordenar?");
        System.out.println("1 - Nome\n2 - Data Meta\n3 - Prioridade");
        System.out.print("Escolha: ");

        try {
            int critOpcao = Integer.parseInt(scanner.nextLine());
            QuickSortJogos.Criterio criterio;

            switch (critOpcao) {
                case 1:
                    criterio = QuickSortJogos.Criterio.NOME;
                    break;
                case 2:
                    criterio = QuickSortJogos.Criterio.DATA_META;
                    break;
                case 3:
                    criterio = QuickSortJogos.Criterio.PRIORIDADE;
                    break;
                default:
                    System.out.println("Opção inválida!");
                    return;
            }

            List<Jogo> lista = backlog.paraLista();
            QuickSortJogos.ordenar(lista, criterio);

            System.out.println("\nLista ordenada:");
            for (Jogo j : lista) {
                System.out.println(j);
            }

        } catch (NumberFormatException e) {
            System.out.println("Digite apenas o número da opção.");
        }
    }
}