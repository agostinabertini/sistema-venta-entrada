package service;

import dao.DAOEstadio;
import dao.DAOException;
import entidades.Estadio;
import java.util.ArrayList;


public class ServiceEstadio {

    private DAOEstadio daoEstadio;

    //CONSTRUCTOR
    public ServiceEstadio() {
        daoEstadio = new DAOEstadio();
    }

    //MÉTODOS
    //INSERTAR
    public void insertar(Estadio estadio) throws ServiceException {
        try{
            daoEstadio.insertar(estadio);
        }
        catch(DAOException e){
            throw new ServiceException(e.getMessage());
        }
    }

    //MODIFICAR
    public void modificar(Estadio estadio) throws ServiceException{
        try{
            daoEstadio.modificar(estadio);
        }
        catch (DAOException e){
            throw new ServiceException(e.getMessage());
        }
    }

    //ELIMINAR
    public void eliminar(int id) throws ServiceException{
        try{
            daoEstadio.eliminar(id);
        }
        catch (DAOException e){
            throw new ServiceException(e.getMessage());
        }
    }

    //CONSULTAR
    public Estadio consultar(int id) throws ServiceException {
        try {
            return daoEstadio.consultar(id);
        } catch (DAOException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    //CONSULTAR TODOS
    public ArrayList<Estadio> consultarTodos() throws ServiceException {
        try {
            return daoEstadio.consultarTodos();
        } catch (DAOException e) {
            throw new ServiceException(e.getMessage());
        }
    }

}
