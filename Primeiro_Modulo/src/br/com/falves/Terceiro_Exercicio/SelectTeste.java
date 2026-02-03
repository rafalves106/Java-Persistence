/**
 * @author falvesmac
 */

package br.com.falves.Terceiro_Exercicio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SelectTeste {
    public static void main(String[] args) {
        ConexaoTeste conexaoTeste = new ConexaoTeste();
        String url = "jdbc:postgresql://localhost:5432/postgres";
        Connection c = conexaoTeste.connect(url);

        String sql = "SELECT * FROM contatos";

        if (c != null ) {
            try {
                PreparedStatement stmt = c.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();

                boolean encontrouAlguem = false;

                while (rs.next()) {
                    encontrouAlguem = true;

                    int id = rs.getInt("id");
                    String nome = rs.getString("nome");
                    String email = rs.getString("email");
                    System.out.println("ID: " + id + " - Nome: " + nome + " - Email: " + email);
                }

                if (!encontrouAlguem) {
                    System.out.println("Nenhum dado encontrado.");
                }
                stmt.close();
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }

            conexaoTeste.disconnect(c);
        }
    }

}