package com.ec.einvoicing.infrastructure.adapter.out.persistence.repository;

import com.ec.einvoicing.domain.model.Producto;
import com.ec.einvoicing.domain.repository.ProductoRepository;
import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.ProductoEntity;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Page;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.ec.einvoicing.domain.model.PaginatedResult;

@ApplicationScoped
class ProductoPanacheRepository implements PanacheRepository<ProductoEntity> {
}

@ApplicationScoped
public class ProductoRepositoryImpl implements ProductoRepository {

    @Inject
    ProductoPanacheRepository repository;

    @Override
    public Producto save(Producto producto) {
        ProductoEntity entity = toEntity(producto);
        if (entity.getId() == null) {
            repository.persist(entity);
        } else {
            entity = repository.getEntityManager().merge(entity);
        }
        return toDomain(entity);
    }

    @Override
    public Optional<Producto> findById(Long id) {
        return repository.findByIdOptional(id).map(this::toDomain);
    }

    @Override
    public Optional<Producto> findByEmpresaAndCodigoPrincipal(Long empresaId, String codigoPrincipal) {
        return repository.find("empresaId = ?1 and codigoPrincipal = ?2", empresaId, codigoPrincipal)
                .firstResultOptional()
                .map(this::toDomain);
    }

    @Override
    public Optional<Producto> findByEmpresaAndCodBarra(Long empresaId, String codBarra) {
        return repository.find("empresaId = ?1 and codBarra = ?2", empresaId, codBarra)
                .firstResultOptional()
                .map(this::toDomain);
    }

    @Override
    public PaginatedResult<Producto> listByEmpresa(Long empresaId, boolean onlyActive, int page, int size) {
        PanacheQuery<ProductoEntity> query;
        if (onlyActive) {
            query = repository.find("empresaId = ?1 and activo = true", empresaId);
        } else {
            query = repository.find("empresaId = ?1", empresaId);
        }

        query.page(Page.of(page, size));

        List<Producto> products = query.stream()
                .map(this::toDomain)
                .collect(Collectors.toList());

        return new PaginatedResult<>(products, query.count(), query.pageCount(), page);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private ProductoEntity toEntity(Producto domain) {
        if (domain == null)
            return null;
        ProductoEntity entity = new ProductoEntity();
        entity.setId(domain.getId());
        entity.setEmpresaId(domain.getEmpresaId());
        entity.setCodigoPrincipal(domain.getCodigoPrincipal());
        entity.setCodigoAuxiliar(domain.getCodigoAuxiliar());
        entity.setCodBarra(domain.getCodBarra());
        entity.setNombre(domain.getNombre());
        entity.setPrecioUnitario(domain.getPrecioUnitario());
        entity.setTipoProducto(domain.getTipoProducto());
        entity.setCodigoPorcentajeIva(domain.getCodigoPorcentajeIva());
        entity.setTarifaIva(domain.getTarifaIva() != null ? domain.getTarifaIva() : 0.0);
        entity.setActivo(domain.getActivo() != null ? domain.getActivo() : true);
        return entity;
    }

    private Producto toDomain(ProductoEntity entity) {
        if (entity == null)
            return null;
        Producto domain = new Producto();
        domain.setId(entity.getId());
        domain.setEmpresaId(entity.getEmpresaId());
        domain.setCodigoPrincipal(entity.getCodigoPrincipal());
        domain.setCodigoAuxiliar(entity.getCodigoAuxiliar());
        domain.setCodBarra(entity.getCodBarra());
        domain.setNombre(entity.getNombre());
        domain.setPrecioUnitario(entity.getPrecioUnitario());
        domain.setTipoProducto(entity.getTipoProducto());
        domain.setCodigoPorcentajeIva(entity.getCodigoPorcentajeIva());
        domain.setTarifaIva(entity.getTarifaIva());
        domain.setActivo(entity.getActivo());
        return domain;
    }
}
