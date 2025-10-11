package br.com.fiap.dao;

import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.model.Categoria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {

    private Connection conexao;

    public CategoriaDAO() {
        try {
            this.conexao = ConnectionFactory.getConnection();
        } catch (SQLException e) {
            System.err.println("Erro ao obter conexão: " + e.getMessage());
        }
    }

    // Método GET ALL - Recupera todas as categorias
    public List<Categoria> getAll() {
        List<Categoria> categorias = new ArrayList<>();
        String sql = "SELECT * FROM CATEGORIA";
        
        try (PreparedStatement ps = conexao.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Categoria categoria = new Categoria(
                    rs.getLong("ID_CATEGORIA"),
                    rs.getString("NOME"),
                    rs.getString("TIPO")
                );
                categorias.add(categoria);
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao buscar categorias: " + e.getMessage());
        }
        
        return categorias;
    }

    // Método INSERT - Insere uma nova categoria
    public void insert(Categoria categoria) {
        String sql = "INSERT INTO CATEGORIA (ID_CATEGORIA, NOME, TIPO) VALUES (?, ?, ?)";
        
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setLong(1, categoria.getIdCategoria());
            ps.setString(2, categoria.getNome());
            ps.setString(3, categoria.getTipo());
            
            ps.executeUpdate();
            System.out.println("Categoria inserida com sucesso!");
            
        } catch (SQLException e) {
            System.err.println("Erro ao inserir categoria: " + e.getMessage());
        }
    }
}