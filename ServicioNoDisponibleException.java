package mx.refacciones.excepcion;

public class ServicioNoDisponibleException extends Exception {
    public ServicioNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}
