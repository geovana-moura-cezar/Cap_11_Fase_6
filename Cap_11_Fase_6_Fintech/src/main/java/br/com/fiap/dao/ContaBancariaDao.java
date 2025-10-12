package br.com.fiap.dao;

import br.com.fiap.exception.DAOException;
import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.model.ContaBancaria;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContaBancariaDao {

    private final Connection conexao;

    public ContaBancariaDao() throws SQLException, DAOException {
        try {
            conexao = ConnectionFactory.getConnection();
        } catch (SQLException e) {
            throw new DAOException("Erro ao conectar com o banco de dados:" + e);
        }
    }

    public void insert(ContaBancaria conta) throws SQLException, DAOException {
        try{
            PreparedStatement stm = conexao.prepareStatement(
                    "INSERT INTO T_CONTA_BANCARIA (NM_BANCO, NR_CARTAO, SALDO_ATUAL, ID_USUARIO) VALUES (?, ?, ?, ?)"
            );
            stm.setString(1, conta.getNomeBanco());
            stm.setString(2, conta.getNumeroCartao());
            stm.setDouble(3, conta.getSaldoAtual());
            stm.setLong(4, conta.getIdUsuario());
            stm.executeUpdate();
            stm.close();
        } catch (SQLException e){
            throw new DAOException("Erro ao cadastrar conta bancária: " + e);
        }

    }

    public List<ContaBancaria> getAll() throws SQLException, DAOException {
        try {
            PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_CONTA_BANCARIA");
            ResultSet result = stm.executeQuery();
            List<ContaBancaria> lista = new ArrayList<>();

            while (result.next()) {
                int id = result.getInt("ID_CONTA");
                String nomeBanco = result.getString("NM_BANCO");
                String numeroCartao = result.getString("NR_CARTAO");
                double saldoAtual = result.getDouble("SALDO_ATUAL");
                int idUsuario = result.getInt("ID_USUARIO");

                lista.add(new ContaBancaria(idUsuario, nomeBanco, numeroCartao, saldoAtual));
            }

            result.close();
            stm.close();
            return lista;
        } catch (SQLException e) {
            throw new DAOException("Erro ao listar as contas bancárias: " + e);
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
