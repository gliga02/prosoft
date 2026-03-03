/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repository;

import java.util.List;

/**
 *
 * @author djordje
 */
public interface Repository<T> {
    List<T> getAll(T param, String uslov) throws Exception;
    
    List<T> getAllWithJoin(T param, String uslov) throws Exception;
    
    void add(T param) throws Exception;
    
    void edit(T param) throws Exception;
    
    void delete(T param) throws Exception;
    
    List<T> getAll();
    
    void addComplex(T param, List<T> lista) throws Exception;
}
