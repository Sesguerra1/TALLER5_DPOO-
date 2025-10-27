package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest
{
    @Test
    public void testConstructorAndGetters()
    {
        ProductoMenu p = new ProductoMenu("Papas medianas", 5000);
        assertEquals("Papas medianas", p.getNombre());
        assertEquals(5000, p.getPrecio());
    }

    @Test
    public void testGenerarTextoFactura()
    {
        ProductoMenu p = new ProductoMenu("Bebida", 3000);
        String texto = p.generarTextoFactura();
        assertNotNull(texto);
        assertTrue(texto.contains("Bebida"));
        assertTrue(texto.contains("3000"));
    }
}
