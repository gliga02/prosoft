/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.rezervacije;

import domen.Rezervacija;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import operacija.ApstraktnaGenerickaAplikacija;

/**
 *
 * @author djordje
 */
public class UcitajRezervacijeOperacija extends ApstraktnaGenerickaAplikacija{

    List<Rezervacija> rezervacije;

    public List<Rezervacija> getRezervacije() {
        return rezervacije;
    }
    
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        rezervacije=broker.getAllWithJoin(new Rezervacija(), "");
        
        Map<Long, Rezervacija> mapaRezervacija = new HashMap<>();

    for (Rezervacija r : rezervacije) {
        if (mapaRezervacija.containsKey(r.getSifraRezervacije())) {

            Rezervacija postojeca = mapaRezervacija.get(r.getSifraRezervacije());
            postojeca.getStavkeRezervacije().addAll(r.getStavkeRezervacije());
        } else {

            mapaRezervacija.put(r.getSifraRezervacije(), r);
        }
    }


    rezervacije = new ArrayList<>(mapaRezervacija.values());

    // Za Debugg
    for (Rezervacija r : rezervacije) {
        System.out.println("Rezervacija: " + r.getSifraRezervacije() + 
                           " | Klijent: " + r.getKlijent().getIme() + " " + r.getKlijent().getPrezime() +
                           " | Zaposleni: " + r.getZaposleni().getIme() + " " + r.getZaposleni().getPrezime() +
                           " | Oprema: " + r.getStavkeRezervacije().stream()
                                          .map(stavka -> stavka.getOprema().getNaziv())
                                          .reduce((a, b) -> a + ", " + b).orElse("Nema opreme"));
    }
    }
    
}
