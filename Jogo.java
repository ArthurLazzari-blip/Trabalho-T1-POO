// Arquivo: Jogo.java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Jogo implements Comparable<Jogo> {
    private int id;
    private String nome;
    private LocalDate dataMeta; // Data limite para zerar/jogar
    private Prioridade prioridade;
    private String plataforma; // Atributo extra para enriquecer o tema (ex: PC, PS5)

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Jogo(int id, String nome, String dataMetaStr, Prioridade prioridade, String plataforma) {
        this.id = id;
        this.nome = nome;
        this.dataMeta = LocalDate.parse(dataMetaStr, FORMATTER);
        this.prioridade = prioridade;
        this.plataforma = plataforma;
    }

    // Getters e Setters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public LocalDate getDataMeta() { return dataMeta; }
    public Prioridade getPrioridade() { return prioridade; }
    public String getPlataforma() { return plataforma; }

    // Define a ordem natural na Árvore Binária de Busca (pelo ID)
    @Override
    public int compareTo(Jogo outro) {
        return Integer.compare(this.id, outro.id);
    }

    @Override
    public String toString() {
        return String.format("ID: %d / %s (%s) - Meta: %s - Prioridade: %s",
                id, nome, plataforma, dataMeta.format(FORMATTER), prioridade);
    }
}