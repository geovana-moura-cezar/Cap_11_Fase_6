
package br.com.fiap.dao;

import br.com.fiap.exception.DAOException;
import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.model.MetaFinanceira;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MetaFinanceiraDao {

    private final Connection conexao;

    public MetaFinanceiraDao() throws SQLException, DAOException {
        try {
            conexao = ConnectionFactory.getConnection();
        } catch (SQLException e) {
            throw new DAOException("Erro ao conectar com o banco de dados:" + e);
        }
    }

    public void insert(MetaFinanceira meta) throws SQLException, DAOException {
        try{
            PreparedStatement stm = conexao.prepareStatement(
                    "INSERT INTO T_META_FINANCEIRA (NOME, DESCRICAO, VL_OBJETIVO, VL_ATUAL, DATA_LIMITE, ID_USUARIO) VALUES (?, ?, ?, ?, ?, ?)"
            );
            stm.setString(1, meta.getNome());
            stm.setString(2, meta.getDescricao());
            stm.setDouble(3, meta.getValorObjetivo());
            stm.setDouble(4, meta.getValorAtual());
            stm.setDate(5, java.sql.Date.valueOf(meta.getDataLimite()));
            stm.setLong(6, meta.getIdUsuario());
            stm.executeUpdate();
            stm.close();
        } catch (SQLException e){
            throw new DAOException("Erro ao cadastrar meta: " + e);
        }

    }

    public List<MetaFinanceira> getAll() throws SQLException, DAOException {
        try{
            PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_META_FINANCEIRA");
            ResultSet result = stm.executeQuery();
            List<MetaFinanceira> lista = new ArrayList<>();

            while (result.next()) {
                int id = result.getInt("ID_META");
                String nome = result.getString("NOME");
                String descricao = result.getString("DESCRICAO");
                double objetivo = result.getDouble("VL_OBJETIVO");
                double atual = result.getDouble("VL_ATUAL");
                LocalDate data = result.getDate("DATA_LIMITE").toLocalDate();
                int idUsuario = result.getInt("ID_USUARIO");

                lista.add(new MetaFinanceira(nome, objetivo, atual, idUsuario, data, descricao));
            }

            result.close();
            stm.close();
            return lista;
        } catch (SQLException e){
            throw new DAOException("Erro ao listar as metas: " + e);
        }
    }

    public void close() throws SQLException, DAOException {
        try {
            conexao.close();
        } catch (SQLException e){
            throw new DAOException("Erro ao fechar conexão com o banco", e);
        }
    }
}
