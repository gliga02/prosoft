/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.klijenti;

import domen.Klijent;
import java.util.List;
import operacija.ApstraktnaGenerickaAplikacija;

/**
 *
 * @author djordje
 */
public class PretraziKlijenteOperacija extends ApstraktnaGenerickaAplikacija{
    List<Klijent> klijenti;
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Klijent)) {
            throw new Exception("Nevalidan objekat.");
        }

        Klijent k = (Klijent) param;

        
        if ((k.getIme() == null || k.getIme().isEmpty())
                && (k.getPrezime() == null || k.getPrezime().isEmpty())
                && (k.getTelefon() == null || k.getTelefon().isEmpty())) {
            throw new Exception("Morate uneti bar jedan kriterijum za pretragu.");
        }

        
        if (k.getIme() != null && !k.getIme().isEmpty()) {
            if (k.getIme().length() > 50) {
                throw new Exception("Ime ne sme biti duze od 50 karaktera.");
            }
            if (!k.getIme().matches("[a-zA-Z]+")) {
                throw new Exception("Ime moze sadržati samo slova.");
            }
        }

       
        if (k.getPrezime() != null && !k.getPrezime().isEmpty()) {
            if (k.getPrezime().length() > 50) {
                throw new Exception("Prezime ne sme biti duze od 50 karaktera.");
            }
            if (!k.getPrezime().matches("[a-zA-Z]+")) {
                throw new Exception("Prezime moze sadrzati samo slova.");
            }
        }

       
        if (k.getTelefon() != null && !k.getTelefon().isEmpty()) {
            if (!k.getTelefon().matches("[0-9]+")) {
                throw new Exception("Telefon moze sadrzati samo brojeve.");
            }
            if (k.getTelefon().length() > 50) {
                throw new Exception("Telefon ne sme biti duzi od 50 karaktera.");
            }
            if (k.getTelefon().length() < 9) {
                throw new Exception("Telefon mora imati bar 9 karaktera.");
            }
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        if (param instanceof Klijent) {
            Klijent klijent = (Klijent) param;

        
            klijenti = (List<Klijent>) broker.getAll(klijent, klijent.vratiUslovZaPretragu());
        } 
        else {
            throw new Exception("Pogresan parametar, ocekivan objekat klase Klijent.");
        }
    }

    public List<Klijent> getKlijenti() {
        return klijenti;
    }
    
    
    
}
