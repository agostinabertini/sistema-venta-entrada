package dao;

import entidades.Promocion;

import java.util.ArrayList;
import java.sql.*;

public class DAOPromocion implements IDAO<Promocion>{

    //INSERTAR
    public void insertar(Promocion promocion) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet generatedKeys = null;
        try {
            connection = ConexionBD.obtenerConexion();

            String sql = "INSERT INTO Promocion (descripcion, horaInicio, horaFin, porcentajeDescuento) VALUES (?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            preparedStatement.setString(1, promocion.getDescripcion());
            preparedStatement.setTime(2, Time.valueOf(promocion.getHoraInicio()));
            preparedStatement.setTime(3, Time.valueOf(promocion.getHoraFin()));
            preparedStatement.setDouble(4, promocion.getPorcentajeDescuento());

            int resultado = preparedStatement.executeUpdate();
            System.out.println("Se agregó " + resultado + " promoción/es");

            //con el generated keys guardo el ID auto-incremental que genera la base de datos
            generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                promocion.setIdPromocion(generatedKeys.getInt(1));
            }

        } catch (SQLException e) {
            throw new DAOException("No se pudo guardar la promoción: " + e.getMessage());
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
    public void modificar(Promocion promocion) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = ConexionBD.obtenerConexion();

            String sql = "UPDATE Promocion SET descripcion=?, horaInicio=?, horaFin=?, porcentajeDescuento=? WHERE idPromocion=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, promocion.getDescripcion());
            preparedStatement.setTime(2, Time.valueOf(promocion.getHoraInicio()));
            preparedStatement.setTime(3, Time.valueOf(promocion.getHoraFin()));
            preparedStatement.setDouble(4, promocion.getPorcentajeDescuento());
            preparedStatement.setInt(5, promocion.getIdPromocion());

            int resultado = preparedStatement.executeUpdate();
            if (resultado == 0) {
                System.out.println("No se encontró la promoción con ID " + promocion.getIdPromocion());
            } else {
                System.out.println("Se modificó " + resultado + " promoción/es");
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

            String sql = "DELETE FROM Promocion WHERE idPromocion=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            int resultado = preparedStatement.executeUpdate();
            if (resultado == 0) {
                System.out.println("No se encontró la promoción con ID " + id);
            } else {
                System.out.println("Se eliminó " + resultado + " promoción/es");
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
    public Promocion consultar(int id) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        Promocion promocion = null;
        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT * FROM Promocion WHERE idPromocion=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            rs = preparedStatement.executeQuery();

            if (rs.next()) {
                promocion = new Promocion();
                promocion.setIdPromocion(rs.getInt("idPromocion"));
                promocion.setDescripcion(rs.getString("descripcion"));
                promocion.setHoraInicio(rs.getTime("horaInicio").toLocalTime());
                promocion.setHoraFin(rs.getTime("horaFin").toLocalTime());
                promocion.setPorcentajeDescuento(rs.getDouble("porcentajeDescuento"));
            }
        } catch (SQLException e) {
            throw new DAOException("No se encontró la promoción: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return promocion;
    }

    //CONSULTAR TODOS
    @Override
    public ArrayList<Promocion> consultarTodos() throws DAOException {
        ArrayList<Promocion> promociones = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT * FROM Promocion";
            preparedStatement = connection.prepareStatement(sql);
            rs = preparedStatement.executeQuery();

            while (rs.next()) {
                Promocion promocion = new Promocion();
                promocion.setIdPromocion(rs.getInt("idPromocion"));
                promocion.setDescripcion(rs.getString("descripcion"));
                promocion.setHoraInicio(rs.getTime("horaInicio").toLocalTime());
                promocion.setHoraFin(rs.getTime("horaFin").toLocalTime());
                promocion.setPorcentajeDescuento(rs.getDouble("porcentajeDescuento"));

                promociones.add(promocion);
            }
        } catch (SQLException e) {
            throw new DAOException("No se pudieron obtener las promociones: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return promociones;
    }

}
