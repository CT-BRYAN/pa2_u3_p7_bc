package ec.edu.uce.com.infrastructure.persistence.repository;

import ec.edu.uce.com.domain.model.MatriculaVehicular;
import ec.edu.uce.com.domain.repository.MatriculaVehicularRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MatriculaVehicularRepositoryImpl implements MatriculaVehicularRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public MatriculaVehicular buscarPorId(Integer id) {

        return this.entityManager.find(MatriculaVehicular.class, id);

    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.remove(this.buscarPorId(id));
    }

    @Override
    public void actualizar(MatriculaVehicular matriculaVehicular) {
        this.entityManager.merge(matriculaVehicular);
    }

    @Override
    public void insertar(MatriculaVehicular matriculaVehicular) {
        this.entityManager.persist(matriculaVehicular);
    }

}
