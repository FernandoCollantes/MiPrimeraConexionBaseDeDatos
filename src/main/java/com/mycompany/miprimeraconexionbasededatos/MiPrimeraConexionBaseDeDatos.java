/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.miprimeraconexionbasededatos;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author DAW2
 */
public class MiPrimeraConexionBaseDeDatos {

    public static void main(String[] args) throws IOException, SQLException {
        System.out.println("Hello World!");

        // URL de conexión del servidor de MYSQL
        String url = "jdbc:mysql://localhost:3306/api_rest_db";
        // Credenciales de usuario
        String usuario = "root";
        String contraseña = "";

        // Objeto para la conexión
        Connection conexion = null;
        PreparedStatement ps= null;

        try {
            // Cargar el driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Establecer la conexión
            conexion = DriverManager.getConnection(url, usuario, contraseña);
            System.out.println("¡Conexión exitosa!");
            
            conexion.setAutoCommit(false);
            
            //primera CRUD --> lectura
            String sql = "SELECT nombre, precio, stock FROM productos WHERE precio > ?";
            ps = conexion.prepareStatement(sql);
            ps.setInt(1, 70);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("Nombre: " + rs.getString("nombre") + ", Precio: " + rs.getInt("precio") + ", Stock: " + rs.getInt("stock"));
                }
            
            sql = "INSERT INTO productos (nombre, precio, stock) VALUES (?, ?, ?)";
            ps = conexion.prepareStatement(sql);
            ps.setString(1, "Iphone 17");
            ps.setInt(2, 1570);
            ps.setInt(3, 30);
            
            int filasInsertadas = ps.executeUpdate();
            System.out.println("Filas insertadas: " + filasInsertadas);
           
            
            
            sql = "UPDATE productos SET nombre = ? WHERE id = ?";
            ps = conexion.prepareStatement(sql);            
            ps.setString(1, "Monitor Full HD 55''");
            ps.setInt(2, 1);
            
            int filasActualizadas = ps.executeUpdate();
            System.out.println("Filas actualizadas: " + filasActualizadas);
            
            
            sql = "DELETE FROM productos WHERE id = ?";
            ps = conexion.prepareStatement(sql);
            ps.setInt(1, 1);
            
            int filasEliminadas = ps.executeUpdate();
            System.out.println("Filas eliminadas: " + filasEliminadas);
            
            conexion.commit();
           
        } catch (ClassNotFoundException e) {
            
            conexion.rollback();
            System.err.println("Error: No se encontró el driver JDBC.");
            e.printStackTrace();
            
        } catch (SQLException e) {
            conexion.rollback();
            System.err.println("Error: No se pudo conectar a la base de datos.");
            e.printStackTrace();
            
        } finally {
            // Cerrar la conexión si está abierta
            if (conexion != null) {
                try {
                    conexion.close();
                    System.out.println("Conexión cerrada.");
                } catch (SQLException e) {
                    System.err.println("Error al cerrar la conexión.");
                    e.printStackTrace();
                }
            }
            ps = null;
        }

    }
}
