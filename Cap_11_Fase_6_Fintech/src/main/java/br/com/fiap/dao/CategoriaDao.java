package br.com.fiap.dao;

import br.com.fiap.exception.DAOException;
import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.model.Categoria;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDao {

    private final Connection conexao;

    public CategoriaDao() throws DAOException {
        try {
            conexao = ConnectionFactory.getConnection();
        } catch (SQLException e) {
            throw new DAOException("Erro ao conectar com o banco de dados:" + e);
        }
    }

    public void insert(Categoria categoria) throws SQLException, DAOException {
        try {
            PreparedStatement stm = conexao.prepareStatement(
                    "INSERT INTO T_CATEGORIA (NOME, TIPO) VALUES (?, ?)"
            );
            stm.setString(1, categoria.getNome());
            stm.setString(2, categoria.getTipo());
            stm.executeUpdate();
            stm.close();
        } catch (SQLException e) {
            throw new DAOException("Erro ao cadastrar categoria: " + e);
        }

    }

    public List<Categoria> getAll() throws SQLException, DAOException {
        try {
            PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_CATEGORIA");
            ResultSet result = stm.executeQuery();
            List<Categoria> lista = new ArrayList<>();

            while (result.next()) {
                int id = result.getInt("ID_CATEGORIA");
                String nome = result.getString("NOME");
                String tipo = result.getString("TIPO");
                lista.add(new Categoria(nome, tipo));
            }

            result.close();
            stm.close();
            return lista;
        } catch (SQLException e){
            throw new DAOException("Erro ao listar as categorias: " + e);
        }
    }

    public void close() throws SQLException, DAOException {
        try {
            conexao.close();
        } catch (SQLException e) {
            throw new DAOException("Erro ao fechar conexão com o banco", e);
        }
    }
}
