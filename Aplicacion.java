package mx.refacciones;

import mx.refacciones.cliente.TiendaRefacciones;
import mx.refacciones.delegado.DelegadoInventario;

public class Aplicacion {
    public static void main(String[] args) {
        DelegadoInventario delegado = new DelegadoInventario();
        TiendaRefacciones tienda = new TiendaRefacciones(delegado);

        System.out.println("=== CONSULTA DE INVENTARIO DE MOTOCICLETAS ===");
        tienda.mostrarDisponibilidad("BUJ-001");

        System.out.println();
        System.out.println("=== PRUEBA DE SERVICIO NO DISPONIBLE ===");
        tienda.mostrarDisponibilidad("ERR-500");

        System.out.println();
        System.out.println("La aplicación terminó correctamente.");
    }
}
