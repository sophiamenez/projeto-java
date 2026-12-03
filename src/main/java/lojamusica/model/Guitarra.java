package lojamusica.model;

import lojamusica.enums.TipoInstrumento;
import lojamusica.exception.DadosInvalidosException;

import java.math.BigDecimal;

public class Guitarra extends Instrumento {

    private String tipoCaptador;
    private String configuracaoCaptador;
    private int numeroCordas;
    private String tipoPonte;

    public Guitarra() {
        super(TipoInstrumento.GUITARRA);
    }

    public Guitarra(String nome, String descricao, String marca, BigDecimal preco, int qtdEstoque,
                    String tipoCaptador, String configuracaoCaptador, int numeroCordas, String tipoPonte) {
        super(TipoInstrumento.GUITARRA, nome, descricao, marca, preco, qtdEstoque);
        setTipoCaptador(tipoCaptador);
        setConfiguracaoCaptador(configuracaoCaptador);
        setNumeroCordas(numeroCordas);
        setTipoPonte(tipoPonte);
    }

    @Override
    public String getDetalhes() {
        return "Captador " + tipoCaptador + " (" + configuracaoCaptador + "), " + numeroCordas
                + " cordas, ponte " + tipoPonte;
    }

    public String getTipoCaptador() {
        return tipoCaptador;
    }

    public void setTipoCaptador(String tipoCaptador) {
        if (tipoCaptador == null || tipoCaptador.isBlank()) {
            throw new DadosInvalidosException("O tipo de captador é obrigatório.");
        }
        this.tipoCaptador = tipoCaptador.trim();
    }

    public String getConfiguracaoCaptador() {
        return configuracaoCaptador;
    }

    public void setConfiguracaoCaptador(String configuracaoCaptador) {
        if (configuracaoCaptador == null || configuracaoCaptador.isBlank()) {
            throw new DadosInvalidosException("A configuração do captador é obrigatória.");
        }
        this.configuracaoCaptador = configuracaoCaptador.trim();
    }

    public int getNumeroCordas() {
        return numeroCordas;
    }

    public void setNumeroCordas(int numeroCordas) {
        if (numeroCordas <= 0) {
            throw new DadosInvalidosException("O número de cordas deve ser maior que zero.");
        }
        this.numeroCordas = numeroCordas;
    }

    public String getTipoPonte() {
        return tipoPonte;
    }

    public void setTipoPonte(String tipoPonte) {
        if (tipoPonte == null || tipoPonte.isBlank()) {
            throw new DadosInvalidosException("O tipo de ponte é obrigatório.");
        }
        this.tipoPonte = tipoPonte.trim();
    }
}
