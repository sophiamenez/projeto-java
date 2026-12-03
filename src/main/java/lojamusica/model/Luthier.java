package lojamusica.model;

import lojamusica.enums.Especialidade;
import lojamusica.enums.StatusLuthier;
import lojamusica.exception.DadosInvalidosException;

public class Luthier extends Pessoa {

    private Especialidade especialidade;
    private int anosExperiencia;
    private StatusLuthier status = StatusLuthier.DISPONIVEL;

    public Luthier() {
    }

    public Luthier(String nome, String email, String cpf, String telefone,
                   Especialidade especialidade, int anosExperiencia) {
        super(nome, email, cpf, telefone);
        setEspecialidade(especialidade);
        setAnosExperiencia(anosExperiencia);
    }

    @Override
    public String getPerfil() {
        return "Luthier de " + (especialidade != null ? especialidade.getDescricao() : "-");
    }

    public Especialidade getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(Especialidade especialidade) {
        if (especialidade == null) {
            throw new DadosInvalidosException("A especialidade é obrigatória.");
        }
        this.especialidade = especialidade;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public void setAnosExperiencia(int anosExperiencia) {
        if (anosExperiencia < 0) {
            throw new DadosInvalidosException("Anos de experiência não pode ser negativo.");
        }
        this.anosExperiencia = anosExperiencia;
    }

    public StatusLuthier getStatus() {
        return status;
    }

    public void setStatus(StatusLuthier status) {
        this.status = status;
    }
}
