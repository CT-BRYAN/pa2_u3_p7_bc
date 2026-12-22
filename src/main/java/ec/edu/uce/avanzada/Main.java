package ec.edu.uce.avanzada;

import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.model.Persona;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PersonaService personaService;
    @Inject
    private PasaporteService pasaporteService;

    @Override
    public int run(String... args) throws Exception {

        // Insertar persona sin pasaporte
        /*
         * Persona p1 = new Persona();
         * p1.setCedula("2563984547");
         * p1.setNombre("BRYAN");
         * 
         * this.personaService.insertar(p1);
         */
        // Insertar persona con su pasaporte
        /*
         * Persona p2 = new Persona();
         * p2.setCedula("256398575");
         * p2.setNombre("JUAN");
         * //this.personaService.insertar(p2);//tengo que genarar un desencadenamiento
         * en cascada
         * 
         * Pasaporte pa2 = new Pasaporte();
         * pa2.setFechaEmision(LocalDate.now());
         * pa2.setNumero("1153481651560000");
         * pa2.setPersona(p2);
         * 
         * this.pasaporteService.insertar(pa2);
         */

        Persona persona = this.personaService.buscarPorId(1);
        System.out.println(persona);
        Pasaporte pasaporte = this.pasaporteService.buscarPorId(2);
        System.out.println(pasaporte);

        return 0;
    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

}
