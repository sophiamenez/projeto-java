package lojamusica.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Fábrica de conexões JDBC com o MySQL.
 * Os DAOs chamam ConexaoFactory.getConexao() sempre que precisam falar com o banco.
 */
public class ConexaoFactory {

    private static final String URL =
            "jdbc:mysql://localhost:3306/lojaMusica?useSSL=false"
                    + "&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo";

    // TROQUE pelos dados do SEU MySQL:
    private static final String USUARIO = "root";
    private static final String SENHA = "SUA_SENHA_AQUI";

    private ConexaoFactory() {
        // classe utilitária: não se cria objeto dela
    }

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
