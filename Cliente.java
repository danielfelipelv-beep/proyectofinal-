
package Modelo;
public class Cliente {
    private String nombre;
    private String apellido;
    private String cedula;
    private String evento;
    private int cantidad;
    private String pago;
    public Cliente(String nombre, String apellido, String cedula,
            String evento, int cantidad, String pago) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.evento = evento;
        this.cantidad = cantidad;
        this.pago = pago;
    }
    public String getNombre() {
        return nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public String getCedula() {
        return cedula;
    }
    public String getEvento() {
        return evento;
    }
    public int getCantidad() {
        return cantidad;
    }
    public String getPago() {
        return pago;
    }
}
