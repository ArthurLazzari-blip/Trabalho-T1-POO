import java.util.List;

public class QuickSortJogos {

    // Critérios de ordenação exigidos pelo trabalho
    public enum Criterio {
        NOME,
        DATA_META,
        PRIORIDADE
    }

    // Método público que inicia o Quick Sort
    public static void ordenar(List<Jogo> jogos, Criterio criterio) {
        if (jogos == null || jogos.size() <= 1) {
            return;
        }
        quickSort(jogos, 0, jogos.size() - 1, criterio);
    }

    // Lógica recursiva do Quick Sort (Dividir e Conquistar)
    private static void quickSort(List<Jogo> jogos, int inicio, int fim, Criterio criterio) {
        if (inicio < fim) {
            int indicePivo = particionar(jogos, inicio, fim, criterio);
            quickSort(jogos, inicio, indicePivo - 1, criterio); // Ordena sublista à esquerda do pivô
            quickSort(jogos, indicePivo + 1, fim, criterio);    // Ordena sublista à direita do pivô
        }
    }

    // Particionamento de Lomuto (escolhe o último elemento como pivô)
    private static int particionar(List<Jogo> jogos, int inicio, int fim, Criterio criterio) {
        Jogo pivo = jogos.get(fim);
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {
            if (comparar(jogos.get(j), pivo, criterio) <= 0) {
                i++;
                trocar(jogos, i, j);
            }
        }

        trocar(jogos, i + 1, fim);
        return i + 1;
    }

    // Troca dois elementos de posição na lista
    private static void trocar(List<Jogo> jogos, int i, int j) {
        Jogo temp = jogos.get(i);
        jogos.set(i, jogos.get(j));
        jogos.set(j, temp);
    }

    // Centraliza a regra de comparação conforme o critério escolhido
    private static int comparar(Jogo a, Jogo b, Criterio criterio) {
        switch (criterio) {
            case NOME:
                // Ordem alfabética (ignorando maiúsculas/minúsculas)
                return a.getNome().compareToIgnoreCase(b.getNome());
            case DATA_META:
                // Ordem cronológica (datas mais próximas primeiro)
                return a.getDataMeta().compareTo(b.getDataMeta());
            case PRIORIDADE:
                // Peso 1 (ALTA) vem antes de Peso 2 (MEDIA) e Peso 3 (BAIXA)
                return Integer.compare(a.getPrioridade().getPeso(), b.getPrioridade().getPeso());
            default:
                return 0;
        }
    }
}