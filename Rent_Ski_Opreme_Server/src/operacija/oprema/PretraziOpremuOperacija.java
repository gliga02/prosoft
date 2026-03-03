/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.oprema;

import domen.Oprema;
import java.util.List;
import operacija.ApstraktnaGenerickaAplikacija;

/**
 *
 * @author djordje
 */
public class PretraziOpremuOperacija extends ApstraktnaGenerickaAplikacija{

    List<Oprema> oprema;

    public List<Oprema> getOprema() {
        return oprema;
    }
    
    
    
    @Override
    protected void preduslovi(Object param) throws Exception {
         if (param == null || !(param instanceof Oprema)) {
            throw new Exception("Nevalidan objekat.");
        }

        Oprema o = (Oprema) param;

        if ((o.getNaziv() == null || o.getNaziv().isEmpty()) && o.getCena() <= 0 && o.getTipOpreme() == null) {
            throw new Exception("Morate uneti bar jedan kriterijum za pretragu.");
        }

        if (o.getNaziv() != null && !o.getNaziv().isEmpty()) {
            if (o.getNaziv().length() > 50) {
                throw new Exception("Naziv opreme ne sme biti duži od 50 karaktera.");
            }
            if (!o.getNaziv().matches("[a-zA-Z0-9 ]+")) {  
                throw new Exception("Naziv opreme može sadržati samo slova i brojeve.");
            }
        }

        if (o.getCena() < 0) {
            throw new Exception("Cena opreme mora biti broj veći od 0.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        if (param instanceof Oprema) {
            Oprema o = (Oprema) param;
            
            oprema = (List<Oprema>) broker.getAllWithJoin(o, o.vratiUslovZaPretragu());
            System.out.println("Uslov za pretragu: " + o.vratiUslovZaPretragu());
            System.out.println("Naziv opreme: " + o.getNaziv());
            System.out.println("Cena: " + o.getCena());
            System.out.println("Tip opreme: " + (o.getTipOpreme() != null ? o.getTipOpreme().getSifraTipa() : "NULL"));
        } else {
            throw new Exception("Pogrešan parametar, očekivan je objekat klase Oprema.");
        }
    }
    
}
