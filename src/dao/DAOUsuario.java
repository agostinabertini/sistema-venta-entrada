package dao;

import entidades.Usuario;

import java.sql.*;
import java.util.ArrayList;

public class DAOUsuario implements IDAO<Usuario> {

    //INSERTAR
    public void insertar(Usuario usuario) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet generatedKeys = null;
        try {
            connection = ConexionBD.obtenerConexion();

            String sql = "INSERT INTO Usuario (nombre, email, username, password, rol) VALUES (?, ?, ?, ?, ?)";

            preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            preparedStatement.setString(1, usuario.getNombre());
            preparedStatement.setString(2, usuario.getEmail());
            preparedStatement.setString(3, usuario.getUsername());
            preparedStatement.setString(4, usuario.getPassword());
            preparedStatement.setString(5, usuario.getRol());

            int resultado = preparedStatement.executeUpdate();
            System.out.println("Se agregó " + resultado + " usuario");

            //con el generated keys guardo el ID auto-incremental que genera la base de datos
            generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                usuario.setIdUsuario(generatedKeys.getInt(1));
            }

        } catch (SQLException e) {
            throw new DAOException("No se pudo guardar el usuario: " + e.getMessage());
        } finally {
            try {
                if (generatedKeys != null) generatedKeys.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
    }

    //MODIFICAR
    @Override
    public void modificar(Usuario elemento) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = ConexionBD.obtenerConexion();

            String sql = "UPDATE Usuario SET nombre=?, email=?, username=?, password=?, rol=? WHERE idUsuario=?";

            preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, elemento.getNombre());
            preparedStatement.setString(2, elemento.getEmail());
            preparedStatement.setString(3, elemento.getUsername());
            preparedStatement.setString(4, elemento.getPassword());
            preparedStatement.setString(5, elemento.getRol());
            preparedStatement.setInt(6, elemento.getIdUsuario());

            int resultado = preparedStatement.executeUpdate();
            if (resultado == 0) {
                System.out.println("No se encontró el usuario con ID " + elemento.getIdUsuario());
            } else {
                System.out.println("Se modificó " + resultado + " usuario/s");
            }

        } catch (SQLException e) {
            throw new DAOException("No se pudo modificar: " + e.getMessage());
        } finally {
            try {
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
    }

    //ELIMINAR
    @Override
    public void eliminar(int id) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = ConexionBD.obtenerConexion();

            String sql = "DELETE FROM Usuario WHERE idUsuario=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            int resultado = preparedStatement.executeUpdate();
            if (resultado == 0) {
                System.out.println("No se encontró el usuario con ID " + id);
            } else {
                System.out.println("Se eliminó " + resultado + " usuario/s");
            }

        } catch (SQLException e) {
            throw new DAOException("No se pudo eliminar: " + e.getMessage());
        } finally {
            try {
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
    }

    //CONSULTAR
    @Override
    public Usuario consultar(int id) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        Usuario usuario = null;
        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT * FROM Usuario WHERE idUsuario=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            rs = preparedStatement.executeQuery();

            if (rs.next()) {
                usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("idUsuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setUsername(rs.getString("username"));
                usuario.setPassword(rs.getString("password"));
                usuario.setEmail(rs.getString("email"));
                usuario.setRol(rs.getString("rol"));
            }
        } catch (SQLException e) {
            throw new DAOException("No se encontró el usuario: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return usuario;
    }

    //CONSULTAR TODOS
    @Override
    public ArrayList<Usuario> consultarTodos() throws DAOException {
        ArrayList<Usuario> usuarios = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT idUsuario, nombre, email, username, password, rol FROM Usuario";
            preparedStatement = connection.prepareStatement(sql);
            rs = preparedStatement.executeQuery();

            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("idUsuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setEmail(rs.getString("email"));
                usuario.setUsername(rs.getString("username"));
                usuario.setPassword(rs.getString("password"));
                usuario.setRol(rs.getString("rol"));

                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            throw new DAOException("No se pudieron obtener los usuarios: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return usuarios;
    }

    //Método propio: BUSCAR POR NOMBRE DE USUARIO Y CONTRASEÑA --> LOGIN
    public Usuario buscarPorUsernameYPassword(String username, String password) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        Usuario usuario = null;

        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT * FROM Usuario WHERE username = ? AND password = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);

            rs = preparedStatement.executeQuery();

            if (rs.next()) {
                usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("idUsuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setEmail(rs.getString("email"));
                usuario.setUsername(rs.getString("username"));
                usuario.setPassword(rs.getString("password"));
                usuario.setRol(rs.getString("rol"));
            }
        } catch (SQLException e) {
            throw new DAOException("Error al buscar el usuario: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return usuario;
    }

}
