package com.ec.einvoicing.infrastructure.adapter.out.persistence.repository;

import com.ec.einvoicing.domain.model.ClientePrecioProducto;
import com.ec.einvoicing.domain.repository.ClientePrecioProductoRepository;
import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.ClientePrecioProductoEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@ApplicationScoped
class ClientePrecioProductoPanacheRepository implements PanacheRepository<ClientePrecioProductoEntity> {
}

@ApplicationScoped
public class ClientePrecioProductoRepositoryImpl implements ClientePrecioProductoRepository {

    @Inject
    ClientePrecioProductoPanacheRepository repository;

    @Override
    public ClientePrecioProducto save(ClientePrecioProducto precio) {
        ClientePrecioProductoEntity entity = repository
                .find("clienteId = ?1 and productoId = ?2",
                        precio.getClienteId(), precio.getProductoId())
                .firstResultOptional()
                .orElse(new ClientePrecioProductoEntity());

        entity.setClienteId(precio.getClienteId());
        entity.setProductoId(precio.getProductoId());
        entity.setPrecio(precio.getPrecio());

        if (entity.getId() == null) {
            repository.persist(entity);
        } else {
            repository.getEntityManager().merge(entity);
        }
        return toDomain(entity);
    }

    @Override
    public Optional<ClientePrecioProducto> findByClienteAndProducto(Long clienteId, Long productoId) {
        return repository.find("clienteId = ?1 and productoId = ?2", clienteId, productoId)
                .firstResultOptional()
                .map(this::toDomain);
    }

    @Override
    public List<ClientePrecioProducto> listByCliente(Long clienteId) {
        return repository.find("clienteId = ?1 JOIN FETCH producto", clienteId)
                .stream().map(this::toDomain).collect(Collectors.toList());
    }

    @Override
    public void deleteByClienteAndProducto(Long clienteId, Long productoId) {
        repository.delete("clienteId = ?1 and productoId = ?2", clienteId, productoId);
    }

    private ClientePrecioProducto toDomain(ClientePrecioProductoEntity entity) {
        if (entity == null)
            return null;
        ClientePrecioProducto domain = new ClientePrecioProducto();
        domain.setId(entity.getId());
        domain.setClienteId(entity.getClienteId());
        domain.setProductoId(entity.getProductoId());
        domain.setPrecio(entity.getPrecio());

        if (entity.getProducto() != null) {
            domain.setProductoCodigo(entity.getProducto().getCodigoPrincipal());
            domain.setProductoNombre(entity.getProducto().getNombre());
        }

        return domain;
    }
}
