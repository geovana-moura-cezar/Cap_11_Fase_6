package br.com.fiap.view;

import br.com.fiap.dao.TelefoneDao;
import br.com.fiap.exception.DAOException;
import br.com.fiap.model.MetaFinanceira;
import br.com.fiap.model.Telefone;

import java.sql.SQLException;
import java.util.List;

public class TelefoneView {
    public static void main(String[] args) {
        try{
            TelefoneDao telefoneDao = new TelefoneDao();
            telefoneDao.insert(new Telefone("55", "51","123456789", 1));
            telefoneDao.insert(new Telefone("55", "52","123456789", 1));
            telefoneDao.insert(new Telefone("55", "53","123456789", 1));
            telefoneDao.insert(new Telefone("55", "54","123456789", 1));
            telefoneDao.insert(new Telefone("55", "55","123456789", 1));

            System.out.println("\n5 telefones cadastrados com sucesso!\n");

            List<Telefone> lista = telefoneDao.getAll();

            System.out.println("=== LISTA DE CONTAS BANCÁRIAS CADASTRADAS ===");
            for (Telefone i : lista) {
                System.out.printf(
                        "DDI: %-25s | DDD: %-25s | Número: %-25s ",
                        i.getDdi(),
                        i.getDdd(),
                        i.getNumero()
                );
            }

            telefoneDao.close();

        } catch (DAOException | SQLException e) {
            System.err.println( "Erro no acesso ao banco: " + e.getMessage());
        }
    }
}
