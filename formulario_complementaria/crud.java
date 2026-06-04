/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package formulario_complementaria;

/**
 *
 * @author pedro
 */
import java.sql.*;
public class crud 
{
    public boolean registrarUsuario(String email, String nombre, String password, String genero) {
        String sql = "INSERT INTO usuarios (email, nombre, password, genero) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            
            pst.setString(1, email);
            pst.setString(2, nombre);
            pst.setString(3, password);
            pst.setString(4, genero);
            
            int filas = pst.executeUpdate();
            return filas > 0;
            
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }
}
