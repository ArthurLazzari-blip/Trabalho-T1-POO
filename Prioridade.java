// Arquivo: Prioridade.java
public enum Prioridade {
    ALTA(1, "Alta"),
    MEDIA(2, "Média"),
    BAIXA(3, "Baixa");

    private final int peso;
    private final String descricao;

    Prioridade(int peso, String descricao) {
        this.peso = peso;
        this.descricao = descricao;
    }

    public int getPeso() {
        return peso;
    }

    @Override
    public String toString() {
        return descricao;
    }
}