package br.com.fiap.view;

import br.com.fiap.dao.MetaFinanceiraDao;
import br.com.fiap.exception.DAOException;
import br.com.fiap.model.ContaBancaria;
import br.com.fiap.model.MetaFinanceira;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class MetaFinanceiraView {
    public static void main(String[] args) {
        try{
            MetaFinanceiraDao metaFinanceiraDao = new MetaFinanceiraDao();
            metaFinanceiraDao.insert(new MetaFinanceira("Comprar Notebook Y", 3499, 0, 1));
            metaFinanceiraDao.insert(new MetaFinanceira("Comprar roupa A" , 200, 0, 1));
            metaFinanceiraDao.insert(new MetaFinanceira("Comprar um mesa nova", 800, 0, 1));
            metaFinanceiraDao.insert(new MetaFinanceira("Comprar jogo B", 100, 0, 1));
            metaFinanceiraDao.insert(new MetaFinanceira("Comprar Celular Z", 2500, 0, 1));

            System.out.println("\n5 metas cadastradas com sucesso!\n");

            List<MetaFinanceira> lista = metaFinanceiraDao.getAll();

            System.out.println("=== LISTA DE CONTAS BANCÁRIAS CADASTRADAS ===");
            for (MetaFinanceira i : lista) {
                System.out.printf(
                        "Nome: %-25s | Valor objetivo: R$ %.2f | Valor atual: R$ %.2f ",
                        i.getNome(),
                        i.getValorObjetivo(),
                        i.getValorAtual()
                );
            }

            metaFinanceiraDao.close();

        }catch (SQLException | DAOException e) {
            System.err.println(e.getMessage());
        }
    }
}
