package lojamusica.enums;

public enum TipoInstrumento {
    VIOLAO("Violão"),
    GUITARRA("Guitarra"),
    CONTRABAIXO("Contrabaixo"),
    BATERIA("Bateria");

    private final String descricao;

    TipoInstrumento(String descricao) {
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
