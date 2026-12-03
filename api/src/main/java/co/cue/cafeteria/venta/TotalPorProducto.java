package co.cue.cafeteria.venta;

/** Una fila de GET /api/ventas/totales: unidades y dinero vendidos de un producto. */
public record TotalPorProducto(String producto, long unidades, long total) {
}
