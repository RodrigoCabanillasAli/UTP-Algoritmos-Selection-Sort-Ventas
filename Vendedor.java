package caso3;

import java.util.Locale;

public class Vendedor {
    private final String nombre;
    private final double ventas;

    public Vendedor(String nombre, double ventas) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del vendedor no puede estar vacío.");
        }
        if (Double.isNaN(ventas) || Double.isInfinite(ventas) || ventas < 0) {
            throw new IllegalArgumentException("Las ventas deben ser un monto válido y no negativo.");
        }

        this.nombre = nombre.trim();
        this.ventas = ventas;
    }

    public String getNombre() {
        return nombre;
    }

    public double getVentas() {
        return ventas;
    }

    @Override
    public String toString() {
        return nombre + " - S/ " + String.format(Locale.US, "%,.2f", ventas);
    }
}
