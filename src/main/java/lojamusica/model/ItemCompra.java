package lojamusica.model;

import lojamusica.exception.DadosInvalidosException;

import java.math.BigDecimal;

/**
 * Item de uma compra. Guarda o preço no momento da compra (precoUnitario),
 * assim, se o preço do instrumento mudar depois, o histórico continua correto.
 */
public class ItemCompra {

    private int id;
    private Instrumento instrumento;
    private int quantidade;
    private BigDecimal precoUnitario;

    public ItemCompra(Instrumento instrumento, int quantidade) {
        if (instrumento == null) {
            throw new DadosInvalidosException("O instrumento é obrigatório.");
        }
        this.instrumento = instrumento;
        this.precoUnitario = instrumento.getPreco();
        setQuantidade(quantidade);
    }

    public BigDecimal getSubtotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Instrumento getInstrumento() {
        return instrumento;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new DadosInvalidosException("A quantidade deve ser maior que zero.");
        }
        this.quantidade = quantidade;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(BigDecimal precoUnitario) {
        this.precoUnitario = precoUnitario;
    }
}
