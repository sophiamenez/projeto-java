package lojamusica.exception;

/**
 * Lançada quando um dado informado é inválido (nome vazio, CPF errado, preço negativo...).
 * É uma RuntimeException (não verificada) para não poluir todos os setters com "throws".
 */
public class DadosInvalidosException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
}
