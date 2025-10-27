package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ComboTest
{
    @Test
    public void testConstructorAndGetters()
    {
        ArrayList<ProductoMenu> items = new ArrayList<>();
        items.add(new ProductoMenu("Hamburguesa", 12000));
        items.add(new ProductoMenu("Papas", 5000));
        Combo combo = new Combo("ComboPrueba", 0.07, items);
        assertEquals("ComboPrueba", combo.getNombre());
        int suma = 12000 + 5000;
        int esperado = (int) Math.round(suma * (1.0 - 0.07));
        assertEquals(esperado, combo.getPrecio());
    }

    @Test
    public void testGenerarTextoFactura()
    {
        ArrayList<ProductoMenu> items = new ArrayList<>();
        items.add(new ProductoMenu("Hamburguesa", 12000));
        Combo c = new Combo("SuperCombo", 0.05, items);
        String texto = c.generarTextoFactura();
        assertNotNull(texto);
        assertTrue(texto.contains("SuperCombo"));
        assertTrue(texto.contains("Descuento"));
        assertTrue(texto.contains("" + c.getPrecio()));
    }
}
