/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author USUARIO
 */
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class CanchaDAO {

    public boolean guardarCancha(Cancha cancha) {
        String sql = "INSERT INTO canchas (nombre, deporte, capacidad) VALUES (?, ?, ?)";

        try (Connection conn = ConexionDB.conectar(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cancha.getNombre());
            pstmt.setString(2, cancha.getDeporte());
            pstmt.setInt(3, cancha.getCapacidad());

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0; // Retorna true si se guardó

        } catch (SQLException e) {
            System.out.println("Error en la BD: " + e.getMessage());
            return false;
        }
    }

    public boolean consultarCanchas(String nombreBuscar) {

        String sql = "SELECT * FROM canchas " + "WHERE nombre = ?";

        try (
                Connection conexion = ConexionDB.conectar(); PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, nombreBuscar);
            ResultSet resultSet = pstmt.executeQuery();

            if (resultSet.next()) {
                int id = resultSet.getInt("id");
                String nombre = resultSet.getString("nombre");
                String deporte = resultSet.getString("deporte");
                int capacidad = resultSet.getInt("capacidad");
                System.out.println("----------------");
                System.out.println("ID: " + id);
                System.out.println("Nombre: " + nombre);
                System.out.println("Deporte: " + deporte);
                System.out.println("Capacidad: " + capacidad);
                return true;

            } else {
                System.out.println("Cancha no encontrada");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar: "+ e.getMessage()
            );
            return false;
        }
    }

    // ACTUALIZAR
    public boolean actualizarCancha(String nombreActual, int opcion, String nuevoValor) {
        String sql = "";

        switch (opcion) {
            case 1:
                sql = "UPDATE canchas " + "SET nombre = ? " + "WHERE nombre = ?";
                break;

            case 2:
                sql = "UPDATE canchas " + "SET deporte = ? " + "WHERE nombre = ?";
                break;

            case 3:
                sql = "UPDATE canchas " + "SET capacidad = ? " + "WHERE nombre = ?";
                break;
        }

        try (
                Connection conexion = ConexionDB.conectar(); PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            if (opcion == 3) {
                pstmt.setInt(1, Integer.parseInt(nuevoValor));
            } else {
                pstmt.setString(1, nuevoValor);
            }

            pstmt.setString(2, nombreActual);

            int filas = pstmt.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }
}
