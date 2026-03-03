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
public class PretraziRezervacijeOperacija extends ApstraktnaGenerickaAplikacija{

    List<Rezervacija> lista;

    public List<Rezervacija> getLista() {
        return lista;
    }
    
    
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        if (param instanceof Rezervacija) {
            Rezervacija r = (Rezervacija) param;
            lista = (List<Rezervacija>) broker.getAllWithJoin(r, r.vratiUslovZaPretragu());
            
            Map<Long, Rezervacija> mapaRezervacija = new HashMap<>();

        for (Rezervacija re : lista) {
            if (mapaRezervacija.containsKey(re.getSifraRezervacije())) {
                // Ako rezervacija već postoji, dodaj opremu u nju
                Rezervacija postojeca = mapaRezervacija.get(re.getSifraRezervacije());
                postojeca.getStavkeRezervacije().addAll(re.getStavkeRezervacije());
            } else {
                // Ako rezervacija ne postoji, dodaj je u mapu
                mapaRezervacija.put(re.getSifraRezervacije(), re);
            }
        }

        // Pretvaramo mapu u listu i čuvamo samo jedinstvene rezervacije
        lista = new ArrayList<>(mapaRezervacija.values());
        } else {
            throw new Exception("Pogrešan parametar, očekivan je objekat klase Rezervacija.");
        }
    }
    
}
