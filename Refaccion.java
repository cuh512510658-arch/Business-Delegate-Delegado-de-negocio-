package mx.refacciones.modelo;

public class Refaccion {
    private final String codigo;
    private final String nombre;
    private final double precio;
    private final int existencias;

    public Refaccion(String codigo, String nombre, double precio, int existencias) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.existencias = existencias;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getExistencias() { return existencias; }
}
