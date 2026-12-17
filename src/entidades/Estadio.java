package entidades;

import java.util.ArrayList;
import java.util.List;

public class Estadio {

    //ATRIBUTOS
    private int idEstadio;
    private String nombre;
    private String foto;
    private List<Ubicacion> ubicaciones;

    //CONSTRUCTORES
    public Estadio() {
        this.ubicaciones = new ArrayList<>();
    }

    //Constructor con id auto-numérico
    public Estadio(String nombre, String foto, List<Ubicacion> ubicaciones) {
        this.nombre = nombre;
        this.foto = foto;
        this.ubicaciones = ubicaciones != null ? ubicaciones : new ArrayList<>();
    }

    //GETTERS Y SETTERS
    public int getIdEstadio() {
        return idEstadio;
    }

    public void setIdEstadio(int idEstadio) {
        this.idEstadio = idEstadio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidad() {
        int total = 0;
        if (ubicaciones != null) {
            for (Ubicacion u : ubicaciones) {
                total += u.getCapacidad();
            }
        }
        return total;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public List<Ubicacion> getUbicaciones() {
        return ubicaciones;
    }

    public void setUbicaciones(List<Ubicacion> ubicaciones) {
        this.ubicaciones = ubicaciones;
    }

    //TO STRING
    @Override
    public String toString() {
        return nombre;
    }
}
