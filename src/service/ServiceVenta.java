package service;

import dao.DAOException;
import dao.DAOVenta;
import entidades.Venta;

import java.time.LocalDateTime;
import java.sql.Timestamp;

import java.util.ArrayList;

public class ServiceVenta {

    private DAOVenta daoVenta;

    //CONSTRUCTOR
    public ServiceVenta() {
        daoVenta = new DAOVenta();
    }

    //MÉTODOS
    //INSERTAR
    public void insertar(Venta venta) throws ServiceException {
        try{
            daoVenta.insertar(venta);
        }
        catch(DAOException e){
            throw new ServiceException(e.getMessage());
        }

    }

    //MODIFICAR
    public void modificar(Venta venta) throws ServiceException{
        try{
            daoVenta.modificar(venta);
        }
        catch (DAOException e){
            throw new ServiceException(e.getMessage());
        }
    }

    //ELIMINAR
    public void eliminar(int id) throws ServiceException{
        try{
            daoVenta.eliminar(id);
        }
        catch (DAOException e){
            throw new ServiceException(e.getMessage());
        }
    }

    //CONSULTAR
    public Venta consultar(int id) throws ServiceException {
        try {
            return daoVenta.consultar(id);
        } catch (DAOException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    //CONSULTAR TODOS
    public ArrayList<Venta> consultarTodos() throws ServiceException {
        try {
            return daoVenta.consultarTodos();
        } catch (DAOException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    //Método propio: CONSULTAR POR ID USUARIO --> Reporte ventas de cada vendedor
    public ArrayList<Venta> consultarPorIdUsuario(int idVenta) throws ServiceException {
        try {
            return daoVenta.consultarPorIdUsuario(idVenta);
        } catch (DAOException e) {
            throw new ServiceException("Error al consultar la venta con ID " + idVenta + ": " + e.getMessage());
        }
    }

    //Método propio: CONSULTAR VENTAS POR ESPECTÁCULO Y RANGO FECHAS --> Ver reporte administrador
    public ArrayList<Venta> consultarPorEspectaculoYFecha(int idEspectaculo, LocalDateTime desde, LocalDateTime hasta) throws ServiceException {
        try {
            return daoVenta.consultarPorEspectaculoYFecha(idEspectaculo, desde, hasta);
        } catch (DAOException e) {
            throw new ServiceException("Error al consultar ventas por espectáculo y fechas: " + e.getMessage());
        }
    }

    //VALIDACIONES --> Adicionales -----------------------------------------------------------------------------------
    //Método propio: OBTENER CANTIDAD VENDIDA POR UBICACIÓN
    public int obtenerCantidadVendidaPorUbicacion(int idUbicacion) throws ServiceException {
        try {
            return daoVenta.obtenerCantidadVendidaPorUbicacion(idUbicacion);
        } catch (DAOException e) {
            throw new ServiceException("Error al consultar cantidad vendida por ubicación: " + e.getMessage());
        }
    }

    //Método propio: OBTENER CANTIDAD VENDIDA POR ESTADIO
    public int obtenerEntradasVendidasPorEstadio(int idEstadio) throws DAOException {
        return daoVenta.obtenerEntradasVendidasPorEstadio(idEstadio);
    }
}
