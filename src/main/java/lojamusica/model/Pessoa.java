package lojamusica.model;

import lojamusica.exception.DadosInvalidosException;

/**
 * Classe abstrata: não existe "uma pessoa qualquer", só Usuario ou Luthier.
 * Guarda o que os dois têm em comum.
 */
public abstract class Pessoa {

    private int id;
    private String nome;
    private String email;
    private String cpf;
    private String telefone;

    protected Pessoa() {
    }

    protected Pessoa(String nome, String email, String cpf, String telefone) {
        setNome(nome);
        setEmail(email);
        setCpf(cpf);
        setTelefone(telefone);
    }

    /** Método abstrato: cada subclasse responde do seu jeito (polimorfismo). */
    public abstract String getPerfil();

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
            throw new DadosInvalidosException("O nome é obrigatório.");
        }
        this.nome = nome.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@") || email.contains(" ")) {
            throw new DadosInvalidosException("E-mail inválido.");
        }
        this.email = email.trim().toLowerCase();
    }

    public String getCpf() {
        return cpf;
    }

    /** Aceita "123.456.789-09" ou "12345678909" e guarda só os números. */
    public void setCpf(String cpf) {
        String numeros = (cpf == null) ? "" : cpf.replaceAll("\\D", "");
        if (numeros.length() != 11) {
            throw new DadosInvalidosException("O CPF deve ter 11 dígitos.");
        }
        this.cpf = numeros;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        if (telefone == null || telefone.isBlank()) {
            throw new DadosInvalidosException("O telefone é obrigatório.");
        }
        this.telefone = telefone.trim();
    }

    @Override
    public String toString() {
        return nome + " (" + getPerfil() + ")";
    }
}
