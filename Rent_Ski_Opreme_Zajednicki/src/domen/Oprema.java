/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author djordje
 */
public class Oprema implements ApstraktniDomenskiObjekat, Serializable{
    private long sifraOpreme;
    private String naziv;
    private double cena;
    private TipOpreme tipOpreme;

    public Oprema() {
    }

    public Oprema(long sifraOpreme, String naziv, double cena, TipOpreme tipOpreme) {
        this.sifraOpreme = sifraOpreme;
        this.naziv = naziv;
        this.cena = cena;
        this.tipOpreme = tipOpreme;
    }

    public long getSifraOpreme() {
        return sifraOpreme;
    }

    public void setSifraOpreme(long sifraOpreme) {
        this.sifraOpreme = sifraOpreme;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    

    public TipOpreme getTipOpreme() {
        return tipOpreme;
    }

    public void setTipOpreme(TipOpreme tipOpreme) {
        this.tipOpreme = tipOpreme;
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
        final Oprema other = (Oprema) obj;
        return this.sifraOpreme == other.sifraOpreme;
    }

    @Override
    public String vratiNazivTabele() {
         return "oprema";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            long sifra = rs.getLong("sifraOpreme");
            String naziv = rs.getString("naziv");
            double cena = rs.getDouble("cena");

            long sifraTipa = rs.getLong("sifraTipa");
            String nazivTipa = rs.getString("nazivTipa");
            TipOpreme tip = new TipOpreme(sifraTipa, nazivTipa);

            Oprema oprema = new Oprema(sifra, naziv, cena, tip);
            lista.add(oprema);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "naziv, cena, sifraTipa";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + naziv  + "', " + cena + ", " + tipOpreme.getSifraTipa();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "sifraOpreme=" + sifraOpreme;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (rs.next()) {
            long sifra = rs.getLong("sifraOpreme");
            String naziv = rs.getString("naziv");
            double cena = rs.getDouble("cena");
            long sifraTipa = rs.getLong("sifraTipa");
            String nazivTipa = rs.getString("nazivTipa");
            TipOpreme tip = new TipOpreme(sifraTipa, nazivTipa);
            return new Oprema(sifra, naziv, cena, tip);
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "naziv='" + naziv + "', cena=" + cena +  ", oprema.sifraTipa=" + tipOpreme.getSifraTipa();
    }

    @Override
    public String vratiKoloneZaJoin() {
        return "oprema.sifraOpreme, oprema.naziv, oprema.cena, oprema.sifraTipa, tipopreme.sifraTipa, tipopreme.nazivTipa";
    }

    @Override
    public String vratiNazivTabeleZaJoin() {
        return "JOIN tipopreme ON oprema.sifraTipa = tipopreme.sifraTipa";
    }

    @Override
    public String vratiUslovZaPretragu() {
        StringBuilder uslov = new StringBuilder();
        boolean imaPrethodnihUslova = false;  // оvo je za pravilno dodavanje AND izmedju uslova

        if (naziv != null && !naziv.isEmpty()) {
            uslov.append("oprema.naziv = '").append(naziv).append("' ");
            imaPrethodnihUslova = true;
        }

        if (cena > 0) { 
            if (imaPrethodnihUslova) {
                uslov.append("AND ");  // dodaj AND ako već postoji neki uslov
            }
            uslov.append("oprema.cena = ").append(cena).append(" ");
            imaPrethodnihUslova = true;
        }

        if (tipOpreme != null && tipOpreme.getSifraTipa() > 0) { 
            if (imaPrethodnihUslova) {
                uslov.append("AND ");
            }
            uslov.append("oprema.sifratipa = ").append(tipOpreme.getSifraTipa()).append(" ");
            imaPrethodnihUslova = true;
        }

        
        if (uslov.length() == 0) {
            return null;  
        }

        return uslov.toString();
    }
    
}
