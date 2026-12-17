package service;

import dao.DAOException;
import dao.DAOPromocion;
import entidades.Promocion;

import java.time.LocalTime;
import java.util.ArrayList;

public class ServicePromocion {

    private DAOPromocion daoPromocion;

    //CONSTRUCTOR
    public ServicePromocion() {
        daoPromocion = new DAOPromocion();
    }

    //MÉTODOS
    //INSERTAR
    public void insertar(Promocion promocion) throws ServiceException {
        try{
            daoPromocion.insertar(promocion);
        }
        catch(DAOException e){
            throw new ServiceException(e.getMessage());
        }

    }

    //MODIFICAR
    public void modificar(Promocion promocion) throws ServiceException{
        try{
            daoPromocion.modificar(promocion);
        }
        catch (DAOException e){
            throw new ServiceException(e.getMessage());
        }
    }

    //ELIMINAR
    public void eliminar(int id) throws ServiceException{
        try{
            daoPromocion.eliminar(id);
        }
        catch (DAOException e){
            throw new ServiceException(e.getMessage());
        }
    }

    // CONSULTAR
    public Promocion consultar(int id) throws ServiceException {
        try {
            Promocion promocion = daoPromocion.consultar(id);
            return promocion;
        } catch (DAOException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    //CONSULTAR TODOS
    public ArrayList<Promocion> consultarTodos() throws ServiceException {
        try {
            return daoPromocion.consultarTodos();
        } catch (DAOException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    //BUSCAR PROMOCIONES ACTIVAS -> uso el consultar todos y le agrego lógica
    public Promocion buscarPromocionActiva(LocalTime horaActual) throws ServiceException {
        ArrayList<Promocion> promociones = consultarTodos();
        for (Promocion promo : promociones) {
            if (!horaActual.isBefore(promo.getHoraInicio()) && !horaActual.isAfter(promo.getHoraFin())) {
                return promo;
            }
        }
        return null;
    }
}
