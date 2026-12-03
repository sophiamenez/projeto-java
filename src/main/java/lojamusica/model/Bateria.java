package lojamusica.model;

import lojamusica.enums.TipoInstrumento;
import lojamusica.exception.DadosInvalidosException;

import java.math.BigDecimal;

public class Bateria extends Instrumento {

    private String tipoBateria;
    private int numeroPecas;
    private String materialCasco;  // opcional no banco
    private String tipoPratos;     // opcional no banco

    public Bateria() {
        super(TipoInstrumento.BATERIA);
    }

    public Bateria(String nome, String descricao, String marca, BigDecimal preco, int qtdEstoque,
                   String tipoBateria, int numeroPecas, String materialCasco, String tipoPratos) {
        super(TipoInstrumento.BATERIA, nome, descricao, marca, preco, qtdEstoque);
        setTipoBateria(tipoBateria);
        setNumeroPecas(numeroPecas);
        this.materialCasco = materialCasco;
        this.tipoPratos = tipoPratos;
    }

    @Override
    public String getDetalhes() {
        return "Bateria " + tipoBateria + " de " + numeroPecas + " peças"
                + (materialCasco != null && !materialCasco.isBlank() ? ", casco de " + materialCasco : "")
                + (tipoPratos != null && !tipoPratos.isBlank() ? ", pratos " + tipoPratos : "");
    }

    public String getTipoBateria() {
        return tipoBateria;
    }

    public void setTipoBateria(String tipoBateria) {
        if (tipoBateria == null || tipoBateria.isBlank()) {
            throw new DadosInvalidosException("O tipo de bateria é obrigatório.");
        }
        this.tipoBateria = tipoBateria.trim();
    }

    public int getNumeroPecas() {
        return numeroPecas;
    }

    public void setNumeroPecas(int numeroPecas) {
        if (numeroPecas <= 0) {
            throw new DadosInvalidosException("O número de peças deve ser maior que zero.");
        }
        this.numeroPecas = numeroPecas;
    }

    public String getMaterialCasco() {
        return materialCasco;
    }

    public void setMaterialCasco(String materialCasco) {
        this.materialCasco = materialCasco;
    }

    public String getTipoPratos() {
        return tipoPratos;
    }

    public void setTipoPratos(String tipoPratos) {
        this.tipoPratos = tipoPratos;
    }
}
