package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    public Connection conectar() {
        try {
            // Caminho para o banco de dados no MySQL
            String url = "jdbc:mysql://localhost:3306/barberblack_db"; 

            String user = "root"; 
            String password = "96246330"; // Tente a senha que você usou na primeira vez que instalou o MySQL
            
            // Registra o driver do MySQL (importante para o NetBeans 13)
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Estabelece a conexão
            return DriverManager.getConnection(url, user, password);
            
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
            return null;
        }
    }
}