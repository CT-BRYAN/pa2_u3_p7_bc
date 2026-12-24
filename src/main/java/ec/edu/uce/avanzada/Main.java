package ec.edu.uce.avanzada;

import java.time.LocalDate;

import ec.edu.uce.avanzada.application.ClienteService;
import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PedidoService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.model.Pedido;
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
    @Inject
    private ClienteService clienteService;
    @Inject
    private PedidoService pedidoService;

    @Override
    public int run(String... args) throws Exception {

        Cliente c1 = new Cliente();
        c1.setCedula("1236958745");
        c1.setNombre("Bryan");

        Pedido pedido1 = new Pedido();
        pedido1.setFecha(LocalDate.now());
        pedido1.setNumero("PED-001");
        pedido1.setCliente(c1);

        Pedido pedido2 = new Pedido();
        pedido2.setFecha(LocalDate.now());
        pedido2.setNumero("PED-002");
        pedido2.setCliente(c1);

        Pedido pedido3 = new Pedido();
        pedido3.setFecha(LocalDate.now());
        pedido3.setNumero("PED-003");
        pedido3.setCliente(c1);

        this.clienteService.insertar(c1);

        return 0;
    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

}
