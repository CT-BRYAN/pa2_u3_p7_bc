package ec.edu.uce.com.application;

import ec.edu.uce.com.domain.model.Autor;
import ec.edu.uce.com.domain.repository.AutorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class AutorService {

    @Inject
    private AutorRepository autorRepository;

    public Autor buscarPorId(Integer id) {
        return this.autorRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.autorRepository.eliminar(id);
    }

    public void actualizar(Autor autor) {
        this.autorRepository.actualizar(autor);
    }

    public void insertar(Autor autor) {
        this.autorRepository.insertar(autor);
    }

}
