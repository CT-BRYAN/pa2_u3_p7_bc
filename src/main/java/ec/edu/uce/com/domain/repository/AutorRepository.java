package ec.edu.uce.com.domain.repository;

import ec.edu.uce.com.domain.model.Autor;

public interface AutorRepository {

    Autor buscarPorId(Integer id);

    void eliminar(Integer id);

    void actualizar(Autor autor);

    void insertar(Autor autor);

}
