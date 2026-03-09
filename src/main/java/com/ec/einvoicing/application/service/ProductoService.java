package com.ec.einvoicing.application.service;

import com.ec.einvoicing.domain.model.PaginatedResult;
import com.ec.einvoicing.domain.model.Producto;
import com.ec.einvoicing.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProductoService {

    @Inject
    ProductoRepository productoRepository;

    public Producto save(Producto producto) {
        return productoRepository.save(producto);
    }

    public Producto getById(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

    public Producto getByEmpresaAndCodigo(Long empresaId, String codigoPrincipal) {
        return productoRepository.findByEmpresaAndCodigoPrincipal(empresaId, codigoPrincipal).orElse(null);
    }

    public Producto getByEmpresaAndCodBarra(Long empresaId, String codBarra) {
        return productoRepository.findByEmpresaAndCodBarra(empresaId, codBarra).orElse(null);
    }

    public PaginatedResult<Producto> listByEmpresa(Long empresaId, boolean onlyActive, int page, int size) {
        return productoRepository.listByEmpresa(empresaId, onlyActive, page, size);
    }

    public boolean delete(Long id) {
        productoRepository.delete(id);
        return true;
    }
}
