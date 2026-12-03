package lojamusica.model;

import lojamusica.enums.TipoInstrumento;
import lojamusica.exception.DadosInvalidosException;

import java.math.BigDecimal;

public class Contrabaixo extends Instrumento {

    private int numeroCordas;
    private String tipoCaptador;
    private String configuracaoCaptador;
    private String tipoCircuito;
    private int numeroTrastes;

    public Contrabaixo() {
        super(TipoInstrumento.CONTRABAIXO);
    }

    public Contrabaixo(String nome, String descricao, String marca, BigDecimal preco, int qtdEstoque,
                       int numeroCordas, String tipoCaptador, String configuracaoCaptador,
                       String tipoCircuito, int numeroTrastes) {
        super(TipoInstrumento.CONTRABAIXO, nome, descricao, marca, preco, qtdEstoque);
        setNumeroCordas(numeroCordas);
        setTipoCaptador(tipoCaptador);
        setConfiguracaoCaptador(configuracaoCaptador);
        setTipoCircuito(tipoCircuito);
        setNumeroTrastes(numeroTrastes);
    }

    @Override
    public String getDetalhes() {
        return numeroCordas + " cordas, " + numeroTrastes + " trastes, captador " + tipoCaptador
                + " (" + configuracaoCaptador + "), circuito " + tipoCircuito;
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

    public String getTipoCircuito() {
        return tipoCircuito;
    }

    public void setTipoCircuito(String tipoCircuito) {
        if (tipoCircuito == null || tipoCircuito.isBlank()) {
            throw new DadosInvalidosException("O tipo de circuito é obrigatório.");
        }
        this.tipoCircuito = tipoCircuito.trim();
    }

    public int getNumeroTrastes() {
        return numeroTrastes;
    }

    public void setNumeroTrastes(int numeroTrastes) {
        if (numeroTrastes <= 0) {
            throw new DadosInvalidosException("O número de trastes deve ser maior que zero.");
        }
        this.numeroTrastes = numeroTrastes;
    }
}
