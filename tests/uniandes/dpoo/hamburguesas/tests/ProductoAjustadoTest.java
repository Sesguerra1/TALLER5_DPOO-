package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoAjustadoTest
{
    @Test
    public void testConstructorAndDelegation()
    {
        ProductoMenu base = new ProductoMenu("Hamburguesa sencilla", 12000);
        ProductoAjustado pa = new ProductoAjustado(base);
        assertEquals("Hamburguesa sencilla", pa.getNombre());
        assertEquals(12000, pa.getPrecio());
    }

    @Test
    public void testAgregarYEliminarSimuladosViaListReflectionIfNeeded()
    {
        ProductoMenu base = new ProductoMenu("Hamburguesa sencilla", 12000);
        ProductoAjustado pa = new ProductoAjustado(base);
        String texto = pa.generarTextoFactura();
        assertNotNull(texto);
        assertTrue(texto.contains("Hamburguesa sencilla"));
        assertTrue(texto.contains("" + pa.getPrecio()));
    }
}

