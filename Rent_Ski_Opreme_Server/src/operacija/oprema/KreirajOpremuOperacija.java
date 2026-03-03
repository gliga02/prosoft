/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.oprema;

import domen.Oprema;
import operacija.ApstraktnaGenerickaAplikacija;

/**
 *
 * @author djordje
 */
public class KreirajOpremuOperacija extends ApstraktnaGenerickaAplikacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
         if (param == null || !(param instanceof Oprema)) {
            throw new Exception("Sistem ne može da učita opremu.");
        }

        Oprema oprema = (Oprema) param;

        if (oprema.getNaziv() == null || !oprema.getNaziv().matches("[a-zA-Z0-9\s]+")) {
            throw new Exception("Naziv opreme može da sadrži samo slova i brojeve.");
        }

        if (oprema.getNaziv().length() > 50) {
            throw new Exception("Naziv opreme ne sme imati više od 50 karaktera.");
        }

        if (oprema.getCena() <= 0) {
            throw new Exception("Cena mora biti veća od nule.");
        }

        if (oprema.getTipOpreme() == null) {
            throw new Exception("Tip opreme nije definisan.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        System.out.println("Izvršavanje operacije kreiranja opreme...");
        broker.add((Oprema) param);
    }
    
}
