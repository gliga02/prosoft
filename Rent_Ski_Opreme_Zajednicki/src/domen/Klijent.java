/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author djordje
 */
public class Klijent implements ApstraktniDomenskiObjekat, Serializable{
    private long sifraKlijenta;
    private String ime;
    private String prezime;
    private String telefon;

    public Klijent() {
    }

    public Klijent(long sifraKlijenta, String ime, String prezime, String telefon) {
        this.sifraKlijenta = sifraKlijenta;
        this.ime = ime;
        this.prezime = prezime;
        this.telefon = telefon;
    }

    public long getSifraKlijenta() {
        return sifraKlijenta;
    }

    public void setSifraKlijenta(long sifraKlijenta) {
        this.sifraKlijenta = sifraKlijenta;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    @Override
    public int hashCode() {
        int hash = 7;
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
        final Klijent other = (Klijent) obj;
        if (this.sifraKlijenta != other.sifraKlijenta) {
            return false;
        }
        if (!Objects.equals(this.ime, other.ime)) {
            return false;
        }
        return Objects.equals(this.prezime, other.prezime);
    }

    @Override
    public String vratiNazivTabele() {
        return "klijent";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            long sifra = rs.getLong("klijent.sifraKlijenta");
            String ime = rs.getString("klijent.ime");
            String prezime = rs.getString("klijent.prezime");
            String telefon = rs.getString("klijent.telefon");
            
            Klijent k = new Klijent(sifra, ime, prezime, telefon);
            lista.add(k);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ime, prezime, telefon";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + ime + "', '" + prezime + "', '" + telefon + "'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        String primarniKljuc = "klijent.sifraKlijenta=" + sifraKlijenta;
        System.out.println("SQL WHERE clause: " + primarniKljuc); // Debug ispis
        return primarniKljuc;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (rs.next()) {
            long sifra = rs.getLong("sifraKlijenta");
            String ime = rs.getString("ime");
            String prezime = rs.getString("prezime");
            String telefon = rs.getString("telefon");
            return new Klijent(sifra, ime, prezime, telefon);
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
         return "ime='" + ime + "', prezime='" + prezime + "', telefon='" + telefon + "'";
    }

    @Override
    public String vratiKoloneZaJoin() {
        return "klijent.sifraKlijenta, klijent.ime, klijent.prezime, klijent.telefon";
    }

    @Override
    public String vratiNazivTabeleZaJoin() {
        return "klijent";
    }

    @Override
    public String vratiUslovZaPretragu() {
         StringBuilder uslov = new StringBuilder();
    
    if (ime != null && !ime.isEmpty()) {
        uslov.append("ime = '").append(ime).append("' ");
    }
    
    if (prezime != null && !prezime.isEmpty()) {
        if (uslov.length() > 0) {
            uslov.append("AND ");
        }
        uslov.append("prezime = '").append(prezime).append("' ");
    }
    
    if (telefon != null && !telefon.isEmpty()) {
        if (uslov.length() > 0) {
            uslov.append("AND ");
        }
        uslov.append("telefon = '").append(telefon).append("' ");
    }
    
        return uslov.toString();
    }
    
    
}
