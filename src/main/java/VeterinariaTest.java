import org.junit.jupiter.api.test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.logging.Logger;

public class VeterinariaTest {

    private static final Logger LOG = Logger.getLogger(VeterinariaTest.class.getName());

    @Test
    void testAssertTrue_agregarMascota() {
        LOG.info("Inicio test AssertTrue - agregarMascota");
        Veterinaria vet = new Veterinaria("Vida Animal", "Calle 30", "125689", 30000);
        boolean agregado = vet.agregarMascota("Lola", "Perro", "Pincher", 5, "123", "Carlos");
        assertTrue(agregado);
        LOG.info("Fin test AssertTrue - agregarMascota");
    }

    @Test
    void testAssertFalse_mascotaDuplicada() {
        LOG.info("Inicio test AssertFalse - mascotaDuplicada");
        Veterinaria vet = new Veterinaria("Vida Animal", "Calle 30", "125689", 30000);
        vet.agregarMascota("Lola", "Perro", "Pincher", 5, "123", "Carlos");
        boolean agregadoDuplicado = vet.agregarMascota("Lola", "Perro", "Pincher", 5, "123", "Carlos");
        assertFalse(agregadoDuplicado);
        LOG.info("Fin test AssertFalse - mascotaDuplicada");
    }

    @Test
    void testAssertEquals_buscarMascota() {
        LOG.info("Inicio test AssertEquals - buscarMascota");
        Veterinaria vet = new Veterinaria("Vida Animal", "Calle 30", "125689", 30000);
        vet.agregarMascota("Lola", "Perro", "Pincher", 5, "123", "Carlos");
        Mascota encontrada = vet.buscarMascota("123");
        assertEquals("Lola", encontrada.getNombre());
        LOG.info("Fin test AssertEquals - buscarMascota");
    }

    @Test
    void testAssertNotEquals_diferentesMascotas() {
        LOG.info("Inicio test AssertNotEquals - diferentesMascotas");
        Veterinaria vet = new Veterinaria("Vida Animal", "Calle 30", "125689", 30000);
        vet.agregarMascota("Lola", "Perro", "Pincher", 5, "123", "Carlos");
        vet.agregarMascota("Rocky", "Perro", "Criollo", 3, "456", "Julian");
        Mascota m1 = vet.buscarMascota("123");
        Mascota m2 = vet.buscarMascota("456");
        assertNotEquals(m1.getNumIdentificacion(), m2.getNumIdentificacion());
        LOG.info("Fin test AssertNotEquals - diferentesMascotas");
    }

    @Test
    void testAssertNull_busquedaInexistente() {
        LOG.info("Inicio test AssertNull - busquedaInexistente");
        Veterinaria vet = new Veterinaria("Vida Animal", "Calle 30", "125689", 30000);
        Mascota inexistente = vet.buscarMascota("999");
        assertNull(inexistente);
        LOG.info("Fin test AssertNull - busquedaInexistente");
    }

    @Test
    void testAssertNotNull_busquedaExistente() {
        LOG.info("Inicio test AssertNotNull - busquedaExistente");
        Veterinaria vet = new Veterinaria("Vida Animal", "Calle 30", "125689", 30000);
        vet.agregarMascota("Lola", "Perro", "Pincher", 5, "123", "Carlos");
        Mascota encontrada = vet.buscarMascota("123");
        assertNotNull(encontrada);
        LOG.info("Fin test AssertNotNull - busquedaExistente");
    }

    @Test
    void testAssertThrows_actualizarMascotaInexistente() {
        LOG.info("Inicio test AssertThrows - actualizarMascotaInexistente");
        Veterinaria vet = new Veterinaria("Vida Animal", "Calle 30", "125689", 30000);

        assertThrows(IllegalArgumentException.class, () -> {
            Mascota m = vet.buscarMascota("999");
            if (m == null) {
                throw new IllegalArgumentException("Mascota no encontrada");
            }
            m.setNombre("NuevoNombre");
        });

        LOG.info("Fin test AssertThrows - actualizarMascotaInexistente");
    }
}
8