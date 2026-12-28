package ec.edu.uce.com.infrastructure.persistence.repository;

import ec.edu.uce.com.domain.model.Autor;
import ec.edu.uce.com.domain.repository.AutorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AutorRepositoryImpl implements AutorRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Autor buscarPorId(Integer id) {
        return this.entityManager.find(Autor.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        Autor autor = this.buscarPorId(id);
        if (autor != null) {
            this.entityManager.remove(autor);
        }
    }

    @Override
    public void actualizar(Autor autor) {
        this.entityManager.merge(autor);
    }

    @Override
    public void insertar(Autor autor) {
        this.entityManager.persist(autor);
    }

}
