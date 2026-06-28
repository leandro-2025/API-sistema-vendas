package com.exemplo.sistema_venda.service;

import com.exemplo.sistema_venda.model.Produto;
import com.exemplo.sistema_venda.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> listar() {
        return produtoRepository.findAll();
    }

    public Produto buscar(Long id) {
        return produtoRepository.findById(id).orElseThrow(()-> new RuntimeException("Produto não encontrado!"));
    }

    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Produto atualizar(Long id, Produto produtoNovo) {
        Produto produtoExistente = produtoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Produto não encontrado!"));

        produtoExistente.setNome(produtoNovo.getNome());
        produtoExistente.setQuantidade(produtoNovo.getQuantidade());
        produtoExistente.setPreco(produtoNovo.getPreco());

        return produtoRepository.save(produtoExistente);
    }

    public void deletar(Long id) {
        produtoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Produto não encontrado!"));

        produtoRepository.deleteById(id);
    }
}
