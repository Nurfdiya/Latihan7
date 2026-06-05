package latihan7;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author acer
 */
public class Koneksi {
    private static String user = "root"; 
    private static String password = ""; 
    
    public static Connection getConnection() { 
        Connection connection = null; 
        String driver = "com.mysql.jdbc.Driver"; 
        // Silakan sesuaikan 'db_belajar' dengan nama database MySQL Anda
        String url = "jdbc:mysql://localhost:3306/db_belajar"; 
        
        if (connection == null) { 
            try { 
                Class.forName(driver); 
                connection = DriverManager.getConnection(url, user, password); 
            } catch (ClassNotFoundException | SQLException error) { 
                System.out.println("Koneksi Gagal: " + error.getMessage());
                System.exit(0); 
            }
        }
        return connection; 
    }
}
