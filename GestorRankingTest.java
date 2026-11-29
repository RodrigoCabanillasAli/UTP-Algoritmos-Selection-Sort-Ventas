package caso3;

import org.junit.Test;
import static org.junit.Assert.*;

public class GestorRankingTest {
    private final GestorRanking gestor = new GestorRanking();

    @Test
    public void ordenaCasoNormal() {
        Vendedor[] vendedores = crearVendedores(4500, 1200, 8900, 3100);

        EstadisticasOrdenamiento resultado = gestor.ordenarPorSeleccion(vendedores);

        assertVentas(vendedores, 1200, 3100, 4500, 8900);
        assertEquals(6L, resultado.getComparaciones());
        assertTrue(resultado.getIntercambios() <= vendedores.length - 1);
    }

    @Test
    public void aceptaArregloVacio() {
        Vendedor[] vendedores = new Vendedor[0];

        EstadisticasOrdenamiento resultado = gestor.ordenarPorSeleccion(vendedores);

        assertEquals(0L, resultado.getComparaciones());
        assertEquals(0L, resultado.getIntercambios());
        assertEquals(0, vendedores.length);
    }

    @Test
    public void aceptaUnSoloVendedor() {
        Vendedor[] vendedores = crearVendedores(5000);

        EstadisticasOrdenamiento resultado = gestor.ordenarPorSeleccion(vendedores);

        assertEquals(5000.0, vendedores[0].getVentas(), 0.0);
        assertEquals(0L, resultado.getComparaciones());
        assertEquals(0L, resultado.getIntercambios());
    }

    @Test
    public void conservaLosDatosCuandoHayEmpates() {
        Vendedor[] vendedores = crearVendedores(3000, 1500, 3000);

        gestor.ordenarPorSeleccion(vendedores);

        assertVentas(vendedores, 1500, 3000, 3000);
        assertEquals(3, vendedores.length);
        assertEquals("V1", vendedores[1].getNombre());
        assertEquals("V3", vendedores[2].getNombre());
    }


    private Vendedor[] crearVendedores(double... ventas) {
        Vendedor[] vendedores = new Vendedor[ventas.length];
        for (int i = 0; i < ventas.length; i++) {
            vendedores[i] = new Vendedor("V" + (i + 1), ventas[i]);
        }
        return vendedores;
    }

    private void assertVentas(Vendedor[] vendedores, double... esperadas) {
        assertEquals("Cantidad de vendedores", esperadas.length, vendedores.length);
        for (int i = 0; i < esperadas.length; i++) {
            assertEquals("Ventas en la posición " + i,
                    esperadas[i], vendedores[i].getVentas(), 0.0);
        }
    }
}
