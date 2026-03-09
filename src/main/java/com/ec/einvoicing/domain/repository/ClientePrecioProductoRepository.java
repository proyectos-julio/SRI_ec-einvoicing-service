package com.ec.einvoicing.domain.repository;

import com.ec.einvoicing.domain.model.ClientePrecioProducto;
import java.util.List;
import java.util.Optional;

public interface ClientePrecioProductoRepository {
    ClientePrecioProducto save(ClientePrecioProducto precio);

    Optional<ClientePrecioProducto> findByClienteAndProducto(Long clienteId, Long productoId);

    List<ClientePrecioProducto> listByCliente(Long clienteId);

    void deleteByClienteAndProducto(Long clienteId, Long productoId);
}
