/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author djordje
 */
public class Rezervacija implements ApstraktniDomenskiObjekat, Serializable{
    private long sifraRezervacije;
    private Date datum;
    private double ukupnaCena;
    private String opis;
    private int brojSati;
    private Zaposleni zaposleni;
    private Klijent klijent;
    private List<StavkaRezervacije> stavkeRezervacije;

    public Rezervacija() {
    }

    public Rezervacija(long sifraRezervacije, Date datum, double ukupnaCena, String opis, 
            int brojSati, Zaposleni zaposleni, Klijent klijent) {
        this.sifraRezervacije = sifraRezervacije;
        this.datum = datum;
        this.ukupnaCena = ukupnaCena;
        this.opis = opis;
        this.brojSati = brojSati;
        this.zaposleni = zaposleni;
        this.klijent = klijent;
        this.stavkeRezervacije = new ArrayList<>();
    }

    public long getSifraRezervacije() {
        return sifraRezervacije;
    }

    public void setSifraRezervacije(long sifraRezervacije) {
        this.sifraRezervacije = sifraRezervacije;
    }

    public Date getDatum() {
        return datum;
    }

    public void setDatum(Date datum) {
        this.datum = datum;
    }

    public double getUkupnaCena() {
        return ukupnaCena;
    }

    public void setUkupnaCena(double ukupnaCena) {
        this.ukupnaCena = ukupnaCena;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public int getBrojSati() {
        return brojSati;
    }

    public void setBrojSati(int brojSati) {
        this.brojSati = brojSati;
    }

    public Zaposleni getZaposleni() {
        return zaposleni;
    }

    public void setZaposleni(Zaposleni zaposleni) {
        this.zaposleni = zaposleni;
    }

    public Klijent getKlijent() {
        return klijent;
    }

    public void setKlijent(Klijent klijent) {
        this.klijent = klijent;
    }

    public List<StavkaRezervacije> getStavkeRezervacije() {
        return stavkeRezervacije;
    }

    public void setStavkeRezervacije(List<StavkaRezervacije> stavkeRezervacije) {
        this.stavkeRezervacije = stavkeRezervacije;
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
        final Rezervacija other = (Rezervacija) obj;
        if (this.sifraRezervacije != other.sifraRezervacije) {
            return false;
        }
        if (Double.doubleToLongBits(this.ukupnaCena) != Double.doubleToLongBits(other.ukupnaCena)) {
            return false;
        }
        if (!Objects.equals(this.opis, other.opis)) {
            return false;
        }
        if (this.brojSati != other.brojSati) {
            return false;
        }
        if (!Objects.equals(this.zaposleni, other.zaposleni)) {
            return false;
        }
        if (!Objects.equals(this.klijent, other.klijent)) {
            return false;
        }
        if (!Objects.equals(this.datum, other.datum)) {
            return false;
        }
        return Objects.equals(this.stavkeRezervacije, other.stavkeRezervacije);
    }

    @Override
    public String vratiNazivTabele() {
        return "rezervacija";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            long sifra = rs.getLong("sifraRezervacije");
            Date datum = rs.getDate("datum");
            double ukupnaCena = rs.getDouble("ukupnaCena");
            String opis = rs.getString("opis");
            int brojSati = rs.getInt("brojSati");
            

            long sifraZaposlenog = rs.getLong("sifraZaposlenog");
            long sifraKlijenta = rs.getLong("sifraKlijenta");
            long sifraOpreme = rs.getLong("sifraOpreme");
            
            Zaposleni zaposleni = new Zaposleni();
            zaposleni.setSifraZaposlenog(sifraZaposlenog);
            zaposleni.setIme(rs.getString("zaposleni.ime"));
            zaposleni.setPrezime(rs.getString("zaposleni.prezime"));
            
            Klijent klijent = new Klijent();
            klijent.setSifraKlijenta(sifraKlijenta);
            klijent.setIme(rs.getString("klijent.ime"));
            klijent.setPrezime(rs.getString("klijent.prezime"));
            
            Oprema oprema = new Oprema();
            oprema.setSifraOpreme(sifraOpreme);
            oprema.setNaziv(rs.getString("naziv"));
            
            Rezervacija rezervacija = new Rezervacija(sifra, datum, ukupnaCena, opis, brojSati, zaposleni, klijent);
            
            StavkaRezervacije stavka = new StavkaRezervacije();
            stavka.setOprema(oprema);
            stavka.setCena(rs.getDouble("cena"));
            rezervacija.getStavkeRezervacije().add(stavka);
            
            lista.add(rezervacija);
            
            
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "datum, ukupnaCena, opis, brojSati, sifraZaposlenog, sifraKlijenta";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        double ukupnaCena = stavkeRezervacije.stream().mapToDouble(StavkaRezervacije::getCena).sum();
        System.out.println("UKUPNA CENA JE:" + ukupnaCena);

           return "'" + datum + "', " +
                  ukupnaCena + ", '" +
                  opis + "', " +
                  brojSati + ", " +
                  zaposleni.getSifraZaposlenog() + ", " +
                  klijent.getSifraKlijenta();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "sifraRezervacije=" + sifraRezervacije;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (rs.next()) {
            long sifra = rs.getLong("sifraRezervacije"); // Prilagoditi naziv kolone u zavisnosti od klase
            Date datum = rs.getDate("datum"); // Ako klasa sadrži datum
            double ukupnaCena = rs.getDouble("ukupnaCena"); // Ako klasa sadrži cenu
            String opis = rs.getString("opis"); // Ako klasa sadrži opis
            int brojSati = rs.getInt("brojSati"); // Ako postoji int vrednost

            long sifraZaposlenog = rs.getLong("sifraZaposlenog"); // Ako se referencira zaposleni
            long sifraKlijenta = rs.getLong("sifraKlijenta"); // Ako se referencira klijent

            Zaposleni zaposleni = new Zaposleni(sifraZaposlenog, "", "", "", "");
            Klijent klijent = new Klijent(sifraKlijenta, "", "", "");

            return new Rezervacija(sifra, datum, ukupnaCena, opis, brojSati, zaposleni, klijent);
        }
            return null;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "datum='" + datum + "', ukupnaCena=" + ukupnaCena + ", opis='" + opis + "', brojSati=" + brojSati + ", sifraZaposlenog=" + zaposleni.getSifraZaposlenog() + ", sifraKlijenta=" + klijent.getSifraKlijenta();
    }

    @Override
    public String vratiKoloneZaJoin() {
        return "rezervacija.sifraRezervacije, rezervacija.datum, rezervacija.ukupnaCena, rezervacija.opis, rezervacija.brojSati, "
                + "klijent.sifraKlijenta, klijent.ime, klijent.prezime, klijent.telefon, "
                + "zaposleni.sifraZaposlenog, zaposleni.ime, zaposleni.prezime, zaposleni.username, zaposleni.password, "
                + "oprema.sifraOpreme, oprema.naziv, oprema.cena, "
                + "tipopreme.sifraTipa, tipopreme.nazivTipa, "
                + "stavkaRezervacije.sifraStavke, stavkaRezervacije.cena";
    }

    @Override
    public String vratiNazivTabeleZaJoin() {
        return "rezervacija "
                + "JOIN klijent ON rezervacija.sifraKlijenta = klijent.sifraKlijenta "
                + "JOIN zaposleni ON rezervacija.sifraZaposlenog = zaposleni.sifraZaposlenog "
                + "JOIN stavkaRezervacije ON rezervacija.sifraRezervacije = stavkaRezervacije.sifraRezervacije "
                + "JOIN oprema ON stavkaRezervacije.sifraOpreme = oprema.sifraOpreme "
                + "JOIN tipopreme ON oprema.sifratipa = tipopreme.sifratipa";
    }

    @Override
    public String vratiUslovZaPretragu() {
        if (this.klijent != null && this.klijent.getSifraKlijenta() != 0) {
            return "klijent.sifraKlijenta = " + this.klijent.getSifraKlijenta();
        }
        return null;
    }
    
    public LocalTime getVremeRezervacije() {
        int min = Math.max(0, brojSati);         // brojSati = minute od ponoći
        return LocalTime.of(min / 60, min % 60);
    }

    public void setVremeRezervacije(LocalTime t) {
        if (t == null) { 
            this.brojSati = 0; 
            return; 
        }
        this.brojSati = t.getHour() * 60 + t.getMinute();
    }
}
