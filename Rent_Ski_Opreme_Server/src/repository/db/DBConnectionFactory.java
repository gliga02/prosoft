/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import konfiguracija.Konfiguracija;

/**
 *
 * @author djordje
 */
public class DBConnectionFactory {
    private static DBConnectionFactory instance;
    private Connection connection;
    
    private DBConnectionFactory() throws SQLException {
        try {
            Class.forName(Konfiguracija.getInstance().getProperty("driver"));
            connection = DriverManager.getConnection(Konfiguracija.getInstance().getProperty("url"), 
                    Konfiguracija.getInstance().getProperty("username"), 
                    Konfiguracija.getInstance().getProperty("password"));
            connection.setAutoCommit(false);
        } catch (ClassNotFoundException | SQLException ex) {
            throw new SQLException("Neuspesno povezivanje sa bazom!", ex);
        }
    }
    
    public static DBConnectionFactory getInstance() throws SQLException {
        if (instance == null) {
            instance = new DBConnectionFactory();
        }
        
        return instance;
    }
    
    public Connection getConnection() {
        return connection;
    }
}
