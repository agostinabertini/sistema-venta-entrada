package dao;

import entidades.Espectaculo;
import entidades.Estadio;
import service.ServiceEstadio;
import service.ServiceException;

import java.util.ArrayList;
import java.sql.*;

public class DAOEspectaculo implements IDAO<Espectaculo> {

    //INSERTAR
    public void insertar(Espectaculo espectaculo) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet generatedKeys = null;
        try {
            connection = ConexionBD.obtenerConexion();

            String sql = "INSERT INTO Espectaculo (nombre, fechaHora, idEstadio) VALUES (?, ?, ?)";
            preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            preparedStatement.setString(1, espectaculo.getNombre());
            preparedStatement.setTimestamp(2, Timestamp.valueOf(espectaculo.getFechaHora()));
            preparedStatement.setInt(3, espectaculo.getEstadio().getIdEstadio());

            int resultado = preparedStatement.executeUpdate();
            System.out.println("Se agregó " + resultado + " espectáculo/s");

            //con el generated keys guardo el ID auto-incremental que genera la base de datos
            generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                espectaculo.setIdEspectaculo(generatedKeys.getInt(1));
            }

        } catch (SQLException e) {
            throw new DAOException("No se pudo guardar el espectáculo: " + e.getMessage());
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
    public void modificar(Espectaculo elemento) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = ConexionBD.obtenerConexion();

            String sql = "UPDATE Espectaculo SET nombre=?, fechaHora=?, idEstadio=? WHERE idEspectaculo=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, elemento.getNombre());
            preparedStatement.setTimestamp(2, Timestamp.valueOf(elemento.getFechaHora()));
            preparedStatement.setInt(3, elemento.getEstadio().getIdEstadio());
            preparedStatement.setInt(4, elemento.getIdEspectaculo());

            int resultado = preparedStatement.executeUpdate();
            if (resultado == 0) {
                System.out.println("No se encontró el espectáculo con ID " + elemento.getIdEspectaculo());
            } else {
                System.out.println("Se modificó " + resultado + " espectáculo/s");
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

            String sql = "DELETE FROM Espectaculo WHERE idEspectaculo=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            int resultado = preparedStatement.executeUpdate();
            if (resultado == 0) {
                System.out.println("No se encontró el espectáculo con ID " + id);
            } else {
                System.out.println("Se eliminó " + resultado + " espectáculo/s");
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
    public Espectaculo consultar(int id) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        Espectaculo espectaculo = null;
        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT * FROM Espectaculo WHERE idEspectaculo=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            rs = preparedStatement.executeQuery();

            if (rs.next()) {
                espectaculo = new Espectaculo();
                espectaculo.setIdEspectaculo(rs.getInt("idEspectaculo"));
                espectaculo.setNombre(rs.getString("nombre"));
                espectaculo.setFechaHora(rs.getTimestamp("fechaHora").toLocalDateTime());

                int idEstadio = rs.getInt("idEstadio");
                Estadio estadio = new ServiceEstadio().consultar(idEstadio);  // Carga estadio completo
                espectaculo.setEstadio(estadio);
            }
        } catch (SQLException | ServiceException e) {
            throw new DAOException("No se encontró el espectáculo: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return espectaculo;
    }

    //CONSULTAR TODOS
    @Override
    public ArrayList<Espectaculo> consultarTodos() throws DAOException {
        ArrayList<Espectaculo> espectaculos = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT e.idEspectaculo, e.nombre, e.fechaHora, " +
                    "es.idEstadio, es.nombre AS nombreEstadio " +
                    "FROM Espectaculo e JOIN Estadio es ON e.idEstadio = es.idEstadio";
            preparedStatement = connection.prepareStatement(sql);
            rs = preparedStatement.executeQuery();

            while (rs.next()) {
                Espectaculo espectaculo = new Espectaculo();
                espectaculo.setIdEspectaculo(rs.getInt("idEspectaculo"));
                espectaculo.setNombre(rs.getString("nombre"));
                espectaculo.setFechaHora(rs.getTimestamp("fechaHora").toLocalDateTime());

                int idEstadio = rs.getInt("idEstadio");
                Estadio estadio = new ServiceEstadio().consultar(idEstadio);  // Carga estadio completo
                espectaculo.setEstadio(estadio);

                espectaculos.add(espectaculo);
            }
        } catch (SQLException e) {
            throw new DAOException("No se pudieron obtener los espectáculos: " + e.getMessage());
        } catch (ServiceException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return espectaculos;
    }
}
