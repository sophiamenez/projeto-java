package lojamusica.exception;

/**
 * Lançada quando o cliente pede mais unidades do que existem em estoque.
 * É uma exceção verificada: quem chama é obrigado a tratar (try/catch).
 */
public class EstoqueInsuficienteException extends Exception {

    private static final long serialVersionUID = 1L;

    public EstoqueInsuficienteException(String instrumento, int disponivel, int solicitado) {
        super("Estoque insuficiente para \"" + instrumento + "\": disponível " + disponivel
                + ", solicitado " + solicitado + ".");
    }
}
