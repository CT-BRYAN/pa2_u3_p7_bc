package ec.edu.uce.com.application;

import ec.edu.uce.com.domain.model.Vehiculo;
import ec.edu.uce.com.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    private VehiculoRepository vehiculoRepository;

    public Vehiculo buscarPorId(Integer id) {
        return this.vehiculoRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.vehiculoRepository.eliminar(id);
    }

    public void actualizar(Vehiculo vehiculo) {
        this.vehiculoRepository.actualizar(vehiculo);
    }

    public void insertar(Vehiculo vehiculo) {
        this.vehiculoRepository.insertar(vehiculo);
    }

}
