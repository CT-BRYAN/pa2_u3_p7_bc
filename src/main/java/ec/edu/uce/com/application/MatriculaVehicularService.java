package ec.edu.uce.com.application;

import ec.edu.uce.com.domain.model.MatriculaVehicular;
import ec.edu.uce.com.domain.repository.MatriculaVehicularRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MatriculaVehicularService {

    @Inject
    private MatriculaVehicularRepository matriculaVehicularRepository;

    public MatriculaVehicular buscarPorId(Integer id) {
        return this.matriculaVehicularRepository.buscarPorId(id);

    }

    public void eliminar(Integer id) {
        this.matriculaVehicularRepository.eliminar(id);
    }

    public void actualizar(MatriculaVehicular matriculaVehicular) {
        this.matriculaVehicularRepository.actualizar(matriculaVehicular);
    }

    public void insertar(MatriculaVehicular matriculaVehicular) {
        this.matriculaVehicularRepository.insertar(matriculaVehicular);
    }

}
