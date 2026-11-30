import java.util.List;

public class QuickSortJogos {

    public enum Criterio {
        NOME,
        DATA_META,
        PRIORIDADE
    }

    public static void ordenar(List<Jogo> jogos, Criterio criterio) {
        if (jogos == null || jogos.size() <= 1) {
            return;
        }
        quickSort(jogos, 0, jogos.size() - 1, criterio);
    }

    private static void quickSort(List<Jogo> jogos, int inicio, int fim, Criterio criterio) {
        if (inicio < fim) {
            int indicePivo = particionar(jogos, inicio, fim, criterio);
            quickSort(jogos, inicio, indicePivo - 1, criterio);
            quickSort(jogos, indicePivo + 1, fim, criterio);
        }
    }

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

    private static void trocar(List<Jogo> jogos, int i, int j) {
        Jogo temp = jogos.get(i);
        jogos.set(i, jogos.get(j));
        jogos.set(j, temp);
    }

    private static int comparar(Jogo a, Jogo b, Criterio criterio) {
        switch (criterio) {
            case NOME:
                return a.getNome().compareToIgnoreCase(b.getNome());
            case DATA_META:
                return a.getDataMeta().compareTo(b.getDataMeta());
            case PRIORIDADE:
                return Integer.compare(a.getPrioridade().getPeso(), b.getPrioridade().getPeso());
            default:
                return 0;
        }
    }
}
