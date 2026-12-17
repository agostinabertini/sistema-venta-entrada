package dao;

import entidades.*;
import service.*;

import java.sql.*;
import java.util.ArrayList;

import java.time.LocalDateTime;
import java.sql.Timestamp;

public class DAOVenta implements IDAO<Venta>{

    //INSERTAR
    @Override
    public void insertar(Venta venta) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet generatedKeys = null;
        try {
            connection = ConexionBD.obtenerConexion();

            String sql = "INSERT INTO Venta (idUsuario, clienteNombre, cantidadEntradas, idEspectaculo, idEstadio, idUbicacion, fecha, precioTotal) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            preparedStatement.setInt(1, venta.getUsuario().getIdUsuario());
            preparedStatement.setString(2,venta.getClienteNombre());
            preparedStatement.setInt(3, venta.getCantidadEntradas());
            preparedStatement.setInt(4, venta.getEspectaculo().getIdEspectaculo());
            preparedStatement.setInt(5, venta.getEstadio().getIdEstadio());
            preparedStatement.setInt(6, venta.getUbicacion().getIdUbicacion());
            preparedStatement.setTimestamp(7, Timestamp.valueOf(venta.getFecha()));
            preparedStatement.setDouble(8,venta.getPrecioTotal());

            int resultado = preparedStatement.executeUpdate();
            System.out.println("Se agregó " + resultado + " venta/s");

            //con el generated keys guardo el ID auto-incremental que genera la base de datos
            generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                venta.setIdVenta(generatedKeys.getInt(1));
            }

        } catch (SQLException e) {
            throw new DAOException("No se pudo guardar la venta: " + e.getMessage());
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
    public void modificar(Venta elemento) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = ConexionBD.obtenerConexion();

            String sql = "UPDATE Venta SET idUsuario=?, clienteNombre=?, cantidadEntradas=?, idEspectaculo=?, idEstadio=?, idUbicacion=?, fecha=?, precioTotal=? WHERE idVenta=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, elemento.getUsuario().getIdUsuario());
            preparedStatement.setString(2, elemento.getClienteNombre());
            preparedStatement.setInt(3, elemento.getCantidadEntradas());
            preparedStatement.setInt(4, elemento.getEspectaculo().getIdEspectaculo());
            preparedStatement.setInt(5, elemento.getEstadio().getIdEstadio());
            preparedStatement.setInt(6, elemento.getUbicacion().getIdUbicacion());
            preparedStatement.setTimestamp(7, Timestamp.valueOf(elemento.getFecha()));
            preparedStatement.setDouble(8, elemento.getPrecioTotal());
            preparedStatement.setInt(9, elemento.getIdVenta());

            int resultado = preparedStatement.executeUpdate();
            if (resultado == 0) {
                System.out.println("No se encontró la venta con ID " + elemento.getIdVenta());
            } else {
                System.out.println("Se modificó " + resultado + " venta/s");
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

            String sql = "DELETE FROM Venta WHERE idVenta=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            int resultado = preparedStatement.executeUpdate();
            if (resultado == 0) {
                System.out.println("No se encontró la venta con ID " + id);
            } else {
                System.out.println("Se eliminó " + resultado + " venta/s");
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
    public Venta consultar(int id) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        Venta venta = null;
        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT * FROM Venta WHERE idVenta=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            rs = preparedStatement.executeQuery();

            if (rs.next()) {
                venta = new Venta();
                //Usuario
                Usuario usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("idUsuario"));
                venta.setUsuario(usuario);
                //Cliente
                venta.setClienteNombre(rs.getString("clienteNombre"));
                venta.setCantidadEntradas(rs.getInt("cantidadEntradas"));
                //Espectáculo
                Espectaculo espectaculo = new Espectaculo();
                espectaculo.setIdEspectaculo(rs.getInt("idEspectaculo"));
                venta.setEspectaculo(espectaculo);
                //Estadio
                Estadio estadio = new Estadio();
                estadio.setIdEstadio(rs.getInt("idEstadio"));
                venta.setEstadio(estadio);
                //Ubicacion
                Ubicacion ubicacion = new Ubicacion();
                ubicacion.setIdUbicacion(rs.getInt("idUbicacion"));
                venta.setUbicacion(ubicacion);
                //Fecha y precio total
                venta.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
                venta.setPrecioTotal(rs.getDouble("precioTotal"));
            }
        } catch (SQLException e) {
            throw new DAOException("No se encontró la venta: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return venta;
    }

    //CONSULTAR TODOS
    @Override
    public ArrayList<Venta> consultarTodos() throws DAOException {
        ArrayList<Venta> ventas = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT v.idVenta, v.clienteNombre, v.cantidadEntradas, v.fecha, v.precioTotal, " +
                    "u.idUsuario, u.nombre AS nombreUsuario, u.email, u.rol, " +
                    "e.idEspectaculo, e.nombre AS nombreEspectaculo, e.fechaHora, " +
                    "es.idEstadio, es.nombre AS nombreEstadio, " +
                    "u2.idUbicacion, u2.nombre AS nombreUbicacion, u2.precio, u2.capacidad, u2.foto " +
                    "FROM Venta v " +
                    "JOIN Usuario u ON v.idUsuario = u.idUsuario " +
                    "JOIN Espectaculo e ON v.idEspectaculo = e.idEspectaculo " +
                    "JOIN Estadio es ON v.idEstadio = es.idEstadio " +
                    "JOIN Ubicacion u2 ON v.idUbicacion = u2.idUbicacion";

            preparedStatement = connection.prepareStatement(sql);
            rs = preparedStatement.executeQuery();

            while (rs.next()) {
                Venta venta = new Venta();
                //Cliente, fecha y precio total
                venta.setIdVenta(rs.getInt("idVenta"));
                venta.setClienteNombre(rs.getString("clienteNombre"));
                venta.setCantidadEntradas(rs.getInt("cantidadEntradas"));
                venta.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
                venta.setPrecioTotal(rs.getDouble("precioTotal"));
                //Usuario
                Usuario usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("idUsuario"));
                usuario.setNombre(rs.getString("nombreUsuario"));
                usuario.setEmail(rs.getString("email"));
                usuario.setRol(rs.getString("rol"));
                venta.setUsuario(usuario);
                //Espectáculo
                Espectaculo espectaculo = new Espectaculo();
                espectaculo.setIdEspectaculo(rs.getInt("idEspectaculo"));
                espectaculo.setNombre(rs.getString("nombreEspectaculo"));
                espectaculo.setFechaHora(rs.getTimestamp("fechaHora").toLocalDateTime());
                venta.setEspectaculo(espectaculo);
                //Estadio
                Estadio estadio = new Estadio();
                estadio.setIdEstadio(rs.getInt("idEstadio"));
                estadio.setNombre(rs.getString("nombreEstadio"));
                venta.setEstadio(estadio);
                //Ubicación
                Ubicacion ubicacion = new Ubicacion();
                ubicacion.setIdUbicacion(rs.getInt("idUbicacion"));
                ubicacion.setNombre(rs.getString("nombreUbicacion"));
                ubicacion.setPrecio(rs.getDouble("precio"));
                ubicacion.setCapacidad(rs.getInt("capacidad"));
                ubicacion.setFoto(rs.getString("foto"));
                venta.setUbicacion(ubicacion);

                ventas.add(venta);
            }
        } catch (SQLException e) {
            throw new DAOException("No se pudieron obtener las ventas: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return ventas;
    }

    //Método propio: CONSULTAR POR ID USUARIO --> Reporte ventas de cada vendedor
    public ArrayList<Venta> consultarPorIdUsuario (int idVenta) throws DAOException, ServiceException {
        ArrayList<Venta> ventas = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT * FROM Venta WHERE idUsuario = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, idVenta);
            rs = preparedStatement.executeQuery();

            while (rs.next()) {
                Venta venta = new Venta();
                venta.setIdVenta(rs.getInt("idVenta"));
                venta.setClienteNombre(rs.getString("clienteNombre"));
                venta.setCantidadEntradas(rs.getInt("cantidadEntradas"));

                int idUsuario = rs.getInt("idUsuario");
                int idEspectaculo = rs.getInt("idEspectaculo");
                int idUbicacion = rs.getInt("idUbicacion");
                int idEstadio = rs.getInt("idEstadio");

                Usuario usuario = new ServiceUsuario().consultar(idUsuario);
                venta.setUsuario(usuario);

                Espectaculo espectaculo = new ServiceEspectaculo().consultar(idEspectaculo);
                venta.setEspectaculo(espectaculo);

                Ubicacion ubicacion = new ServiceUbicacion().consultar(idUbicacion);
                venta.setUbicacion(ubicacion);

                Estadio estadio = new ServiceEstadio().consultar(idEstadio);
                venta.setEstadio(estadio);

                venta.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
                venta.setPrecioTotal(rs.getDouble("precioTotal"));

                ventas.add(venta);
            }
        } catch (SQLException e) {
            throw new DAOException("Error al consultar venta por ID: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return ventas;
    }

    //Método propio: CONSULTAR VENTAS POR ESPECTÁCULO Y RANGO FECHAS --> Ver reporte administrador
    public ArrayList<Venta> consultarPorEspectaculoYFecha(int idEspectaculo, LocalDateTime desde, LocalDateTime hasta) throws DAOException {
        ArrayList<Venta> ventas = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT * FROM Venta WHERE idEspectaculo = ? AND fecha BETWEEN ? AND ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, idEspectaculo);
            preparedStatement.setTimestamp(2, java.sql.Timestamp.valueOf(desde));
            preparedStatement.setTimestamp(3, java.sql.Timestamp.valueOf(hasta));
            rs = preparedStatement.executeQuery();

            while (rs.next()) {
                Venta venta = new Venta();
                venta.setIdVenta(rs.getInt("idVenta"));
                venta.setClienteNombre(rs.getString("clienteNombre"));
                venta.setCantidadEntradas(rs.getInt("cantidadEntradas"));

                int idUsuario = rs.getInt("idUsuario");
                int idUbicacion = rs.getInt("idUbicacion");
                int idEstadio = rs.getInt("idEstadio");

                Usuario usuario = new ServiceUsuario().consultar(idUsuario);
                venta.setUsuario(usuario);

                Espectaculo espectaculo = new ServiceEspectaculo().consultar(idEspectaculo);
                venta.setEspectaculo(espectaculo);

                Ubicacion ubicacion = new ServiceUbicacion().consultar(idUbicacion);
                venta.setUbicacion(ubicacion);

                Estadio estadio = new ServiceEstadio().consultar(idEstadio);
                venta.setEstadio(estadio);

                venta.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
                venta.setPrecioTotal(rs.getDouble("precioTotal"));

                ventas.add(venta);
            }

        } catch (Exception e) {
            throw new DAOException("Error al consultar ventas por espectáculo y fecha: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }

        return ventas;
    }

    //VALIDACIONES --> Adicionales ----------------------------------------------------------------------------------
    //Método propio: OBTENER CANTIDAD VENDIDA POR UBICACIÓN
    public int obtenerCantidadVendidaPorUbicacion(int idUbicacion) throws DAOException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        int cantidadVendida = 0;

        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT COALESCE(SUM(cantidadEntradas), 0) AS totalVendidas FROM Venta WHERE idUbicacion = ?"; //COALESCE --> si es nulo, pasa 0
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, idUbicacion);
            rs = preparedStatement.executeQuery();

            if (rs.next()) {
                cantidadVendida = rs.getInt("totalVendidas");
            }

        } catch (SQLException e) {
            throw new DAOException("Error al consultar cantidad vendida: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }

        return cantidadVendida;
    }

    //Método propio: OBTENER CANTIDAD VENDIDA POR ESTADIO
    public int obtenerEntradasVendidasPorEstadio(int idEstadio) throws DAOException {
        int total = 0;
        Connection connection = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            connection = ConexionBD.obtenerConexion();
            String sql = "SELECT COALESCE(SUM(cantidadEntradas), 0) AS totalEntradas FROM Venta WHERE idEstadio = ?"; //COALESCE --> si es nulo, pasa 0
            ps = connection.prepareStatement(sql);
            ps.setInt(1, idEstadio);
            rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getInt("totalEntradas");
            }
        } catch (SQLException e) {
            throw new DAOException("Error al consultar entradas vendidas por estadio: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new DAOException("Error al cerrar la conexión");
            }
        }
        return total;
    }
}
