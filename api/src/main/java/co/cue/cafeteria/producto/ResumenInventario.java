package co.cue.cafeteria.producto;

import java.util.List;

/** Respuesta de GET /api/productos/resumen: el estado del inventario de un vistazo. */
public record ResumenInventario(int productos, int unidades, long valorInventario, int agotados) {

    public static ResumenInventario de(List<Producto> lista) {
        int unidades = 0;
        long valor = 0;
        int agotados = 0;
        for (Producto p : lista) {
            unidades += p.getStock();
            valor += (long) p.getPrecio() * p.getStock();   // convertir ANTES de multiplicar para no desbordar
            if (!p.isDisponible()) {
                agotados++;
            }
        }
        return new ResumenInventario(lista.size(), unidades, valor, agotados);
    }
}
