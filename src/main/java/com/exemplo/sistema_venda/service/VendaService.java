package com.exemplo.sistema_venda.service;

import com.exemplo.sistema_venda.dto.ItemVendaResponseDTO;
import com.exemplo.sistema_venda.dto.VendaDTO;
import com.exemplo.sistema_venda.dto.VendaResponseDTO;
import com.exemplo.sistema_venda.model.Cliente;
import com.exemplo.sistema_venda.model.ItemVenda;
import com.exemplo.sistema_venda.model.Produto;
import com.exemplo.sistema_venda.dto.ItemvendaDTO;
import com.exemplo.sistema_venda.model.Venda;
import com.exemplo.sistema_venda.repository.ClienteRepository;
import com.exemplo.sistema_venda.repository.ItemVendaRepository;
import com.exemplo.sistema_venda.repository.ProdutoRepository;
import com.exemplo.sistema_venda.repository.VendaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class VendaService {

    private final VendaRepository vendaRepository;
    private final ProdutoRepository produtoRepository;
    private final ClienteRepository clienteRepository;
    private final ItemVendaRepository itemVendaRepository;

    public VendaService(VendaRepository vendaRepository, ProdutoRepository produtoRepository, ClienteRepository clienteRepository, ItemVendaRepository itemVendaRepository) {
        this.vendaRepository = vendaRepository;
        this.produtoRepository = produtoRepository;
        this.clienteRepository = clienteRepository;
        this.itemVendaRepository = itemVendaRepository;
    }

    private VendaResponseDTO converterParaResponse(Venda venda) {

        VendaResponseDTO dto = new VendaResponseDTO();

        dto.setId(venda.getId());
        dto.setCliente(venda.getCliente().getNome());
        dto.setDataHora(venda.getDataHora());
        dto.setValorTotal(venda.getValorTotal());

        List<ItemVendaResponseDTO> itensDTO = new ArrayList<>();

        List<ItemVenda> itensVenda = itemVendaRepository.findByVendaId(venda.getId());

        for (ItemVenda item : itensVenda) {

            ItemVendaResponseDTO itemDTO = new ItemVendaResponseDTO();

            itemDTO.setProduto(item.getProduto().getNome());
            itemDTO.setQuantidade(item.getQuantidade());
            itemDTO.setSubTotal(item.getSubTotal());

            itensDTO.add(itemDTO);
        }

        dto.setItens(itensDTO);

        return dto;
    }

    public VendaResponseDTO criar(VendaDTO dto) {

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() ->
                        new RuntimeException("Cliente não encontrado!"));

        Venda venda = new Venda();
        venda.setCliente(cliente);
        venda.setDataHora(LocalDateTime.now());
        venda.setValorTotal(0.0);

        venda = vendaRepository.save(venda);

        Double valorTotal = 0.0;

        for (ItemvendaDTO itemDTO : dto.getItens() ) {

            Produto produto = produtoRepository.findById(itemDTO.getProdutoId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado!"));

            if (itemDTO.getQuantidade() <= 0) {
                throw new RuntimeException("A quantidade deve ser maior que zero!");
            }

            if (itemDTO.getQuantidade() > produto.getQuantidade()) {
                throw new RuntimeException("Estoque insuficiente!");
            }

            produto.setQuantidade(produto.getQuantidade() - itemDTO.getQuantidade());

            produtoRepository.save(produto);

            Double subTotal = produto.getPreco() * itemDTO.getQuantidade();

            valorTotal += subTotal;

            ItemVenda itemVenda = new ItemVenda();

            itemVenda.setProduto(produto);

            itemVenda.setVenda(venda);

            itemVenda.setQuantidade(
                    itemDTO.getQuantidade());

            itemVenda.setSubTotal(subTotal);

            itemVendaRepository.save(itemVenda);
        }

        venda.setValorTotal(valorTotal);

        venda = vendaRepository.save(venda);

        venda = vendaRepository.findById(venda.getId())
                .orElseThrow(()-> new RuntimeException("Venda não encontrada!"));

        return converterParaResponse(venda);

    }

    public List<VendaResponseDTO> listar() {
        List<Venda> vendas = vendaRepository.findAll();

        List<VendaResponseDTO> resposta = new ArrayList<>();

        for (Venda venda : vendas) {
            resposta.add(converterParaResponse(venda));
        }

        return resposta;
    }

    public VendaResponseDTO buscar(Long id) {
        Venda venda = vendaRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Venda não encontrada!"));

        return converterParaResponse(venda);
    }
}
