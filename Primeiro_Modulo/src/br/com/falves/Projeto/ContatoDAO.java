/**
 * @author falvesmac
 */

package br.com.falves.Projeto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ContatoDAO {
    Conexao conexao = new Conexao();

    public void save(Contato contato){
        Connection c = conexao.connect();
        String sql = "INSERT INTO contatos (nome, email) VALUES (?, ?)";
        System.out.println("Inserindo contato: " + contato);

        if (c != null ) {
            try {
                PreparedStatement stmt = c.prepareStatement(sql);
                stmt.setString(1, contato.getNome());
                stmt.setString(2, contato.getEmail());
                stmt.execute();
                stmt.close();
                System.out.println("Sucesso! Contato salvo.");
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public void update(Contato contato){
        Connection c = conexao.connect();
        String sql = "UPDATE contatos SET nome = ?, email = ? WHERE id = ?";
        System.out.println("Alterando contato id: " + contato.getId());

        if (c != null ) {
            try {
                PreparedStatement stmt = c.prepareStatement(sql);
                stmt.setString(1, contato.getNome());
                stmt.setString(2, contato.getEmail());
                stmt.setInt(3, contato.getId());
                stmt.execute();
                stmt.close();
                System.out.println("Sucesso! Contato alterado.");
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public void deleteByID(int id){
        Connection c = conexao.connect();
        String sql = "DELETE FROM contatos WHERE id = ?";
        System.out.println("Deletando contato id: " + id);

        if (c != null ) {
            try {
                PreparedStatement stmt = c.prepareStatement(sql);
                stmt.setInt(1, id);
                stmt.execute();
                stmt.close();
                System.out.println("Sucesso! Contato deletado.");
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public List<Contato> getContatos(){
        Connection c = conexao.connect();
        String sql = "SELECT * FROM contatos";
        List<Contato> contatos = new ArrayList<>();

        if (c != null ) {
            try {
                PreparedStatement stmt = c.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String nome = rs.getString("nome");
                    String email = rs.getString("email");
                    contatos.add(new Contato(id, nome, email));
                }
                stmt.close();
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        if (contatos.isEmpty()){
            System.out.println("Nenhum contato encontrado.");
        } else {
            System.out.println("Contatos encontrados: ");
        }
        return contatos;
    }
}