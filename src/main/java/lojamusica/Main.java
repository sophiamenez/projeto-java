package lojamusica;

import lojamusica.util.ConexaoFactory;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    /** Por enquanto só testa a conexão. Depois vai abrir a tela de login. */
    public static void main(String[] args) {
        try (Connection conexao = ConexaoFactory.getConexao()) {
            System.out.println("Conexão com o banco realizada com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao conectar no banco: " + e.getMessage());
        }
    }
}
