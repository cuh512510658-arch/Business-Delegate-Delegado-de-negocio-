package mx.refacciones.cliente;

import mx.refacciones.delegado.DelegadoInventario;
import mx.refacciones.modelo.Refaccion;

/**
 * Cliente: solo conoce al Business Delegate, no a la implementación del servicio.
 */
public class TiendaRefacciones {
    private final DelegadoInventario delegado;

    public TiendaRefacciones(DelegadoInventario delegado) {
        this.delegado = delegado;
    }

    public void mostrarDisponibilidad(String codigo) {
        try {
            Refaccion refaccion = delegado.consultarRefaccion(codigo);
            System.out.println("Refacción: " + refaccion.getNombre());
            System.out.println("Código: " + refaccion.getCodigo());
            System.out.println("Precio: $" + refaccion.getPrecio());
            System.out.println("Existencias: " + refaccion.getExistencias());
        } catch (RuntimeException error) {
            System.out.println("No fue posible completar la consulta: " + error.getMessage());
        }
    }
}
