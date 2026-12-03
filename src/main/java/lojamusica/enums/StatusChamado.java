package lojamusica.enums;

public enum StatusChamado {
    ABERTO("Aberto"),
    AGENDADO("Agendado"),
    EM_ANDAMENTO("Em andamento"),
    CONCLUIDO("Concluído"),
    CANCELADO("Cancelado");

    private final String descricao;

    StatusChamado(String descricao) {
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
