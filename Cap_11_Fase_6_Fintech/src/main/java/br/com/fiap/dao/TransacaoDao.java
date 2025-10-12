package br.com.fiap.dao;

import br.com.fiap.exception.DAOException;
import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.model.Transacao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TransacaoDao {

    private final Connection conexao;

    public TransacaoDao() throws SQLException, DAOException {
        try {
            conexao = ConnectionFactory.getConnection();
        } catch (SQLException e) {
            throw new DAOException("Erro ao conectar com o banco de dados:" + e);
        }
    }

    public void insert(Transacao transacao) throws SQLException, DAOException {
        try{
            PreparedStatement stm = conexao.prepareStatement(
                    "INSERT INTO T_TRANSACAO (NOME, VALOR, DATA_MOVIMENTO, VENCIMENTO, DESCRICAO, ID_USUARIO, ID_CATEGORIA) VALUES (?, ?, ?, ?, ?, ?, ?)"
            );
            stm.setString(1, transacao.getNome());
            stm.setDouble(2, transacao.getValor());
            stm.setDate(3, java.sql.Date.valueOf(transacao.getDataMovimento()));
            stm.setDate(4, transacao.getVencimento() != null ? java.sql.Date.valueOf(transacao.getVencimento()) : null);
            stm.setString(5, transacao.getDescricao());
            stm.setLong(6, transacao.getIdUsuario());
            stm.setLong(7, transacao.getIdCategoria());
            stm.executeUpdate();
            stm.close();
        } catch (SQLException e){
            throw new DAOException("Erro ao cadastrar transaçao: " + e);
        }

    }

    public List<Transacao> getAll() throws SQLException, DAOException {
        try{
            PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_TRANSACAO");
            ResultSet result = stm.executeQuery();
            List<Transacao> lista = new ArrayList<>();

            while (result.next()) {
                int id = result.getInt("ID_TRANSACAO");
                String nome = result.getString("NOME");
                double valor = result.getDouble("VALOR");
                LocalDate data = result.getDate("DATA_MOVIMENTO").toLocalDate();
                LocalDate vencimento = result.getDate("VENCIMENTO") != null ? result.getDate("VENCIMENTO").toLocalDate() : null;
                String descricao = result.getString("DESCRICAO");
                int idUsuario = result.getInt("ID_USUARIO");
                int idCategoria = result.getInt("ID_CATEGORIA");

                lista.add(new Transacao(nome, valor, data, idUsuario, idCategoria, descricao, vencimento));
            }

            result.close();
            stm.close();
            return lista;
        } catch (SQLException e){
            throw new DAOException("Erro ao listar as transações: " + e);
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
