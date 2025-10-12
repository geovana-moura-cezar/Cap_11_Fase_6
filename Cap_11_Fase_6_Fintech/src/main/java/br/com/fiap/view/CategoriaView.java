package br.com.fiap.view;

import br.com.fiap.dao.CategoriaDao;
import br.com.fiap.exception.DAOException;
import br.com.fiap.model.Categoria;
import br.com.fiap.model.Investimento;

import java.sql.SQLException;
import java.util.List;

public class CategoriaView {
    public static void main(String[] args) {
        try{
            CategoriaDao categoriaDao = new CategoriaDao();

            categoriaDao.insert(new Categoria("Venda Amigurumi", "RECEITA"));
            categoriaDao.insert(new Categoria("Venda Tapete", "RECEITA"));
            categoriaDao.insert(new Categoria("Venda Bolsa", "RECEITA"));
            categoriaDao.insert(new Categoria("Compra Linhas", "DESPESA"));
            categoriaDao.insert(new Categoria("Compra Botões", "DESPESA"));

            System.out.println("\n5 trasnsações cadastradas com sucesso!\n");

            List<Categoria> lista = categoriaDao.getAll();

            System.out.println("=== LISTA DE CATEGORIAS DE TRANSAÇÕES CADASTRADAS ===");
            for (Categoria i : lista) {
                System.out.printf(
                        "Nome: %-25s | Tipo: %-12s ",
                        i.getNome(),
                        i.getTipo()
                );
            }

            categoriaDao.close();
        } catch (DAOException | SQLException e){
            System.err.println(e.getMessage());
        }
    }
}
