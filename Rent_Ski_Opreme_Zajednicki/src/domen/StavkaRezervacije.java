/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author djordje
 */
public class StavkaRezervacije implements ApstraktniDomenskiObjekat, Serializable{
    private long sifraStavke;
    private Rezervacija rezervacija;
    private Oprema oprema;
    private double cena;

    public StavkaRezervacije() {
    }

    public StavkaRezervacije(long sifraStavke, Rezervacija rezervacija, Oprema oprema, double cena) {
        this.sifraStavke = sifraStavke;
        this.rezervacija = rezervacija;
        this.oprema = oprema;
        this.cena = cena;
    }

    public long getSifraStavke() {
        return sifraStavke;
    }

    public void setSifraStavke(long sifraStavke) {
        this.sifraStavke = sifraStavke;
    }

    public Rezervacija getRezervacija() {
        return rezervacija;
    }

    public void setRezervacija(Rezervacija rezervacija) {
        this.rezervacija = rezervacija;
    }

    public Oprema getOprema() {
        return oprema;
    }

    public void setOprema(Oprema oprema) {
        this.oprema = oprema;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final StavkaRezervacije other = (StavkaRezervacije) obj;
        if (this.sifraStavke != other.sifraStavke) {
            return false;
        }
        if (Double.doubleToLongBits(this.cena) != Double.doubleToLongBits(other.cena)) {
            return false;
        }
        if (!Objects.equals(this.rezervacija, other.rezervacija)) {
            return false;
        }
        return Objects.equals(this.oprema, other.oprema);
    }

    @Override
    public String vratiNazivTabele() {
        return "stavkarezervacije";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> listaStavki = new ArrayList<>();

        while (rs.next()) {

            long sifraStavke = rs.getLong("sifraStavke");
            long sifraRezervacije = rs.getLong("sifraRezervacije");
            long sifraUsluge = rs.getLong("sifraUsluge");
            double cena = rs.getDouble("cena");

            long sifraKlijenta = rs.getLong("sifraKlijenta");
            String imeKlijenta = rs.getString("ime");
            String prezimeKlijenta = rs.getString("prezime");
            String telefonKlijenta = rs.getString("telefon");

            long sifraZaposlenog = rs.getLong("sifraZaposlenog");
            String imeZaposlenog = rs.getString("imeZaposlenog");
            String prezimeZaposlenog = rs.getString("prezimeZaposlenog");
            String usernameZaposlenog = rs.getString("username");
            String passwordZaposlenog = rs.getString("password");

            Date datum = rs.getDate("datum");
            double ukupnaCena = rs.getDouble("ukupnaCena");
            String opis = rs.getString("opis");
            int brojSati = rs.getInt("brojSati");

            Klijent klijent = new Klijent(sifraKlijenta, imeKlijenta, prezimeKlijenta, telefonKlijenta);
            Zaposleni zaposleni = new Zaposleni(sifraZaposlenog, imeZaposlenog, prezimeZaposlenog, usernameZaposlenog, passwordZaposlenog);

            Rezervacija rezervacija = new Rezervacija(sifraRezervacije,datum, ukupnaCena, opis, brojSati, zaposleni, klijent);

            String nazivUsluge = rs.getString("nazivUsluge");
            double cenaUsluge = rs.getDouble("cenaUsluge");
            long sifraTipaUsluge = rs.getLong("sifraTipaUsluge");
            String nazivTipaOpreme = rs.getString("nazivTipaOpreme");

            TipOpreme tipOpreme = new TipOpreme(sifraTipaUsluge, nazivTipaOpreme);

            Oprema oprema = new Oprema(sifraUsluge, nazivUsluge, cenaUsluge, tipOpreme);

            StavkaRezervacije stavka = new StavkaRezervacije(sifraStavke, rezervacija, oprema, cena);

            listaStavki.add(stavka);
        }

        return listaStavki;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "sifraRezervacije, sifraOpreme, cena";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return rezervacija.getSifraRezervacije() + ", " + oprema.getSifraOpreme() + ", " + cena;
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "sifraStavke=" + sifraStavke;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (rs.next()) {
            long sifra = rs.getLong("sifraStavke");
            double cena = rs.getDouble("cena");
            long sifraRezervacije = rs.getLong("sifraRezervacije");
            long sifraOpreme = rs.getLong("sifraOpreme");
            Rezervacija rezervacija = new Rezervacija(sifraRezervacije, null, 0, "", 0, null, null);
            Oprema oprema = new Oprema(sifraOpreme, "", 0, null);
            return new StavkaRezervacije(sifra, rezervacija, oprema, cena);
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
       return "sifraRezervacije=" + rezervacija.getSifraRezervacije() + ", sifraOpreme=" + oprema.getSifraOpreme() + ", cena=" + cena;
    }

    @Override
    public String vratiKoloneZaJoin() {
        return "stavkarezervacije.sifraStavke, stavkarezervacije.sifraRezervacije, stavkarezervacije.sifraOpreme, stavkarezervacije.cena";
    }

    @Override
    public String vratiNazivTabeleZaJoin() {
        return "stavkarezervacije";
    }

    @Override
    public String vratiUslovZaPretragu() {
        return "sifraStavke = " + sifraStavke;
    }
    
    
}
