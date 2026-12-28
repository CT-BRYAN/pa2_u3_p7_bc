package ec.edu.uce.com;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.com.application.AutorService;
import ec.edu.uce.com.domain.model.Autor;
import ec.edu.uce.com.domain.model.Libro;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private AutorService autorService;

    @Override
    public int run(String... args) throws Exception {

        Autor autor = new Autor();
        autor.setNombre("Juan Rulfo");
        autor.setNacionalidad("Mexicano");

        Libro libro1 = new Libro();
        libro1.setIsbn("978-0305984455");
        libro1.setFechaPublicacion(LocalDate.of(1995, 3, 19));
        libro1.setAutor(autor);

        Libro libro2 = new Libro();
        libro2.setIsbn("879-03025746387");
        libro2.setFechaPublicacion(LocalDate.of(19530, 9, 1));
        libro2.setAutor(autor);

        autor.setLibros(List.of(libro1, libro2));
        autorService.insertar(autor);

        return 0;
    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }
}
