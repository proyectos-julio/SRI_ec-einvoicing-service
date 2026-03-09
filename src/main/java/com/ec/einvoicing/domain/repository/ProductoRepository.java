package com.ec.einvoicing.domain.repository;

import com.ec.einvoicing.domain.model.Producto;
import com.ec.einvoicing.domain.model.PaginatedResult;
import java.util.Optional;

public interface ProductoRepository {
    Producto save(Producto producto);

    Optional<Producto> findById(Long id);

    Optional<Producto> findByEmpresaAndCodigoPrincipal(Long empresaId, String codigoPrincipal);

    Optional<Producto> findByEmpresaAndCodBarra(Long empresaId, String codBarra);

    PaginatedResult<Producto> listByEmpresa(Long empresaId, boolean onlyActive, int page, int size);

    void delete(Long id);
}
