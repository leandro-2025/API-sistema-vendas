package com.exemplo.sistema_venda.controller;

import com.exemplo.sistema_venda.dto.VendaDTO;
import com.exemplo.sistema_venda.dto.VendaResponseDTO;
import com.exemplo.sistema_venda.model.Venda;
import com.exemplo.sistema_venda.service.VendaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendas")
public class VendaController {

    private final VendaService vendaService;

    public VendaController(VendaService vendaService) {
        this.vendaService = vendaService;
    }

    @PostMapping
    public VendaResponseDTO criar(@RequestBody VendaDTO dto) {
        return vendaService.criar(dto);
    }

    @GetMapping
    public List<VendaResponseDTO> listar() {
        return vendaService.listar();
    }

    @GetMapping("/{id}")
    public VendaResponseDTO buscarPorId(@PathVariable Long id) {
        return vendaService.buscar(id);
    }
}
