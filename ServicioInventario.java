package mx.refacciones.servicio;

import mx.refacciones.excepcion.ServicioNoDisponibleException;
import mx.refacciones.modelo.Refaccion;

/** Contrato común del servicio de negocio. */
public interface ServicioInventario {
    Refaccion consultarRefaccion(String codigo) throws ServicioNoDisponibleException;
}
