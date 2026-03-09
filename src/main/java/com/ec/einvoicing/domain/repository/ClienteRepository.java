package com.ec.einvoicing.domain.repository;

import com.ec.einvoicing.domain.model.Cliente;
import java.util.List;
import java.util.Optional;

public interface ClienteRepository {
    Cliente save(Cliente cliente);

    Optional<Cliente> findById(Long id);

    Optional<Cliente> findByEmpresaAndIdentificacion(Long empresaId, String identificacion);

    List<Cliente> listByEmpresa(Long empresaId, boolean onlyActive);

    void delete(Long id);
}
