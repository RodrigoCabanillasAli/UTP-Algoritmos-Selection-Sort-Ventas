package caso3;

import java.util.Locale;

public class BenchmarkMain {
    private static final long SEMILLA = 42L;
    private static final int[] TAMANOS = {100, 1000, 10000, 100000};

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        GestorRanking gestor = new GestorRanking();

        System.out.println("BENCHMARK: SELECTION SORT VS. BUBBLE SORT");
        System.out.println("Se utiliza una copia del mismo conjunto de datos para cada algoritmo.");
        System.out.println("Los tiempos se miden con System.nanoTime().\n");
        System.out.printf("%-12s %-20s %-20s %-20s %-20s%n",
                "N", "Selection (ms)", "Bubble (ms)", "Swaps Selection", "Swaps Bubble");

        for (int n : TAMANOS) {
            System.out.println("Procesando N = " + n + "...");
            System.out.flush();

            Vendedor[] datosBase = gestor.generarVendedores(n, SEMILLA + n);
            Vendedor[] datosSeleccion = datosBase.clone();
            Vendedor[] datosBurbuja = datosBase.clone();

            long inicioSeleccion = System.nanoTime();
            EstadisticasOrdenamiento seleccion = gestor.ordenarPorSeleccion(datosSeleccion);
            long tiempoSeleccion = System.nanoTime() - inicioSeleccion;

            long inicioBurbuja = System.nanoTime();
            EstadisticasOrdenamiento burbuja = gestor.ordenarPorBurbuja(datosBurbuja);
            long tiempoBurbuja = System.nanoTime() - inicioBurbuja;

            if (!estanOrdenados(datosSeleccion) || !estanOrdenados(datosBurbuja)) {
                throw new IllegalStateException("El ordenamiento falló para N = " + n);
            }

            System.out.printf(Locale.US, "%-12d %-20.4f %-20.4f %-20d %-20d%n",
                    n,
                    tiempoSeleccion / 1_000_000.0,
                    tiempoBurbuja / 1_000_000.0,
                    seleccion.getIntercambios(),
                    burbuja.getIntercambios());
        }

        System.out.println("\nBenchmark finalizado. Los tiempos pueden variar según el equipo.");
    }

    private static boolean estanOrdenados(Vendedor[] vendedores) {
        for (int i = 1; i < vendedores.length; i++) {
            if (vendedores[i - 1].getVentas() > vendedores[i].getVentas()) {
                return false;
            }
        }
        return true;
    }
}
