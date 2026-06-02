package repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Produto;
import util.Conexao;

public class ProdutoRepository {
    
    public List<Produto> listarTodos() {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produto";

        try (Connection con = Conexao.getConexao()) {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Produto p = new Produto();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setQtde(rs.getInt("qtde"));
                produtos.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return produtos;
    }

    public Produto listarPorId(int id) {
        String sql = "SELECT * FROM produto where id = ?";

        try (Connection con = Conexao.getConexao()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                Produto p = new Produto();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setQtde(rs.getInt("qtde"));
                return p;
            }
            
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean adicionar(Produto produto) {
        String sql = "INSERT INTO produto (nome, qtde) VALUES (?, ?)";
        
        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {
            /* Carregar os parametros da consulta */
            ps.setString(1, produto.getNome());
            ps.setInt(2, produto.getQtde());
            
            if (ps.executeUpdate() > 0)
                return true;
            
        }catch (SQLException e) {
            e.printStackTrace();
            
        }

        return false;
    }

    public boolean atualizar(Produto produto, int qtde) {
        String sql = "UPDATE produto set qtde = ? WHERE id = ?";
        
        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, produto.getQtde() - qtde);
            ps.setInt(2, produto.getId());
            
            if (ps.executeUpdate() > 0) 
                return true;
            
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
