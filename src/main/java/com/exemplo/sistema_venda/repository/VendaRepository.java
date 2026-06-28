package com.exemplo.sistema_venda.repository;

import com.exemplo.sistema_venda.model.Venda;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendaRepository extends JpaRepository<Venda, Long> {
}
