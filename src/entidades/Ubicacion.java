package entidades;

public class Ubicacion {

    //ATRIBUTOS
    private int idUbicacion;
    private String nombre;
    private double precio;
    private int capacidad;
    private String foto;
    private int idEstadio;

    //CONSTRUCTORES
    public Ubicacion() {
    }
    //Constructor con id auto-numérico
    public Ubicacion(String nombre, double precio, int capacidad, String foto) {
        this.nombre = nombre;
        this.precio = precio;
        this.capacidad = capacidad;
        this.foto = foto;
    }

    //GETTERS Y SETTERS
    public int getIdUbicacion() {
        return idUbicacion;
    }

    public void setIdUbicacion(int idUbicacion) {
        this.idUbicacion = idUbicacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public int getIdEstadio() {
        return idEstadio;
    }

    public void setIdEstadio(int idEstadio) {
        this.idEstadio = idEstadio;
    }

    //TO STRING
    @Override
    public String toString() {
        return nombre;
    }
}
