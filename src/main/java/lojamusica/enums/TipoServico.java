package lojamusica.enums;

public enum TipoServico {
    TROCA_CORDAS("Troca de cordas"),
    MANUTENCAO("Manutenção"),
    AVALIACAO("Avaliação"),
    REGULAGEM("Regulagem");

    private final String descricao;

    TipoServico(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    /** Usado pelo JComboBox para mostrar o texto amigável. */
    @Override
    public String toString() {
        return descricao;
    }
}
