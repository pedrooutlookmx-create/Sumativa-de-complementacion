/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package formulario_complementaria;

/**
 *
 * @author pedro
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class dbConnection 
{
    private static final String URL = "jdbc:mysql://localhost:3306/registro_w3docs";
    private static final String USER = "root";
    private static final String PASSWORD = "";  

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa a la BD");
        } catch (ClassNotFoundException e) {
            System.err.println("Error: Driver no encontrado");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Error al conectar a la base de datos");
            e.printStackTrace();
        }
        return conn;
    }
}
