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
public class KreirajKlijentaOperacija extends ApstraktnaGenerickaAplikacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Klijent)) {
            throw new Exception("Nevalidan objekat.");
        }

        Klijent k = (Klijent) param;

        if (k.getIme() == null || k.getIme().isEmpty()) {
            throw new Exception("Ime ne sme biti prazno ili null.");
        }
        if (k.getIme().length() > 50) {
            throw new Exception("Ime ne sme biti duze od 50 karaktera.");
        }
        if (!k.getIme().matches("[a-zA-Z]+")) {
            throw new Exception("Ime moze sadrzati samo slova.");
        }

        if (k.getPrezime() == null || k.getPrezime().isEmpty()) {
            throw new Exception("Prezime ne sme biti prazno ili null.");
        }
        if (k.getPrezime().length() > 50) {
            throw new Exception("Prezime ne sme biti duze od 50 karaktera.");
        }
        if (!k.getPrezime().matches("[a-zA-Z]+")) {
            throw new Exception("Prezime moze sadržati samo slova.");
        }

        if (k.getTelefon() == null || k.getTelefon().isEmpty()) {
            throw new Exception("Telefon ne sme biti prazan ili null.");
        }
        if (!k.getTelefon().matches("[0-9]+")) {
            throw new Exception("Telefon moze sadrzati samo brojeve.");
        }
        if (k.getTelefon().length() > 50) {
            throw new Exception("Telefon ne sme biti duzi od 50 karaktera.");
        }
        if (k.getTelefon().length() < 9) {
            throw new Exception("Telefon mora imati bar 9 karaktera.");
        }
        if (k.getTelefon().matches("[0]*")) {
            throw new Exception("Telefon mora imati najmanje jedan broj razlicit od nule.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        System.out.println("Izvrsavanje operacije kreiranja klijenta...");
        broker.add((Klijent)param);
    }
    
}
