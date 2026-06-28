package com.exemplo.sistema_venda.dto;

import java.util.List;

public class VendaDTO {

    private Long clienteId;

    private List<ItemvendaDTO> itens;

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public List<ItemvendaDTO> getItens() {
        return itens;
    }

    public void setItens(List<ItemvendaDTO> itens) {
        this.itens = itens;
    }

}
