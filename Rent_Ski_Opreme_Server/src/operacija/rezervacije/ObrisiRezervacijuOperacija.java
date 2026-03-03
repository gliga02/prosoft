/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.rezervacije;

import domen.Rezervacija;
import java.util.Date;
import operacija.ApstraktnaGenerickaAplikacija;

/**
 *
 * @author djordje
 */
public class ObrisiRezervacijuOperacija extends ApstraktnaGenerickaAplikacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
         if (param == null || !(param instanceof Rezervacija)) {
            throw new Exception("Nevalidan objekat.");
        }

        Rezervacija r = (Rezervacija) param;


        if (r.getKlijent() == null) {
            throw new Exception("Klijent mora biti selektovan.");
        }


        if (r.getZaposleni() == null) {
            throw new Exception("Zaposleni mora biti selektovan.");
        }


        if (r.getDatum() == null) {
            throw new Exception("Datum ne sme biti null.");
        }
        Date danasnjiDatum = new Date();
        if (r.getDatum().before(danasnjiDatum)) {
            throw new Exception("Datum ne sme biti u proslosti.");
        }


        if (r.getUkupnaCena() <= 0) {
            throw new Exception("Ukupna cena mora biti veca od 0.");
        }


        if (r.getOpis() == null || r.getOpis().isEmpty()) {
            throw new Exception("Opis ne sme biti prazan ili null.");
        }
        if (r.getOpis().length() > 50) {
            throw new Exception("Opis ne sme biti duzi od 50 karaktera.");
        }


        if (r.getBrojSati() <= 0) {
            throw new Exception("Broj sati ne sme biti manji od 0.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.delete((Rezervacija) param);
    }
    
}
