package entidades;

import java.time.LocalTime;

public class Promocion {

    //ATRIBUTOS
    private int idPromocion;
    private String descripcion;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private double porcentajeDescuento;

    // CONSTRUCTORES
    public Promocion() {}

    public Promocion(int idPromocion, String descripcion, LocalTime horaInicio, LocalTime horaFin, double porcentajeDescuento) {
        this.idPromocion = idPromocion;
        this.descripcion = descripcion;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.porcentajeDescuento = porcentajeDescuento;
    }

    // GETTERS Y SETTERS
    public int getIdPromocion() {
        return idPromocion;
    }

    public void setIdPromocion(int idPromocion) {
        this.idPromocion = idPromocion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public void setPorcentajeDescuento(double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }
}
