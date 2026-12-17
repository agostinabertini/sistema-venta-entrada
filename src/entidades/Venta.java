package entidades;

import java.time.LocalDateTime;

public class Venta {

    //ATRIBUTOS
    private int idVenta;
    private Usuario idUsuario; // quién gestionó la venta
    private String clienteNombre;
    private int cantidadEntradas;
    private Espectaculo idEspectaculo;
    private Estadio idEstadio;
    private Ubicacion idubicacion;
    private LocalDateTime fecha; // fecha de la venta
    private double precioTotal;

    //CONSTRUCTORES
    public Venta() {
    }
    //Constructor con id auto-numérico
    public Venta(Usuario usuario, String clienteNombre, int cantidadEntradas, Espectaculo espectaculo, Estadio estadio, Ubicacion ubicacion, LocalDateTime fecha, double precioTotal) {
        this.idUsuario = usuario;
        this.clienteNombre = clienteNombre;
        this.cantidadEntradas = cantidadEntradas;
        this.idEspectaculo = espectaculo;
        this.idEstadio = estadio;
        this.idubicacion = ubicacion;
        this.fecha = fecha;
        this.precioTotal = precioTotal;
    }

    //GETTERS Y SETTERS
    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public Usuario getUsuario() {
        return idUsuario;
    }

    public void setUsuario(Usuario usuario) {
        this.idUsuario = usuario;
    }

    public String getClienteNombre() {
        return clienteNombre;
    }

    public void setClienteNombre(String clienteNombre) {
        this.clienteNombre = clienteNombre;
    }

    public int getCantidadEntradas() {
        return cantidadEntradas;
    }

    public void setCantidadEntradas(int cantidadEntradas) {
        this.cantidadEntradas = cantidadEntradas;
    }

    public Espectaculo getEspectaculo() {
        return idEspectaculo;
    }

    public void setEspectaculo(Espectaculo espectaculo) {
        this.idEspectaculo = espectaculo;
    }

    public Estadio getEstadio() {
        return idEstadio;
    }

    public void setEstadio(Estadio estadio) {
        this.idEstadio = estadio;
    }

    public Ubicacion getUbicacion() {
        return idubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.idubicacion = ubicacion;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }
}
