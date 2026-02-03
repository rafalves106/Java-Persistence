/**
 * @author falvesmac
 */

package br.com.falves.Segundo_Exercicio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsercaoTeste {
    public static void main(String[] args) {
        ConexaoTeste conexaoTeste = new ConexaoTeste();
        String url = "jdbc:postgresql://localhost:5432/postgres";
        Connection c = conexaoTeste.connect(url);
        String sql = "INSERT INTO contatos (nome, email) VALUES (?, ?)";

        if (c != null ) {
            try {
                PreparedStatement stmt = c.prepareStatement(sql);
                stmt.setString(1, "Rafael Alves");
                stmt.setString(2, "rafael@email.com");
                stmt.execute();
                stmt.close();
                System.out.println("Inserção de dados completa com sucesso.");
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }

            conexaoTeste.disconnect(c);
        }
    }

}