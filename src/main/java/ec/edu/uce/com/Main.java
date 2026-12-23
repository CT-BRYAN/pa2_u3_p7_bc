package ec.edu.uce.com;

import java.time.LocalDate;

import ec.edu.uce.com.application.MatriculaVehicularService;
import ec.edu.uce.com.domain.model.MatriculaVehicular;
import ec.edu.uce.com.domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private MatriculaVehicularService service;

    @Override
    public int run(String... args) throws Exception {

        Vehiculo v1 = new Vehiculo();
        v1.setMarca("BMW");
        v1.setModelo("BMW M3 GTR GT (E46)");

        MatriculaVehicular m1 = new MatriculaVehicular();
        m1.setFechaVencimiento(LocalDate.of(2027, 10, 15));
        m1.setPlaca("PLT-0513");
        m1.setVehiculo(v1);

        this.service.insertar(m1);
        MatriculaVehicular mVehicular = this.service.buscarPorId(m1.getId());
        System.out.println(mVehicular);

        return 0;
    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }
}
