package mx.refacciones.delegado;

import mx.refacciones.excepcion.ServicioNoDisponibleException;
import mx.refacciones.modelo.Refaccion;
import mx.refacciones.servicio.ServicioInventario;
import mx.refacciones.servicio.ServicioInventarioRemoto;

/**
 * Business Delegate: centraliza el acceso al servicio y oculta detalles técnicos.
 */
public class DelegadoInventario {
    private final ServicioInventario servicio;

    public DelegadoInventario() {
        // En este ejemplo, la fábrica local entrega una implementación simulada.
        this.servicio = obtenerServicio();
    }

    private ServicioInventario obtenerServicio() {
        return new ServicioInventarioRemoto();
    }

    public Refaccion consultarRefaccion(String codigo) {
        try {
            return servicio.consultarRefaccion(codigo);
        } catch (ServicioNoDisponibleException errorTecnico) {
            // Traduce el fallo técnico a un mensaje entendible para el cliente.
            throw new IllegalStateException(
                "El servicio de inventario no está disponible. Intenta más tarde.",
                errorTecnico
            );
        }
    }
}
