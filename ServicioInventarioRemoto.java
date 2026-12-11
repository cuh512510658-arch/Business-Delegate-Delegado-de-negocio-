package mx.refacciones.servicio;

import java.util.HashMap;
import java.util.Map;
import mx.refacciones.excepcion.ServicioNoDisponibleException;
import mx.refacciones.modelo.Refaccion;

/**
 * Implementación de prueba local que simula un servicio remoto.
 * No realiza llamadas de red ni requiere credenciales.
 */
public class ServicioInventarioRemoto implements ServicioInventario {
    private final Map<String, Refaccion> inventario = new HashMap<>();

    public ServicioInventarioRemoto() {
        inventario.put("BUJ-001", new Refaccion("BUJ-001", "Bujía NGK", 95.00, 12));
        inventario.put("FIL-002", new Refaccion("FIL-002", "Filtro de aceite", 120.00, 8));
    }

    @Override
    public Refaccion consultarRefaccion(String codigo) throws ServicioNoDisponibleException {
        if ("ERR-500".equalsIgnoreCase(codigo)) {
            throw new ServicioNoDisponibleException("Fallo simulado del servicio remoto.");
        }

        Refaccion refaccion = inventario.get(codigo);
        if (refaccion == null) {
            throw new IllegalArgumentException("No existe una refacción con el código " + codigo + ".");
        }
        return refaccion;
    }
}
