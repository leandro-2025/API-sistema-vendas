package com.exemplo.sistema_venda.service;

import com.exemplo.sistema_venda.model.Cliente;
import com.exemplo.sistema_venda.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente salvar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    public Cliente buscar(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Cliente não encontrado!"));
    }

    public Cliente atualizar(Long id, Cliente clienteNovo) {
        Cliente clienteExistente = clienteRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Cliente não encontrado!"));

        clienteExistente.setNome(clienteNovo.getNome());
        clienteExistente.setEmail(clienteNovo.getEmail());

        return clienteRepository.save(clienteExistente);
    }

    public void deletar(Long id) {
        clienteRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Cliente não encontrado com este iD!"));

        clienteRepository.deleteById(id);
    }
}
