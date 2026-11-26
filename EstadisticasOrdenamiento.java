package caso3;

public final class EstadisticasOrdenamiento {
    private final long comparaciones;
    private final long intercambios;

    public EstadisticasOrdenamiento(long comparaciones, long intercambios) {
        this.comparaciones = comparaciones;
        this.intercambios = intercambios;
    }

    public long getComparaciones() {
        return comparaciones;
    }

    public long getIntercambios() {
        return intercambios;
    }
}
