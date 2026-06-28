package com.exemplo.sistema_venda.controller;

import com.exemplo.sistema_venda.ErrorResponse;
import com.exemplo.sistema_venda.model.Produto;
import com.exemplo.sistema_venda.service.ProdutoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping
    public List<Produto> listar() {
        return produtoService.listar();
    }

    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        return produtoService.buscar(id);
    }

    @PostMapping
    public Produto criar(@RequestBody Produto produto) {
        return produtoService.salvar(produto);
    }

    @PutMapping("/{id}")
    public Produto atualizarProdutoPorId(@PathVariable Long id, @RequestBody Produto produtoNovo) {
        return produtoService.atualizar(id, produtoNovo);
    }

    @DeleteMapping("/{id}")
    public String deletarPorId(@PathVariable Long id) {
        produtoService.deletar(id);

        return "Produto deletado com sucesso!";
    }
}
