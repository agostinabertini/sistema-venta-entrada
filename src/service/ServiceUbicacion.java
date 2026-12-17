package service;

import dao.DAOException;
import dao.DAOUbicacion;
import entidades.Ubicacion;

import java.util.ArrayList;

public class ServiceUbicacion {

    private DAOUbicacion daoUbicacion;

    //CONSTRUCTOR
    public ServiceUbicacion() {
        daoUbicacion = new DAOUbicacion();
    }

    //MÉTODOS
    //INSERTAR
    public void insertar(Ubicacion ubicacion) throws ServiceException {
        try{
            daoUbicacion.insertar(ubicacion);
        }
        catch(DAOException e){
            throw new ServiceException(e.getMessage());
        }
    }

    //MODIFICAR
    public void modificar(Ubicacion ubicacion) throws ServiceException{
        try{
            daoUbicacion.modificar(ubicacion);
        }
        catch (DAOException e){
            throw new ServiceException(e.getMessage());
        }
    }

    //ELIMINAR
    public void eliminar(int id) throws ServiceException{
        try{
            daoUbicacion.eliminar(id);
        }
        catch (DAOException e){
            throw new ServiceException(e.getMessage());
        }
    }

    //CONSULTAR
    public Ubicacion consultar(int id) throws ServiceException {
        try {
            return daoUbicacion.consultar(id);
        } catch (DAOException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    //CONSULTAR TODOS
    public ArrayList<Ubicacion> consultarTodos() throws ServiceException {
        try {
            return daoUbicacion.consultarTodos();
        } catch (DAOException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    //Método propio: CONSULTAR POR ESTADIO
    public ArrayList<Ubicacion> consultarPorEstadio(int idEstadio) throws Exception {
        return daoUbicacion.consultarPorEstadio(idEstadio);
    }

}
