package br.senai.repository;

import br.senai.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    List<Produto> findByDescricaoContainingIgnoreCase(String descricao);

    List<Produto> findByPrecoGreaterThan(BigDecimal preco);

    List<Produto> findByCategoriaNomeIgnoreCase(String nomeCategoria);

    @Query("select p from Produto p where p.preco between :precoMin and :precoMax")
    List<Produto> buscarPorFaixaDePreco(BigDecimal precoMin, BigDecimal precoMax);

    @Query("select p from Produto p join p.categoria c where lower(c.nome) = lower(:nomeCategoria)")
    List<Produto> buscarPorNomeDaCategoria(String nomeCategoria);

    @Query("select p from Produto p order by p.preco desc")
    List<Produto> listarOrdenadosPorPrecoDecrescente();
}