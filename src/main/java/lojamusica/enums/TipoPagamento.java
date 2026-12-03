package lojamusica.enums;

public enum TipoPagamento {
    PIX("Pix"),
    CARTAO_CREDITO("Cartão de crédito"),
    CARTAO_DEBITO("Cartão de débito"),
    BOLETO("Boleto");

    private final String descricao;

    TipoPagamento(String descricao) {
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
