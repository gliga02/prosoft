/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.login;

import domen.Zaposleni;
import java.util.List;
import operacija.ApstraktnaGenerickaAplikacija;

/**
 *
 * @author djordje
 */
public class LoginOperacija extends ApstraktnaGenerickaAplikacija{

    Zaposleni zaposleni;

    public Zaposleni getZaposleni() {
        return zaposleni;
    }

    public void setZaposleni(Zaposleni zaposleni) {
        this.zaposleni = zaposleni;
    }
    
    
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Zaposleni)) {
            throw new Exception("Sistem ne može da pronađe nalog.");
        }

        Zaposleni zaposleni = (Zaposleni) param;

        if (zaposleni.getUsername() == null || zaposleni.getUsername().isEmpty()) {
            throw new Exception("Korisničko ime ne sme biti prazno.");
        }

        if (zaposleni.getPassword() == null || zaposleni.getPassword().isEmpty()) {
            throw new Exception("Lozinka ne sme biti prazna.");
        }

        if (zaposleni.getUsername().length() > 50) {
            throw new Exception("Korisničko ime ne sme imati više od 50 karaktera.");
        }

        if (zaposleni.getPassword().length() > 50) {
            throw new Exception("Lozinka ne sme imati više od 50 karaktera.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        Zaposleni ulazniZaposleni = (Zaposleni) param;
        List<Zaposleni> sviZaposleni = broker.getAll((Zaposleni) param, null);
        System.out.println("Klasa Login operacija svi zaposleni: " + sviZaposleni);
        for (Zaposleni z : sviZaposleni) {
            if (z.getUsername().equals(ulazniZaposleni.getUsername()) && z.getPassword().equals(ulazniZaposleni.getPassword())) {
                zaposleni = z;
                return;
            }
        }
        zaposleni = null;
    }
    
}
