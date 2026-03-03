/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.klijenti;

import domen.Klijent;
import operacija.ApstraktnaGenerickaAplikacija;

/**
 *
 * @author djordje
 */
public class ObrisiKlijentaOperacija extends ApstraktnaGenerickaAplikacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof Klijent)){
            throw new Exception("Sistem ne moze da obrise klijenta"); 
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        System.out.println("Izvrsavanje operacije brisanje klijenta...");
        try {
            broker.delete((Klijent)param);
        } catch (Exception exp) {
            System.out.println(exp);
            throw new Exception("Klijent ne može biti obrisan jer ima rezervacije.");
        }
    }
    
}
