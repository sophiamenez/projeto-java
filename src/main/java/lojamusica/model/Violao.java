package lojamusica.model;

import lojamusica.enums.TipoInstrumento;
import lojamusica.exception.DadosInvalidosException;

import java.math.BigDecimal;

public class Violao extends Instrumento {

    private String tipoCorda;
    private int numeroCordas;
    private String tipoCorpo;
    private boolean eletroacustico;

    public Violao() {
        super(TipoInstrumento.VIOLAO);
    }

    public Violao(String nome, String descricao, String marca, BigDecimal preco, int qtdEstoque,
                  String tipoCorda, int numeroCordas, String tipoCorpo, boolean eletroacustico) {
        super(TipoInstrumento.VIOLAO, nome, descricao, marca, preco, qtdEstoque);
        setTipoCorda(tipoCorda);
        setNumeroCordas(numeroCordas);
        setTipoCorpo(tipoCorpo);
        this.eletroacustico = eletroacustico;
    }

    @Override
    public String getDetalhes() {
        return "Cordas de " + tipoCorda + ", " + numeroCordas + " cordas, corpo " + tipoCorpo
                + (eletroacustico ? ", eletroacústico" : ", acústico");
    }

    public String getTipoCorda() {
        return tipoCorda;
    }

    public void setTipoCorda(String tipoCorda) {
        if (tipoCorda == null || tipoCorda.isBlank()) {
            throw new DadosInvalidosException("O tipo de corda é obrigatório.");
        }
        this.tipoCorda = tipoCorda.trim();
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

    public String getTipoCorpo() {
        return tipoCorpo;
    }

    public void setTipoCorpo(String tipoCorpo) {
        if (tipoCorpo == null || tipoCorpo.isBlank()) {
            throw new DadosInvalidosException("O tipo de corpo é obrigatório.");
        }
        this.tipoCorpo = tipoCorpo.trim();
    }

    public boolean isEletroacustico() {
        return eletroacustico;
    }

    public void setEletroacustico(boolean eletroacustico) {
        this.eletroacustico = eletroacustico;
    }
}
