package lojamusica.model;

import lojamusica.exception.DadosInvalidosException;

public class Usuario extends Pessoa {

    /** Guarda o HASH da senha, nunca a senha em texto puro. */
    private String senha;

    public Usuario() {
    }

    public Usuario(String nome, String email, String cpf, String telefone, String senhaHash) {
        super(nome, email, cpf, telefone);
        setSenha(senhaHash);
    }

    @Override
    public String getPerfil() {
        return "Cliente";
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        if (senha == null || senha.isBlank()) {
            throw new DadosInvalidosException("A senha é obrigatória.");
        }
        this.senha = senha;
    }
}
