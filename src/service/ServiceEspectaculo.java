package service;

import dao.DAOEspectaculo;
import dao.DAOException;
import entidades.Espectaculo;

import java.util.ArrayList;


public class ServiceEspectaculo {

    private DAOEspectaculo daoEspectaculo;

    //CONSTRUCTOR
    public ServiceEspectaculo() {
        daoEspectaculo = new DAOEspectaculo();
    }

    //MÉTODOS
    //INSERTAR
    public void insertar(Espectaculo espectaculo) throws ServiceException {
        try{
            daoEspectaculo.insertar(espectaculo);
        }
        catch(DAOException e){
            throw new ServiceException(e.getMessage());
        }

    }

    //MODIFICAR
    public void modificar(Espectaculo espectaculo) throws ServiceException{
        try{
            daoEspectaculo.modificar(espectaculo);
        }
        catch (DAOException e){
            throw new ServiceException(e.getMessage());
        }
    }

    //ELIMINAR
    public void eliminar(int id) throws ServiceException{
        try{
            daoEspectaculo.eliminar(id);
        }
        catch (DAOException e){
            throw new ServiceException(e.getMessage());
        }
    }

    // CONSULTAR
    public Espectaculo consultar(int id) throws ServiceException {
        try {
            Espectaculo espectaculo = daoEspectaculo.consultar(id);
            return espectaculo;
        } catch (DAOException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    //CONSULTAR TODOS
    public ArrayList<Espectaculo> consultarTodos() throws ServiceException {
        try {
            return daoEspectaculo.consultarTodos();
        } catch (DAOException e) {
            throw new ServiceException(e.getMessage());
        }
    }

}