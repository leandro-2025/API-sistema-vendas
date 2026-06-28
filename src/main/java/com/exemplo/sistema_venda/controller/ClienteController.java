package com.exemplo.sistema_venda.controller;

import com.exemplo.sistema_venda.model.Cliente;
import com.exemplo.sistema_venda.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public Cliente criar(@RequestBody Cliente cliente) {
        return clienteService.salvar(cliente);
    }

    @GetMapping
    public List<Cliente> listar() {
        return clienteService.listar();
    }

    @GetMapping("/{id}")
    public Cliente buscarClientePorId(@PathVariable Long id) {
        return clienteService.buscar(id);
    }

    @PutMapping("/{id}")
    public Cliente atualizarPorId(@PathVariable Long id, @RequestBody Cliente clienteNovo) {
        return clienteService.atualizar(id, clienteNovo);
    }

    @DeleteMapping("/{id}")
    public String deletarPorId(@PathVariable Long id) {
        clienteService.deletar(id);

        return "Cliente deletado com sucesso!";
    }
}
