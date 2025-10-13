package br.com.fiap.view;

import br.com.fiap.dao.ContaBancariaDao;
import br.com.fiap.exception.DAOException;
import br.com.fiap.model.ContaBancaria;
import br.com.fiap.model.Investimento;

import java.sql.SQLException;
import java.util.List;

public class ContaBancariaView {
    public static void main(String[] args) {
        try {
            ContaBancariaDao contaBancariaDao = new ContaBancariaDao();

            contaBancariaDao.insert(new ContaBancaria(1, "Nubank", "1111111111111111", 1200));
            contaBancariaDao.insert(new ContaBancaria(1, "Itaú", "2222222222222222", 1200));
            contaBancariaDao.insert(new ContaBancaria(1, "Santander", "3333333333333333", 1200));
            contaBancariaDao.insert(new ContaBancaria(1, "Banrisul", "4444444444444444", 1200));
            contaBancariaDao.insert(new ContaBancaria(1, "Bradesco", "5555555555555555", 1200));

            System.out.println("\n5 contas bancárias cadastradas com sucesso!\n");

            List<ContaBancaria> lista = contaBancariaDao.getAll();

            System.out.println("=== LISTA DE CONTAS BANCÁRIAS CADASTRADAS ===");
            for (ContaBancaria i : lista) {
                System.out.printf(
                        "Nome: %-25s | Número: %-12s | Saldo: R$ %.2f ",
                        i.getNomeBanco(),
                        i.getNumeroCartao(),
                        i.getSaldoAtual()
                );
            }
            contaBancariaDao.close();

        } catch (DAOException | SQLException e){
        System.err.println(e.getMessage());
    }
    }
}
