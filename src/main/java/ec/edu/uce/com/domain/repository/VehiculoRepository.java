package ec.edu.uce.com.domain.repository;

import ec.edu.uce.com.domain.model.Vehiculo;

public interface VehiculoRepository {

    public Vehiculo buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Vehiculo vehiculo);

    public void insertar(Vehiculo vehiculo);

}
