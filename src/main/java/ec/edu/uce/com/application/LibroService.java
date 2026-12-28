package ec.edu.uce.com.application;

import ec.edu.uce.com.domain.model.Libro;
import ec.edu.uce.com.domain.repository.LibroRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class LibroService {

    @Inject
    private LibroRepository libroRepository;

    public Libro buscarPorId(Integer id) {
        return this.libroRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.libroRepository.eliminar(id);
    }

    public void actualizar(Libro libro) {
        this.libroRepository.actualizar(libro);
    }

    public void insertar(Libro libro) {
        this.libroRepository.insertar(libro);
    }

}
