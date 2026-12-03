package lojamusica.model;

import lojamusica.enums.StatusPagamento;
import lojamusica.enums.TipoPagamento;
import lojamusica.exception.DadosInvalidosException;

import java.math.BigDecimal;

public class Pagamento {

    private int id;
    private TipoPagamento tipo;
    private BigDecimal valor;
    private StatusPagamento status = StatusPagamento.PENDENTE;

    public Pagamento(TipoPagamento tipo, BigDecimal valor) {
        setTipo(tipo);
        setValor(valor);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public TipoPagamento getTipo() {
        return tipo;
    }

    public void setTipo(TipoPagamento tipo) {
        if (tipo == null) {
            throw new DadosInvalidosException("Escolha a forma de pagamento.");
        }
        this.tipo = tipo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        if (valor == null || valor.signum() < 0) {
            throw new DadosInvalidosException("Valor de pagamento inválido.");
        }
        this.valor = valor;
    }

    public StatusPagamento getStatus() {
        return status;
    }

    public void setStatus(StatusPagamento status) {
        this.status = status;
    }
}
