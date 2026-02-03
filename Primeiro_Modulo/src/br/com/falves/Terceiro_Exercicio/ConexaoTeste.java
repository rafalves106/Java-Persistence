/**
 * @author falvesmac
 */

package br.com.falves.Terceiro_Exercicio;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoTeste {
    public Connection connect(String url) {
        try {
            Connection con = DriverManager.getConnection(url,"postgres", "admin");
            System.out.println("✅ Sucesso! Conexão realizada com o Banco.");
            return con;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }

    public void disconnect(Connection c){
        try {
            if((c != null) && !c.isClosed()){
                c.close();
                System.out.println("Conexão fechada com sucesso!");
            }
        } catch (SQLException e){
            System.out.println("Erro ao fechar conexão: " + e.getMessage());
        }
    }

}