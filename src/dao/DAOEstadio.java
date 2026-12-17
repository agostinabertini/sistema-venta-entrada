package dao;

import entidades.Estadio;
import entidades.Ubicacion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAOEstadio implements IDAO<Estadio> {

    //INSERTAR
    public void insertar(Estadio estadio) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet generatedKeys = null;
        try {
            connection = ConexionBD.obtenerConexion();

            String sql = "INSERT INTO Estadio (nombre, capacidad, foto) VALUES (?, ?, ?)";
            preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            preparedStatement.setString(1, estadio.getNombre());
            preparedStatement.setInt(2, estadio.getCapacidad());
            preparedStatement.setString(3, estadio.getFoto());

            int resultado = preparedStatement.executeUpdate();
            System.out.println("Se agregó " + resultado + " estadio");

            //con el generated keys guardo el ID auto-incremental que genera la base de datos
            generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                estadio.setIdEstadio(generatedKeys.getInt(1));
            }

        } catch (SQLException e) {
            throw new DAOException("No se pudo guardar el estadio: " + e.getMessage());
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
    public void modificar(Estadio elemento) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = ConexionBD.obtenerConexion();

            String sql = "UPDATE Estadio SET nombre=?, capacidad=?, foto=? WHERE idEstadio=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, elemento.getNombre());
            preparedStatement.setInt(2, elemento.getCapacidad());
            preparedStatement.setString(3, elemento.getFoto());
            preparedStatement.setInt(4, elemento.getIdEstadio());

            int resultado = preparedStatement.executeUpdate();
            if (resultado == 0) {
                System.out.println("No se encontró el estadio con ID " + elemento.getIdEstadio());
            } else {
                System.out.println("Se modificó " + resultado + " estadio/s");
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

            String sql = "DELETE FROM Estadio WHERE idEstadio=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            int resultado = preparedStatement.executeUpdate();
            if (resultado == 0) {
                System.out.println("No se encontró el estadio con ID " + id);
            } else {
                System.out.println("Se eliminó " + resultado + " estadio/s");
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
    public Estadio consultar(int id) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        Estadio estadio = null;
        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT * FROM Estadio WHERE idEstadio=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            rs = preparedStatement.executeQuery();

            if (rs.next()) {
                estadio = new Estadio();
                estadio.setIdEstadio(rs.getInt("idEstadio"));
                estadio.setNombre(rs.getString("nombre"));
                estadio.setFoto(rs.getString("foto"));

                DAOUbicacion daoUbicacion = new DAOUbicacion();
                List<Ubicacion> ubicaciones = daoUbicacion.consultarPorEstadio(estadio.getIdEstadio());
                estadio.setUbicaciones(ubicaciones);
            }
        } catch (SQLException e) {
            throw new DAOException("No se encontró el estadio: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return estadio;
    }

    //CONSULTAR TODOS
    @Override
    public ArrayList<Estadio> consultarTodos() throws DAOException {
        ArrayList<Estadio> estadios = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT idEstadio, nombre, capacidad, foto FROM Estadio";
            preparedStatement = connection.prepareStatement(sql);
            rs = preparedStatement.executeQuery();

            while (rs.next()) {
                Estadio estadio = new Estadio();
                estadio.setIdEstadio(rs.getInt("idEstadio"));
                estadio.setNombre(rs.getString("nombre"));
                estadio.setFoto(rs.getString("foto"));

                DAOUbicacion daoUbicacion = new DAOUbicacion();
                List<Ubicacion> ubicaciones = daoUbicacion.consultarPorEstadio(estadio.getIdEstadio());
                estadio.setUbicaciones(ubicaciones);

                estadios.add(estadio);
            }
        } catch (SQLException e) {
            throw new DAOException("No se pudieron obtener los estadios: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return estadios;
    }

}
