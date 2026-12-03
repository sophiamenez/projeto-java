package lojamusica.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoFactory {

    private static final String URL =
            "jdbc:mysql://localhost:3306/lojaMusica?useSSL=false"
                    + "&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo";

    // TROQUE pelos dados do SEU MySQL:
    private static final String USUARIO = "root";
    private static final String SENHA = "Sop@1324";

    private ConexaoFactory() {
        // classe utilitária: não se cria objeto dela
    }

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
