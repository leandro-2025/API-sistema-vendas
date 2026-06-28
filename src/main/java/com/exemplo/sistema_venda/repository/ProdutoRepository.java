package com.exemplo.sistema_venda.repository;

import com.exemplo.sistema_venda.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
