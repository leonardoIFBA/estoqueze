package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    private static final String url = "jdbc:mysql://localhost:3306/meu_banco";
    private static final String usuario = "root";
    private static final String senha = "0275";

    public static Connection getConexao(){
        Connection conexao = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");            
            conexao = DriverManager.getConnection(url, usuario, senha);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Não foi possível se conectar ao banco");
            e.printStackTrace();
        }
        return conexao;
    }
}
