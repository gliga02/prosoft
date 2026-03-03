/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package konfiguracija;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author djordje
 */
public class Konfiguracija {
    private static Konfiguracija instance;
    private Properties konfiguracija;
    private static final String CONFIG_PATH = "config/config.properties";
    
     private Konfiguracija() {
        try {
            konfiguracija = new Properties();
            konfiguracija.load(new FileInputStream(CONFIG_PATH));
        } catch (IOException ex) {
            Logger.getLogger(Konfiguracija.class.getName()).log(Level.SEVERE, "Greska pri ucitavanju konfiguracije", ex);
        }
    }
     
     public static Konfiguracija getInstance() {
        if(instance == null)
            instance = new Konfiguracija();
        return instance;
    }
    
    public String getProperty(String key){
        return konfiguracija.getProperty(key, "N/A");
    }
    
    public void setProperty(String key, String value){
        konfiguracija.setProperty(key, value);
    }
    
    public void sacuvajIzmene(){
        try {
            konfiguracija.store(new FileOutputStream(CONFIG_PATH), null);
        } catch (IOException ex) {
            Logger.getLogger(Konfiguracija.class.getName()).log(Level.SEVERE, "Greska pri cuvanju konfiguracije", ex);
        }
    }
}
