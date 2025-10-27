package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.Combo;
import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;

public class PedidoTest
{
    private Pedido pedido;

    @BeforeEach
    public void setUp()
    {
        pedido = new Pedido("ClienteTest", "Calle 1");
    }

    @AfterEach
    public void tearDown()
    {
        pedido = null;
    }

    @Test
    public void testIdAndStaticCounter()
    {
        Pedido p1 = new Pedido("A", "B");
        Pedido p2 = new Pedido("C", "D");
        assertTrue(p2.getIdPedido() >= p1.getIdPedido());
    }

    @Test
    public void testAgregarProductosAndPriceCalculations()
    {
        ProductoMenu p1 = new ProductoMenu("Hamburguesa", 12000);
        ProductoMenu p2 = new ProductoMenu("Papas", 5000);
        ArrayList<ProductoMenu> lista = new ArrayList<>();
        lista.add(p1);
        lista.add(p2);
        Combo combo = new Combo("Combo", 0.1, lista);
        pedido.agregarProducto(p1);
        pedido.agregarProducto(combo);
        int esperadoCombo = (int) Math.round((12000 + 5000) * (1 - 0.1));
        int esperadoNeto = 12000 + esperadoCombo;
        assertEquals(esperadoNeto, pedido.getPrecioNetoPedido());
        int esperadoIVA = (int) Math.round(esperadoNeto * 0.19);
        assertEquals(esperadoIVA, pedido.getPrecioIVAPedido());
        assertEquals(esperadoNeto + esperadoIVA, pedido.getPrecioTotalPedido());
    }

    @Test
    public void testGenerarTextoFacturaAndGuardar()
    throws Exception
    {
        ProductoMenu p = new ProductoMenu("Papas", 5000);
        pedido.agregarProducto(p);
        String texto = pedido.generarTextoFactura();
        assertTrue(texto.contains("Papas"));
        assertTrue(texto.contains("Precio Neto"));
        File temp = Files.createTempFile("factura_test", ".txt").toFile();
        if(temp.exists()) temp.delete();
        pedido.guardarFactura(temp);
        assertTrue(temp.exists());
        String contenido = new String(Files.readAllBytes(temp.toPath()), "UTF-8");
        assertTrue(contenido.contains("Papas"));
        temp.delete();
    }
}
