package ec.edu.uce.com.domain.repository;

import ec.edu.uce.com.domain.model.MatriculaVehicular;

public interface MatriculaVehicularRepository {

    public MatriculaVehicular buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(MatriculaVehicular matriculaVehicular);

    public void insertar(MatriculaVehicular matriculaVehicular);

}
