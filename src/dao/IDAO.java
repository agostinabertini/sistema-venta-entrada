package dao;

import java.util.ArrayList;

public interface IDAO<T> {

    //Métodos comunes en todos los DAOS

    public void insertar(T elemento) throws DAOException;

    public void modificar(T elemento) throws DAOException;

    public void eliminar(int id) throws DAOException;

    public T consultar(int id) throws DAOException;

    public ArrayList<T> consultarTodos() throws DAOException;
}
