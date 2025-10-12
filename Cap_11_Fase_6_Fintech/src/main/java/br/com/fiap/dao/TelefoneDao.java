package br.com.fiap.dao;

import br.com.fiap.exception.DAOException;
import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.model.Telefone;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TelefoneDao {

    private final Connection conexao;

    public TelefoneDao() throws SQLException, DAOException {
        try {
            conexao = ConnectionFactory.getConnection();
        } catch (SQLException e) {
            throw new DAOException("Erro ao conectar com o banco de dados:" + e);
        }
    }

    public void insert(Telefone telefone) throws SQLException, DAOException {
        try{
            PreparedStatement stm = conexao.prepareStatement(
                    "INSERT INTO T_TELEFONE (DDI, DDD, NUMERO, ID_USUARIO) VALUES (?, ?, ?, ?)"
            );
            stm.setString(1, telefone.getDdi());
            stm.setString(2, telefone.getDdd());
            stm.setString(3, telefone.getNumero());
            stm.setLong(4, telefone.getIdUsuario());
            stm.executeUpdate();
            stm.close();
        } catch (SQLException e){
            throw new DAOException("Erro ao cadastrar telefone: " + e);
        }
    }

    public List<Telefone> getAll() throws SQLException, DAOException {
        try {
            PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_TELEFONE");
            ResultSet result = stm.executeQuery();
            List<Telefone> lista = new ArrayList<>();

            while (result.next()) {
                int id = result.getInt("ID_TELEFONE");
                String ddi = result.getString("DDI");
                String ddd = result.getString("DDD");
                String numero = result.getString("NUMERO");
                int idUsuario = result.getInt("ID_USUARIO");

                lista.add(new Telefone(ddi, ddd, numero, idUsuario));

                result.close();
                stm.close();
                return lista;
            }
        } catch (SQLException e){
            throw new DAOException("Erro ao listar os telefones: " + e);
        }
        return null;
    }

    public void close() throws SQLException, DAOException {
        try {
            conexao.close();
        } catch (SQLException e) {
            throw new DAOException("Erro ao fechar conexão com o banco", e);
        }
    }
}
