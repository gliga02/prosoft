/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Klijent;
import domen.Oprema;
import domen.Zaposleni;
import domen.Rezervacija;
import java.util.List;
import operacija.klijenti.IzmeniKlijentaOperacija;
import operacija.klijenti.KreirajKlijentaOperacija;
import operacija.klijenti.ObrisiKlijentaOperacija;
import operacija.klijenti.PretraziKlijenteOperacija;
import operacija.klijenti.UcitajKlijenteOperacija;
import operacija.login.LoginOperacija;
import operacija.oprema.IzmeniOpremuOperacija;
import operacija.oprema.KreirajOpremuOperacija;
import operacija.oprema.PretraziOpremuOperacija;
import operacija.oprema.UcitajOpremuOperacija;
import operacija.rezervacije.KreirajRezervacijuOperacija;
import operacija.rezervacije.ObrisiRezervacijuOperacija;
import operacija.rezervacije.PretraziRezervacijeOperacija;
import operacija.rezervacije.UcitajRezervacijeOperacija;

/**
 *
 * @author djordje
 */
public class Controller {
    private static Controller instance;
    
    public List<Oprema> ucitanaOprema;

    public List<Oprema> getUcitanaOprema() {
        return ucitanaOprema;
    }

    public void setUcitanaOprema(List<Oprema> ucitanaOprema) {
        this.ucitanaOprema = ucitanaOprema;
    }
    
    private Controller() {
        
    }
    
    public static Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        
        return instance;
    }
    
    public Zaposleni login(Zaposleni z) throws Exception {
        LoginOperacija operacija = new LoginOperacija();
        operacija.izvrsi(z, null);
        return operacija.getZaposleni();
    }

    public List<Klijent> ucitajKlijente() throws Exception {
        UcitajKlijenteOperacija operacija = new UcitajKlijenteOperacija();
        operacija.izvrsi(null, null);
        return operacija.getKlijenti();
    }

    public void obrisiKijenta(Klijent k) throws Exception {
        ObrisiKlijentaOperacija operacija = new ObrisiKlijentaOperacija();
        operacija.izvrsi(k, null);
    }

    public void kreirajKlijenta(Klijent k) throws Exception {
        KreirajKlijentaOperacija operacija = new KreirajKlijentaOperacija();
        operacija.izvrsi(k, null);
    }

    public void izmeniKlijenta(Klijent k1) throws Exception {
        IzmeniKlijentaOperacija operacija = new IzmeniKlijentaOperacija();
        operacija.izvrsi(k1, null);
    }

    public List<Oprema> ucitajOpremu() throws Exception {
        UcitajOpremuOperacija operacija = new UcitajOpremuOperacija();
        operacija.izvrsi(null, null);
        return operacija.getOprema();
    }

    public void kreirajOpremu(Oprema o) throws Exception {
        KreirajOpremuOperacija operacija = new KreirajOpremuOperacija();
        operacija.izvrsi(o, null);
    }

    public void izmeniOpremu(Oprema o1) throws Exception {
        IzmeniOpremuOperacija operacija = new IzmeniOpremuOperacija();
        operacija.izvrsi(o1, null);
    }

    public List<Rezervacija> ucitajRezervacije() throws Exception {
        UcitajRezervacijeOperacija operacija = new UcitajRezervacijeOperacija();
        operacija.izvrsi(null, null);
        System.out.println("Kontroller provera "+operacija.getRezervacije()); 
        return operacija.getRezervacije();
    }

    public void kreirajRezervaciju(Rezervacija r) throws Exception {
        KreirajRezervacijuOperacija operacija = new KreirajRezervacijuOperacija();
        operacija.izvrsi(r, null);
    }

    public void obrisiRezervaciju(Rezervacija r1) throws Exception {
        ObrisiRezervacijuOperacija operacija = new ObrisiRezervacijuOperacija();
        operacija.izvrsi(r1, null);
    }

    public List<Klijent> pronadjiKlijente(Klijent k2) throws Exception {
        PretraziKlijenteOperacija operacija = new PretraziKlijenteOperacija();
        operacija.izvrsi(k2, null);
        return operacija.getKlijenti();
    }

    public List<Oprema> pronadjiOpremu(Oprema o2) throws Exception {
        PretraziOpremuOperacija operacija = new PretraziOpremuOperacija();
        operacija.izvrsi(o2, null);
        return operacija.getOprema();
    }

    public List<Rezervacija> pretraziRezervacije(Rezervacija r1) throws Exception {
        PretraziRezervacijeOperacija operacija = new PretraziRezervacijeOperacija();
        operacija.izvrsi(r1, null);
        return operacija.getLista();
    }
}
