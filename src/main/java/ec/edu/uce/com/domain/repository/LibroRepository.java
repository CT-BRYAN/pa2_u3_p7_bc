package ec.edu.uce.com.domain.repository;

import ec.edu.uce.com.domain.model.Libro;

public interface LibroRepository {

    Libro buscarPorId(Integer id);

    void eliminar(Integer id);

    void actualizar(Libro libro);

    void insertar(Libro libro);

}
