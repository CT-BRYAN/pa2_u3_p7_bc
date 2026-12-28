package ec.edu.uce.com.infrastructure.persistence.repository;

import ec.edu.uce.com.domain.model.Libro;
import ec.edu.uce.com.domain.repository.LibroRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class LibroRepositoryImpl implements LibroRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Libro buscarPorId(Integer id) {
        return this.entityManager.find(Libro.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        Libro libro = this.buscarPorId(id);
        if (libro != null) {
            this.entityManager.remove(libro);
        }
    }

    @Override
    public void actualizar(Libro libro) {
        this.entityManager.merge(libro);
    }

    @Override
    public void insertar(Libro libro) {
        this.entityManager.persist(libro);
    }

}
