package ec.edu.uce.com.infrastructure.persistence.repository;

import ec.edu.uce.com.domain.model.Vehiculo;
import ec.edu.uce.com.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements VehiculoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Vehiculo buscarPorId(Integer id) {

        return this.entityManager.find(Vehiculo.class, id);

    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.remove(this.buscarPorId(id));
    }

    @Override
    public void actualizar(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void insertar(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }

}
