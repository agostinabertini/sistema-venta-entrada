package entidades;

import java.time.LocalDateTime;

public class Espectaculo {

    //ATRIBUTOS
    private int idEspectaculo;
    private String nombre;
    private LocalDateTime fechaHora;
    private Estadio estadio;

    //CONSTRUCTORES
    public Espectaculo() {
    }
    //Constructor con id auto-numérico
    public Espectaculo(String nombre, LocalDateTime fechaHora, Estadio estadio) {
        this.nombre = nombre;
        this.fechaHora = fechaHora;
        this.estadio = estadio;
    }

    public Espectaculo(int idEspectaculo, String nombre) {
        this.idEspectaculo = idEspectaculo;
        this.nombre = nombre;
    }

    //GETTERS Y SETTERS
    public int getIdEspectaculo() {
        return idEspectaculo;
    }

    public void setIdEspectaculo(int idEspectaculo) {
        this.idEspectaculo = idEspectaculo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public Estadio getEstadio() {
        return estadio;
    }

    public void setEstadio(Estadio estadio) {
        this.estadio = estadio;
    }

    //TO STRING
    @Override
    public String toString() {
        return nombre;
    }
}
