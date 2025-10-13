package br.com.fiap.view;

import br.com.fiap.dao.InvestimentoDao;
import br.com.fiap.exception.DAOException;
import br.com.fiap.model.Investimento;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class InvestimentoView {
    public static void main( String[] args ) {
        try {
            InvestimentoDao investimentoDao = new InvestimentoDao();
            
            investimentoDao.insert(new Investimento("Banco do Brasil", 2000.0, LocalDate.of(2024, 12, 12), 1, "Ação", 2100.0));
            investimentoDao.insert(new Investimento("Tesouro Direto", 1500.0, LocalDate.of(2024, 11, 5), 1, "Renda Fixa", 1550.0));
            investimentoDao.insert(new Investimento("Fundos Imobiliários", 3000.0, LocalDate.of(2024, 10, 1), 1, "FII", 3200.0));
            investimentoDao.insert(new Investimento("CDB Santander", 1000.0, LocalDate.of(2024, 9, 20), 1, "Renda Fixa", 1025.0));
            investimentoDao.insert(new Investimento("Ações da FIAPTech", 2500.0, LocalDate.of(2024, 8, 10), 1, "Ação", 2700.0));

            System.out.println("\n5 investimentos cadastrados com sucesso!\n");

            List<Investimento> lista = investimentoDao.getAll();

            System.out.println("=== LISTA DE INVESTIMENTOS CADASTRADOS ===");
            for (Investimento i : lista) {
                System.out.printf(
                        "Nome: %-25s | Tipo: %-12s | Aplicado: R$ %.2f | Atual: R$ %.2f | Data: %s%n",
                        i.getNome(),
                        i.getTipoInvestimento(),
                        i.getValorAplicado(),
                        i.getValorAtual(),
                        i.getDataAplicacao()
                );
            }

            investimentoDao.close();

        } catch (DAOException | SQLException e){
            System.err.println(e.getMessage());
        }
    }
}
