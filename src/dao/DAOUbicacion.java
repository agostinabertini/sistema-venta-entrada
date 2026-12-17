package dao;

import entidades.Ubicacion;

import java.sql.*;
import java.util.ArrayList;

public class DAOUbicacion implements IDAO<Ubicacion> {

    //INSERTAR
    public void insertar(Ubicacion ubicacion) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet generatedKeys = null;
        try {
            connection = ConexionBD.obtenerConexion();

            String sql = "INSERT INTO Ubicacion (nombre, precio, capacidad, foto, idEstadio) VALUES (?, ?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            preparedStatement.setString(1, ubicacion.getNombre());
            preparedStatement.setDouble(2, ubicacion.getPrecio());
            preparedStatement.setInt(3, ubicacion.getCapacidad());
            preparedStatement.setString(4, ubicacion.getFoto());
            preparedStatement.setInt(5, ubicacion.getIdEstadio());  // nuevo


            int resultado = preparedStatement.executeUpdate();
            System.out.println("Se agregó " + resultado + " ubicación");

            //con el generated keys guardo el ID auto-incremental que genera la base de datos
            generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                ubicacion.setIdUbicacion(generatedKeys.getInt(1));
            }

        } catch (SQLException e) {
            throw new DAOException("No se pudo guardar la ubicación: " + e.getMessage());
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
    public void modificar(Ubicacion elemento) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = ConexionBD.obtenerConexion();

            String sql = "UPDATE Ubicacion SET nombre=?, precio=?, capacidad=?, foto=?, idEstadio=? WHERE idUbicacion=?";
            preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, elemento.getNombre());
            preparedStatement.setDouble(2, elemento.getPrecio());
            preparedStatement.setInt(3, elemento.getCapacidad());
            preparedStatement.setString(4, elemento.getFoto());
            preparedStatement.setInt(5, elemento.getIdEstadio());
            preparedStatement.setInt(6, elemento.getIdUbicacion());


            int resultado = preparedStatement.executeUpdate();
            if (resultado == 0) {
                System.out.println("No se encontró la ubicación con ID " + elemento.getIdUbicacion());
            } else {
                System.out.println("Se modificó " + resultado + " ubicación");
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

            String sql = "DELETE FROM Ubicacion WHERE idUbicacion=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            int resultado = preparedStatement.executeUpdate();
            if (resultado == 0) {
                System.out.println("No se encontró la ubicación con ID " + id);
            } else {
                System.out.println("Se eliminó " + resultado + " ubicación");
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
    public Ubicacion consultar(int id) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        Ubicacion ubicacion = null;
        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT * FROM Ubicacion WHERE idUbicacion=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            rs = preparedStatement.executeQuery();

            if (rs.next()) {
                ubicacion = new Ubicacion();
                ubicacion.setIdUbicacion(rs.getInt("idUbicacion"));
                ubicacion.setNombre(rs.getString("nombre"));
                ubicacion.setPrecio(rs.getDouble("precio"));
                ubicacion.setCapacidad(rs.getInt("capacidad"));
                ubicacion.setFoto(rs.getString("foto"));
                ubicacion.setIdEstadio(rs.getInt("idEstadio"));

            }
        } catch (SQLException e) {
            throw new DAOException("No se encontró la ubicación: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return ubicacion;
    }

    //CONSULTAR TODOS
    @Override
    public ArrayList<Ubicacion> consultarTodos() throws DAOException {
        ArrayList<Ubicacion> ubicaciones = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT idUbicacion, nombre, precio, capacidad, foto, idEstadio FROM Ubicacion";
            preparedStatement = connection.prepareStatement(sql);
            rs = preparedStatement.executeQuery();

            while (rs.next()) {
                Ubicacion ubicacion = new Ubicacion();
                ubicacion.setIdUbicacion(rs.getInt("idUbicacion"));
                ubicacion.setNombre(rs.getString("nombre"));
                ubicacion.setPrecio(rs.getDouble("precio"));
                ubicacion.setCapacidad(rs.getInt("capacidad"));
                ubicacion.setFoto(rs.getString("foto"));
                ubicacion.setIdEstadio(rs.getInt("idEstadio"));

                ubicaciones.add(ubicacion);
            }
        } catch (SQLException e) {
            throw new DAOException("No se pudieron obtener las ubicaciones: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return ubicaciones;
    }

    //Método propio: CONSULTAR POR ESTADIO
    public ArrayList<Ubicacion> consultarPorEstadio(int idEstadio) throws DAOException {
        ArrayList<Ubicacion> ubicaciones = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT * FROM Ubicacion WHERE idEstadio=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, idEstadio);
            rs = preparedStatement.executeQuery();

            while (rs.next()) {
                Ubicacion ubicacion = new Ubicacion();
                ubicacion.setIdUbicacion(rs.getInt("idUbicacion"));
                ubicacion.setNombre(rs.getString("nombre"));
                ubicacion.setPrecio(rs.getDouble("precio"));
                ubicacion.setCapacidad(rs.getInt("capacidad"));
                ubicacion.setFoto(rs.getString("foto"));

                ubicaciones.add(ubicacion);
            }
        } catch (SQLException e) {
            throw new DAOException("Error al consultar ubicaciones por estadio: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return ubicaciones;
    }

}
