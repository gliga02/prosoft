/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repository.db;

import java.sql.SQLException;
import repository.Repository;

/**
 *
 * @author djordje
 */
public interface DBRepository<T> extends Repository<T>{
    default public void connect() throws SQLException {
        DBConnectionFactory.getInstance().getConnection();
    }
    
    default public void disconnect() throws SQLException {
        DBConnectionFactory.getInstance().getConnection().close();
    }
    
    default public void commit() throws Exception {
        DBConnectionFactory.getInstance().getConnection().commit();
    }

    default public void rollback() throws Exception {
        DBConnectionFactory.getInstance().getConnection().rollback();
    }
}
