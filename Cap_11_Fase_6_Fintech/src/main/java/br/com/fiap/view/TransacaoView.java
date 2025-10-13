package br.com.fiap.view;

import br.com.fiap.dao.TransacaoDao;
import br.com.fiap.exception.DAOException;
import br.com.fiap.model.Telefone;
import br.com.fiap.model.Transacao;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class TransacaoView {
    public static void main(String[] args) {
        try{
            TransacaoDao transacaoDao = new TransacaoDao();
            transacaoDao.insert(new Transacao("Linha A", 16.90, LocalDate.of(2025, 05, 12), 1, 1));
            transacaoDao.insert(new Transacao("Linha B", 19.90, LocalDate.of(2025, 05, 12), 1, 1));
            transacaoDao.insert(new Transacao("Linha C", 20.90, LocalDate.of(2025, 05, 12), 1, 1));
            transacaoDao.insert(new Transacao("Linha D", 15.90, LocalDate.of(2025, 05, 12), 1, 1));
            transacaoDao.insert(new Transacao("Linha E", 18.90, LocalDate.of(2025, 05, 12), 1, 1));

            System.out.println("\n5 transações cadastradas com sucesso!\n");

            List<Transacao> lista = transacaoDao.getAll();

            System.out.println("=== LISTA DE CONTAS BANCÁRIAS CADASTRADAS ===");
            for (Transacao i : lista) {
                System.out.printf(
                        "Nome: %-25s | Data: %-25s | Valor: R$ %.2f",
                        i.getNome(),
                        i.getDataMovimento(),
                        i.getValor()

                );
            }

            transacaoDao.close();

        }catch (SQLException | DAOException e){
            System.err.println( "Erro no acesso ao banco: " + e.getMessage());
        }
    }
}
