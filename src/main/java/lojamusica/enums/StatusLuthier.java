package lojamusica.enums;

public enum StatusLuthier {
    DISPONIVEL("Disponível"),
    OCUPADO("Ocupado"),
    AFASTADO("Afastado");

    private final String descricao;

    StatusLuthier(String descricao) {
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
