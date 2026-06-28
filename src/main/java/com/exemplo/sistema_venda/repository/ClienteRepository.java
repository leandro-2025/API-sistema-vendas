package com.exemplo.sistema_venda.repository;

import com.exemplo.sistema_venda.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
