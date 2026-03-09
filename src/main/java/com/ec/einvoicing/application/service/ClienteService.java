package com.ec.einvoicing.application.service;

import com.ec.einvoicing.domain.model.Cliente;
import com.ec.einvoicing.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class ClienteService {

    @Inject
    ClienteRepository clienteRepository;

    public Cliente save(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public Cliente getById(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }

    public Cliente getByEmpresaAndIdentificacion(Long empresaId, String identificacion) {
        return clienteRepository.findByEmpresaAndIdentificacion(empresaId, identificacion).orElse(null);
    }

    public List<Cliente> listByEmpresa(Long empresaId, boolean onlyActive) {
        return clienteRepository.listByEmpresa(empresaId, onlyActive);
    }

    public boolean delete(Long id) {
        clienteRepository.delete(id);
        return true;
    }
}
