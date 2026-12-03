package lojamusica.model;

import lojamusica.enums.TipoInstrumento;
import lojamusica.exception.DadosInvalidosException;
import lojamusica.exception.EstoqueInsuficienteException;

import java.math.BigDecimal;

/**
 * Classe abstrata: o catálogo só tem Violão, Guitarra, Contrabaixo ou Bateria.
 * Cada subclasse acrescenta seus próprios atributos (tabela filha no banco).
 */
public abstract class Instrumento {

    private int id;
    private String nome;
    private String descricao;
    private String marca;
    private BigDecimal preco;
    private int qtdEstoque;
    private final TipoInstrumento tipo; // definido pela subclasse, não muda

    protected Instrumento(TipoInstrumento tipo) {
        this.tipo = tipo;
    }

    protected Instrumento(TipoInstrumento tipo, String nome, String descricao, String marca,
                          BigDecimal preco, int qtdEstoque) {
        this.tipo = tipo;
        setNome(nome);
        setDescricao(descricao);
        setMarca(marca);
        setPreco(preco);
        setQtdEstoque(qtdEstoque);
    }

    /** Cada subclasse descreve suas características específicas. */
    public abstract String getDetalhes();

    /** Diminui o estoque ao concluir uma compra. */
    public void baixarEstoque(int quantidade) throws EstoqueInsuficienteException {
        if (quantidade <= 0) {
            throw new DadosInvalidosException("A quantidade deve ser maior que zero.");
        }
        if (quantidade > qtdEstoque) {
            throw new EstoqueInsuficienteException(nome, qtdEstoque, quantidade);
        }
        qtdEstoque -= quantidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new DadosInvalidosException("O nome do instrumento é obrigatório.");
        }
        this.nome = nome.trim();
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.isBlank()) {
            throw new DadosInvalidosException("A marca é obrigatória.");
        }
        this.marca = marca.trim();
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        if (preco == null || preco.signum() < 0) {
            throw new DadosInvalidosException("O preço não pode ser negativo.");
        }
        this.preco = preco;
    }

    public int getQtdEstoque() {
        return qtdEstoque;
    }

    public void setQtdEstoque(int qtdEstoque) {
        if (qtdEstoque < 0) {
            throw new DadosInvalidosException("O estoque não pode ser negativo.");
        }
        this.qtdEstoque = qtdEstoque;
    }

    public TipoInstrumento getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return nome + " - " + marca + " (R$ " + preco + ")";
    }
}
