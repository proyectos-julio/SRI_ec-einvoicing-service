package com.ec.einvoicing.infrastructure.adapter.out.persistence.repository;

import com.ec.einvoicing.domain.model.Cliente;
import com.ec.einvoicing.domain.repository.ClienteRepository;
import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.ClienteEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@ApplicationScoped
class ClientePanacheRepository implements PanacheRepository<ClienteEntity> {
}

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    ClientePanacheRepository repository;

    @Override
    public Cliente save(Cliente cliente) {
        ClienteEntity entity = toEntity(cliente);
        if (entity.getId() == null) {
            repository.persist(entity);
        } else {
            entity = repository.getEntityManager().merge(entity);
        }
        return toDomain(entity);
    }

    @Override
    public Optional<Cliente> findById(Long id) {
        return repository.findByIdOptional(id).map(this::toDomain);
    }

    @Override
    public Optional<Cliente> findByEmpresaAndIdentificacion(Long empresaId, String identificacion) {
        return repository.find("empresaId = ?1 and identificacion = ?2", empresaId, identificacion)
                .firstResultOptional()
                .map(this::toDomain);
    }

    @Override
    public List<Cliente> listByEmpresa(Long empresaId, boolean onlyActive) {
        if (onlyActive) {
            return repository.list("empresaId = ?1 and activo = true", empresaId)
                    .stream().map(this::toDomain).collect(Collectors.toList());
        }
        return repository.list("empresaId = ?1", empresaId)
                .stream().map(this::toDomain).collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private ClienteEntity toEntity(Cliente domain) {
        if (domain == null)
            return null;
        ClienteEntity entity = new ClienteEntity();
        entity.setId(domain.getId());
        entity.setEmpresaId(domain.getEmpresaId());
        entity.setTipoIdentificacion(domain.getTipoIdentificacion());
        entity.setIdentificacion(domain.getIdentificacion());
        entity.setRazonSocial(domain.getRazonSocial());
        entity.setDireccion(domain.getDireccion());
        entity.setTelefono(domain.getTelefono());
        entity.setEmail(domain.getEmail());
        entity.setObligadoContabilidad(
                domain.getObligadoContabilidad() != null ? domain.getObligadoContabilidad() : false);
        entity.setActivo(domain.getActivo() != null ? domain.getActivo() : true);
        return entity;
    }

    private Cliente toDomain(ClienteEntity entity) {
        if (entity == null)
            return null;
        Cliente domain = new Cliente();
        domain.setId(entity.getId());
        domain.setEmpresaId(entity.getEmpresaId());
        domain.setTipoIdentificacion(entity.getTipoIdentificacion());
        domain.setIdentificacion(entity.getIdentificacion());
        domain.setRazonSocial(entity.getRazonSocial());
        domain.setDireccion(entity.getDireccion());
        domain.setTelefono(entity.getTelefono());
        domain.setEmail(entity.getEmail());
        domain.setObligadoContabilidad(entity.getObligadoContabilidad());
        domain.setActivo(entity.getActivo());
        return domain;
    }
}
