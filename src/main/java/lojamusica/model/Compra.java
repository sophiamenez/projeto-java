package lojamusica.model;

import lojamusica.exception.DadosInvalidosException;
import lojamusica.exception.EstoqueInsuficienteException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A Compra COMPÕE seus itens (sem compra, o item não existe)
 * e funciona como o "carrinho" enquanto não é finalizada.
 */
public class Compra {

    private int id;
    private Usuario usuario;
    private LocalDateTime dataCompra;
    private final ArrayList<ItemCompra> itens = new ArrayList<>();
    private Pagamento pagamento;

    public Compra() {
        this.dataCompra = LocalDateTime.now();
    }

    public Compra(Usuario usuario) {
        this();
        this.usuario = usuario;
    }

    /**
     * Adiciona ao carrinho. Se o instrumento já está lá, soma a quantidade
     * (o banco não permite o mesmo instrumento duas vezes na mesma compra).
     */
    public void adicionarItem(Instrumento instrumento, int quantidade) throws EstoqueInsuficienteException {
        if (instrumento == null) {
            throw new DadosInvalidosException("Selecione um instrumento.");
        }
        if (quantidade <= 0) {
            throw new DadosInvalidosException("A quantidade deve ser maior que zero.");
        }

        for (ItemCompra item : itens) {
            if (item.getInstrumento().getId() == instrumento.getId()) {
                int novaQuantidade = item.getQuantidade() + quantidade;
                if (novaQuantidade > instrumento.getQtdEstoque()) {
                    throw new EstoqueInsuficienteException(instrumento.getNome(),
                            instrumento.getQtdEstoque(), novaQuantidade);
                }
                item.setQuantidade(novaQuantidade);
                return;
            }
        }

        if (quantidade > instrumento.getQtdEstoque()) {
            throw new EstoqueInsuficienteException(instrumento.getNome(),
                    instrumento.getQtdEstoque(), quantidade);
        }
        itens.add(new ItemCompra(instrumento, quantidade));
    }

    public void removerItem(Instrumento instrumento) {
        itens.removeIf(item -> item.getInstrumento().getId() == instrumento.getId());
    }

    public BigDecimal calcularTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (ItemCompra item : itens) {
            total = total.add(item.getSubtotal());
        }
        return total;
    }

    public boolean isVazia() {
        return itens.isEmpty();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public LocalDateTime getDataCompra() {
        return dataCompra;
    }

    public void setDataCompra(LocalDateTime dataCompra) {
        this.dataCompra = dataCompra;
    }

    public List<ItemCompra> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }
}
