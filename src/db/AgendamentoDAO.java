package db;

import barberblack.Agendamento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AgendamentoDAO {
    
    public void salvar(Agendamento agendamento) {
        // SQL com os nomes REAIS das colunas no Workbench
        String sql = "INSERT INTO agendamentos (id_cliente_fk, id_profissional_fk, id_servico_fk, data_hora, status) VALUES (?, ?, ?, ?, ?)";
        
        Conexao conexao = new Conexao();
        Connection conn = conexao.conectar();
        
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            // Aqui esta mandando IDs fixos (1) só para testar se grava
            // Depois pode evoluir para pegar o ID real
            stmt.setInt(1, 1); // id_cliente_fk
            stmt.setInt(2, 1); // id_profissional_fk
            stmt.setInt(3, 1); // id_servico_fk
            stmt.setString(4, agendamento.getDataHora()); // data_hora
            stmt.setString(5, "Agendado"); // status
            
            stmt.execute();
            stmt.close();
            conn.close();
            System.out.println("GRAVOU NO BANCO COM SUCESSO!");
            
        } catch (SQLException e) {
            System.out.println("ERRO NO SQL: " + e.getMessage());
        }
    }
}