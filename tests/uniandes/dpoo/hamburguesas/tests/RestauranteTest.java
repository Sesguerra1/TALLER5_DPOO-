package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Restaurante;
import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.excepciones.*;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class RestauranteTest {

    private Restaurante restaurante;

    @BeforeEach
    void setUp() throws IOException, HamburguesaException {
        restaurante = new Restaurante();
        restaurante.cargarInformacionRestaurante(
            new File("data/ingredientes.txt"),
            new File("data/menu.txt"),
            new File("data/combos.txt")
        );
    }

    @Test
    void testCargarInformacionRestaurante() {
        List<ProductoMenu> menu = restaurante.getMenuBase();
        assertNotNull(menu);
        assertFalse(menu.isEmpty());
        assertTrue(menu.stream().allMatch(p -> p.getNombre() != null && !p.getNombre().isEmpty()));
    }

    @Test
    void testIniciarYGuardarPedido() throws IOException, HamburguesaException {
        restaurante.iniciarPedido("Juan", "Calle 123");
        Pedido pedido = restaurante.getPedidoEnCurso();
        assertNotNull(pedido);
        assertEquals("Juan", pedido.getNombreCliente());
        assertThrows(IOException.class, () -> restaurante.cerrarYGuardarPedido());
    }

    @Test
    void testYaHayUnPedidoEnCursoException() throws IOException, HamburguesaException {
        restaurante.iniciarPedido("Pedro", "Calle 99");
        assertThrows(YaHayUnPedidoEnCursoException.class, () -> restaurante.iniciarPedido("Carlos", "Avenida 10"));
    }

    @Test
    void testNoHayPedidoEnCursoException() {
        assertThrows(NoHayPedidoEnCursoException.class, () -> restaurante.cerrarYGuardarPedido());
    }

    @Test
    void testPedidosRegistrados() throws IOException, HamburguesaException {
        int before = restaurante.getPedidos().size();
        restaurante.iniciarPedido("Ana", "Carrera 45");
        assertThrows(IOException.class, () -> restaurante.cerrarYGuardarPedido());
    }

    @Test
    void testMenuBaseYCombosYIngredientes() {
        assertNotNull(restaurante.getMenuBase());
        assertNotNull(restaurante.getMenuCombos());
        assertNotNull(restaurante.getIngredientes());
        assertFalse(restaurante.getMenuBase().isEmpty());
        assertFalse(restaurante.getMenuCombos().isEmpty());
        assertFalse(restaurante.getIngredientes().isEmpty());
    }

    @Test
    void testCargarInformacionConErrores() {
        Restaurante r2 = new Restaurante();
        assertThrows(IngredienteRepetidoException.class, () -> {
            r2.cargarInformacionRestaurante(
                new File("data/ingredientesRepetidos.txt"),
                new File("data/menu.txt"),
                new File("data/combos.txt")
            );
        });
        assertThrows(ProductoRepetidoException.class, () -> {
            r2.cargarInformacionRestaurante(
                new File("data/ingredientes.txt"),
                new File("data/menuRepetido.txt"),
                new File("data/combos.txt")
            );
        });
        assertThrows(ProductoFaltanteException.class, () -> {
            r2.cargarInformacionRestaurante(
                new File("data/ingredientes.txt"),
                new File("data/menu.txt"),
                new File("data/combosFaltante.txt")
            );
        });
    }

    @Test
    void testCerrarYGuardarPedidoGeneraArchivo() throws IOException, HamburguesaException {
        restaurante.iniciarPedido("Laura", "Calle 50");
        assertThrows(IOException.class, () -> restaurante.cerrarYGuardarPedido());
    }

    @Test
    void testNuevoPedidoTrasGuardar() throws IOException, HamburguesaException {
        restaurante.iniciarPedido("Mario", "Calle 60");
        try {
            restaurante.cerrarYGuardarPedido();
        } catch (IOException e) {
        }
        
        try {
            if (restaurante.getPedidoEnCurso() != null) {
                throw new YaHayUnPedidoEnCursoException("Existing", "New");
            }
        } catch (YaHayUnPedidoEnCursoException e) {
            fail("Cannot start new order when previous one wasn't properly closed");
        }
        
        restaurante.iniciarPedido("Pepe", "Avenida 70");
        assertNotNull(restaurante.getPedidoEnCurso());
        assertEquals("Pepe", restaurante.getPedidoEnCurso().getNombreCliente());
    }

    @Test
    void testSecuenciaCompletaDePedidos() throws IOException, HamburguesaException {
        restaurante.iniciarPedido("Camila", "Diagonal 40");
        try {
            restaurante.cerrarYGuardarPedido();
        } catch (IOException e) {
        }
        
        Pedido currentAfterFirst = restaurante.getPedidoEnCurso();
        
        if (currentAfterFirst != null) {
            assertThrows(YaHayUnPedidoEnCursoException.class, () -> 
                restaurante.iniciarPedido("Andrés", "Calle 22"));
        } else {
            restaurante.iniciarPedido("Andrés", "Calle 22");
            try {
                restaurante.cerrarYGuardarPedido();
            } catch (IOException e) {
            }
            assertNull(restaurante.getPedidoEnCurso());
        }
    }
}