/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.rezervacije;

import domen.ApstraktniDomenskiObjekat;
import domen.Rezervacija;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import operacija.ApstraktnaGenerickaAplikacija;

/**
 *
 * @author djordje
 */
public class KreirajRezervacijuOperacija extends ApstraktnaGenerickaAplikacija{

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


        if (r.getBrojSati()<= 0) {
            throw new Exception("Broj sati ne sme biti manji od nule.");
        }

    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        System.out.println("Izvrsavanje operacije kreiranja rezervacije i stavki...");       
        Rezervacija rezervacija = (Rezervacija) param;    
        List<ApstraktniDomenskiObjekat> listaStavki = new ArrayList<>(rezervacija.getStavkeRezervacije());
        broker.addComplex(rezervacija, listaStavki);
    }
    
}
