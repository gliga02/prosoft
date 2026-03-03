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
public class Zaposleni implements ApstraktniDomenskiObjekat, Serializable{
    private long sifraZaposlenog;
    private String ime;
    private String prezime;
    private String username;
    private String password;

    public Zaposleni() {
    }

    public Zaposleni(long sifraZaposlenog, String ime, String prezime, String username, String password) {
        this.sifraZaposlenog = sifraZaposlenog;
        this.ime = ime;
        this.prezime = prezime;
        this.username = username;
        this.password = password;
    }

    public long getSifraZaposlenog() {
        return sifraZaposlenog;
    }

    public void setSifraZaposlenog(long sifraZaposlenog) {
        this.sifraZaposlenog = sifraZaposlenog;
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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
         if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Zaposleni that = (Zaposleni) obj;
        return Objects.equals(username, that.username);  // Upoređivanje samo po korisničkom imenu
    }

    @Override
    public String vratiNazivTabele() {
        return "zaposleni";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            long sifra = rs.getLong("zaposleni.sifraZaposlenog");
            String ime = rs.getString("zaposleni.ime");
            String prezime = rs.getString("zaposleni.prezime");
            String username = rs.getString("zaposleni.username");
            String password = rs.getString("zaposleni.password");
            
            Zaposleni z = new Zaposleni(sifra, ime, prezime, username, password);
            lista.add(z);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ime, prezime, username, password";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + ime + "', '" + prezime + "', '" + username + "', '" + password + "'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "sifraZaposlenog=" + sifraZaposlenog;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (rs.next()) {
            long sifra = rs.getLong("sifraZaposlenog");
            String ime = rs.getString("ime");
            String prezime = rs.getString("prezime");
            String username = rs.getString("username");
            String password = rs.getString("password");
            
            return new Zaposleni(sifra, ime, prezime, username, password);
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "ime='" + ime + "', prezime='" + prezime + "', username='" + username + "', password='" + password + "'";
    }

    @Override
    public String vratiKoloneZaJoin() {
        return "zaposleni.sifraZaposlenog, zaposleni.ime, zaposleni.prezime, zaposleni.username, zaposleni.password";
    }

    @Override
    public String vratiNazivTabeleZaJoin() {
        return "zaposleni";
    }

    @Override
    public String vratiUslovZaPretragu() {
        return "sifraZaposlenog = " + sifraZaposlenog;
    }
    
}
