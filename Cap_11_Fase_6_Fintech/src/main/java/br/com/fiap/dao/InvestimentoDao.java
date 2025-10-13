package br.com.fiap.dao;

import br.com.fiap.exception.DAOException;
import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.model.Investimento;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class InvestimentoDao {

    private final Connection conexao;

    public InvestimentoDao() throws SQLException, DAOException {
        try {
            conexao = ConnectionFactory.getConnection();
        } catch (SQLException e) {
            throw new DAOException("Erro ao conectar com o banco de dados:" + e);
        }
    }

    public void insert(Investimento investimento) throws SQLException, DAOException {
        try{
            PreparedStatement stm = conexao.prepareStatement(
                    "INSERT INTO T_INVESTIMENTO (NOME, VL_APLICADO, DATA_APLICACAO, TIPO_INVESTIMENTO, ID_USUARIO, VL_ATUAL) VALUES (?, ?, ?, ?, ?, ?)"
            );
            stm.setString(1, investimento.getNome());
            stm.setDouble(2, investimento.getValorAplicado());
            stm.setDate(3, java.sql.Date.valueOf(investimento.getDataAplicacao()));
            stm.setString(4, investimento.getTipoInvestimento());
            stm.setLong(5, investimento.getIdUsuario());
            stm.setDouble(6, investimento.getValorAtual());
            stm.executeUpdate();
            stm.close();
        } catch (SQLException e){
            throw new DAOException("Erro ao cadastrar investimento: " + e);

        }

    }

    public List<Investimento> getAll() throws SQLException, DAOException {
        try{
            PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_INVESTIMENTO");
            ResultSet result = stm.executeQuery();
            List<Investimento> lista = new ArrayList<>();

            while (result.next()) {
                int id = result.getInt("ID_INVESTIMENTO");
                String nome = result.getString("NOME");
                String tipo = result.getString("TIPO_INVESTIMENTO");
                double aplicado = result.getDouble("VL_APLICADO");
                double atual = result.getDouble("VL_ATUAL");
                LocalDate dataAplicacao = result.getDate("DATA_APLICACAO").toLocalDate();
                int idUsuario = result.getInt("ID_USUARIO");

                lista.add(new Investimento(nome, aplicado, dataAplicacao, idUsuario, tipo, atual));
            }

            result.close();
            stm.close();
            return lista;
        } catch (SQLException e){
            throw new DAOException("Erro ao listar os investimentos: " + e);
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
