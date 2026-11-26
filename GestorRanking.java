package caso3;

import java.util.Random;

public class GestorRanking {

    public EstadisticasOrdenamiento ordenarPorSeleccion(Vendedor[] vendedores) {
        validarVendedores(vendedores);

        long comparaciones = 0;
        long intercambios = 0;

        for (int i = 0; i < vendedores.length - 1; i++) {
            int posMinimo = i;

            for (int j = i + 1; j < vendedores.length; j++) {
                comparaciones++;
                if (vendedores[j].getVentas() < vendedores[posMinimo].getVentas()) {
                    posMinimo = j;
                }
            }

            if (posMinimo != i) {
                Vendedor temporal = vendedores[i];
                vendedores[i] = vendedores[posMinimo];
                vendedores[posMinimo] = temporal;
                intercambios++;
            }
        }

        return new EstadisticasOrdenamiento(comparaciones, intercambios);
    }

    public EstadisticasOrdenamiento ordenarPorSeleccion(Vendedor[] vendedores, boolean mostrarTraza) {
        validarVendedores(vendedores);

        long comparaciones = 0;
        long intercambios = 0;

        for (int i = 0; i < vendedores.length - 1; i++) {
            int posMinimo = i;

            for (int j = i + 1; j < vendedores.length; j++) {
                comparaciones++;
                if (vendedores[j].getVentas() < vendedores[posMinimo].getVentas()) {
                    posMinimo = j;
                }
            }

            if (mostrarTraza) {
                System.out.printf("Iteración %d: mínimo = %s (S/ %.2f)%n",
                        i + 1, vendedores[posMinimo].getNombre(), vendedores[posMinimo].getVentas());
            }

            if (posMinimo != i) {
                Vendedor temporal = vendedores[i];
                vendedores[i] = vendedores[posMinimo];
                vendedores[posMinimo] = temporal;
                intercambios++;

                if (mostrarTraza) {
                    System.out.println("  Intercambio realizado.");
                }
            } else if (mostrarTraza) {
                System.out.println("  No se necesita intercambio.");
            }
        }

        return new EstadisticasOrdenamiento(comparaciones, intercambios);
    }

    public EstadisticasOrdenamiento ordenarPorBurbuja(Vendedor[] vendedores) {
        validarVendedores(vendedores);

        long comparaciones = 0;
        long intercambios = 0;

        for (int i = 0; i < vendedores.length - 1; i++) {
            boolean huboIntercambio = false;

            for (int j = 0; j < vendedores.length - 1 - i; j++) {
                comparaciones++;
                if (vendedores[j].getVentas() > vendedores[j + 1].getVentas()) {
                    Vendedor temporal = vendedores[j];
                    vendedores[j] = vendedores[j + 1];
                    vendedores[j + 1] = temporal;
                    intercambios++;
                    huboIntercambio = true;
                }
            }

            if (!huboIntercambio) {
                break;
            }
        }

        return new EstadisticasOrdenamiento(comparaciones, intercambios);
    }

    public Vendedor[] generarVendedores(int cantidad, long semilla) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }

        Vendedor[] vendedores = new Vendedor[cantidad];
        Random random = new Random(semilla);

        for (int i = 0; i < cantidad; i++) {
            double ventas = 1000.0 + random.nextDouble() * 9000.0;
            vendedores[i] = new Vendedor(String.format("Vendedor %03d", i + 1), ventas);
        }

        return vendedores;
    }

    private void validarVendedores(Vendedor[] vendedores) {
        if (vendedores == null) {
            throw new IllegalArgumentException("El arreglo de vendedores no puede ser null.");
        }

        for (int i = 0; i < vendedores.length; i++) {
            if (vendedores[i] == null) {
                throw new IllegalArgumentException("El vendedor en la posición " + i + " es null.");
            }
        }
    }
}

