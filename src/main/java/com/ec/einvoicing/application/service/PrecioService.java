package com.ec.einvoicing.application.service;

import com.ec.einvoicing.domain.model.ClientePrecioProducto;
import com.ec.einvoicing.domain.repository.ClientePrecioProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class PrecioService {

    @Inject
    ClientePrecioProductoRepository precioRepository;

    public ClientePrecioProducto setClientProductPrice(Long clienteId, Long productoId, Double precio) {
        ClientePrecioProducto cpp = new ClientePrecioProducto();
        cpp.setClienteId(clienteId);
        cpp.setProductoId(productoId);
        cpp.setPrecio(precio);
        return precioRepository.save(cpp);
    }

    public List<ClientePrecioProducto> listPricesByClient(Long clienteId) {
        return precioRepository.listByCliente(clienteId);
    }

    public boolean removeClientProductPrice(Long clienteId, Long productoId) {
        precioRepository.deleteByClienteAndProducto(clienteId, productoId);
        return true;
    }
}
