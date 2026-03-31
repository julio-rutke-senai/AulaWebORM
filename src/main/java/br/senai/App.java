package br.senai;

import br.senai.dao.ProdutoDAO;
import br.senai.model.Produto;
import br.senai.util.HibernateUtil;

import java.math.BigDecimal;
import java.util.List;

public class App {

    public static void main(String[] args) {
        ProdutoDAO produtoDAO = new ProdutoDAO();

        try {
            // 1. Salvar produtos
            Produto p1 = new Produto("Notebook", new BigDecimal("3500.00"));
            Produto p2 = new Produto("Mouse", new BigDecimal("80.00"));

            produtoDAO.salvar(p1);
            produtoDAO.salvar(p2);

            // 2. Buscar por código
            Produto produtoBuscado = produtoDAO.buscarPorCodigo(1L);
            System.out.println("Produto encontrado: " + produtoBuscado);

            // 3. Atualizar
            if (produtoBuscado != null) {
                produtoBuscado.setDescricao("Notebook Gamer");
                produtoBuscado.setPreco(new BigDecimal("5200.00"));
                produtoDAO.atualizar(produtoBuscado);
            }

            // 4. Listar todos
            List<Produto> produtos = produtoDAO.listarTodos();
            System.out.println("\nLista de produtos:");
            produtos.forEach(System.out::println);

            // 5. Excluir
            produtoDAO.excluir(2L);

            System.out.println("\nLista após exclusão:");
            produtoDAO.listarTodos().forEach(System.out::println);

        } finally {
            HibernateUtil.shutdown();
        }
    }
}