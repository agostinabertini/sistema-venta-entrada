package service;

import dao.DAOException;
import dao.DAOUsuario;
import entidades.Usuario;

import java.util.ArrayList;

public class ServiceUsuario {

    private DAOUsuario daoUsuario;

    //CONSTRUCTOR
    public ServiceUsuario() {
        daoUsuario = new DAOUsuario();
    }

    //MÉTODOS
    //INSERTAR
    public void insertar(Usuario usuario) throws ServiceException {
        try{
            daoUsuario.insertar(usuario);
        }
        catch(DAOException e){
            throw new ServiceException(e.getMessage());
        }
    }

    //MODIFICAR
    public void modificar(Usuario usuario) throws ServiceException{
        try{
            daoUsuario.modificar(usuario);
        }
        catch (DAOException e){
            throw new ServiceException(e.getMessage());
        }
    }

    //ELIMINAR
    public void eliminar(int id) throws ServiceException{
        try{
            daoUsuario.eliminar(id);
        }
        catch (DAOException e){
            throw new ServiceException(e.getMessage());
        }
    }

    //CONSULTAR
    public Usuario consultar(int id) throws ServiceException {
        try {
            return daoUsuario.consultar(id);
        } catch (DAOException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    //CONSULTAR TODOS
    public ArrayList<Usuario> consultarTodos() throws ServiceException {
        try {
            return daoUsuario.consultarTodos();
        } catch (DAOException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    ////Método propio: BUSCAR POR NOMBRE DE USUARIO Y CONTRASEÑA --> LOGIN
    public Usuario login(String username, String password) throws ServiceException {
        if (username == null || password == null || username.isBlank() || password.isBlank()) {
            throw new ServiceException("Usuario o contraseña vacíos");
        }

        try {
            Usuario usuario = daoUsuario.buscarPorUsernameYPassword(username, password);
            if (usuario == null) {
                throw new ServiceException("Credenciales incorrectas");
            }
            return usuario;
        } catch (DAOException e) {
            throw new ServiceException("Error en login: " + e.getMessage());
        }
    }

}
