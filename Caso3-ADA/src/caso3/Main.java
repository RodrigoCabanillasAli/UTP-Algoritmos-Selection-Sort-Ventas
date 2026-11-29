package caso3;

import java.util.Locale;

public class Main {
    private static final int CANTIDAD_VENDEDORES = 80;
    private static final long SEMILLA = 42L;

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        GestorRanking gestor = new GestorRanking();
        Vendedor[] vendedores = gestor.generarVendedores(CANTIDAD_VENDEDORES, SEMILLA);

        System.out.println("SISTEMA DE RANKING DIARIO DE VENTAS");
        System.out.println("Selection Sort - Distribuidora Comercial Andina S.A.C.");
        System.out.println("------------------------------------------------------");

        long inicio = System.nanoTime();
        EstadisticasOrdenamiento resultado = gestor.ordenarPorSeleccion(vendedores);
        long tiempo = System.nanoTime() - inicio;

        System.out.println("\nCASO OPERATIVO: " + CANTIDAD_VENDEDORES + " VENDEDORES");
        System.out.println("Comparaciones: " + resultado.getComparaciones());
        System.out.println("Intercambios: " + resultado.getIntercambios());
        System.out.printf("Tiempo de ejecución: %.4f ms%n", tiempo / 1_000_000.0);

        System.out.println("\nRANKING COMPLETO (MENOR A MAYOR)");
        for (int i = 0; i < vendedores.length; i++) {
            System.out.printf("%2d. %s - S/ %,.2f%n", i + 1,
                    vendedores[i].getNombre(), vendedores[i].getVentas());
        }

        System.out.println("\nTOP 5 DE MAYORES VENTAS");
        for (int i = 0; i < Math.min(5, vendedores.length); i++) {
            Vendedor vendedor = vendedores[vendedores.length - 1 - i];
            System.out.printf("%d. %s - S/ %,.2f%n", i + 1,
                    vendedor.getNombre(), vendedor.getVentas());
        }
    }
}
