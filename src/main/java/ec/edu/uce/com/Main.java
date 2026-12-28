package ec.edu.uce.com;

import ec.edu.uce.com.application.MatriculaVehicularService;
import ec.edu.uce.com.domain.model.MatriculaVehicular;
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

        MatriculaVehicular m2 = service.buscarPorId(1);
        System.out.println(m2);

        return 0;
    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }
}
