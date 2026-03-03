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
public class TipOpreme implements ApstraktniDomenskiObjekat, Serializable {
    private long sifraTipa;
    private String nazivTipa;

    public TipOpreme() {
    }

    public TipOpreme(long sifraTipa, String nazivTipa) {
        this.sifraTipa = sifraTipa;
        this.nazivTipa = nazivTipa;
    }

    public long getSifraTipa() {
        return sifraTipa;
    }

    public void setSifraTipa(long sifraTipa) {
        this.sifraTipa = sifraTipa;
    }

    public String getNaziv() {
        return nazivTipa;
    }

    public void setNaziv(String nazivTipa) {
        this.nazivTipa = nazivTipa;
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
        final TipOpreme other = (TipOpreme) obj;
        return this.sifraTipa == other.sifraTipa;
    }

    @Override
    public String vratiNazivTabele() {
        return "tipopreme";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            long sifra = rs.getLong("sifraTipa");
            String nazivTipa = rs.getString("nazivTipa");
            TipOpreme tip = new TipOpreme(sifra, nazivTipa);
            lista.add(tip);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
       return "nazivTipa";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
       return "'" + nazivTipa + "'";
    }

    @Override
    public String vratiPrimarniKljuc() {
         return "sifraTipa=" + sifraTipa;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (rs.next()) {
            long sifra = rs.getLong("sifraTipa");
            String nazivTipa = rs.getString("nazivTipa");
            return new TipOpreme(sifra, nazivTipa);
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "nazivTipa='" + nazivTipa + "'";
    }

    @Override
    public String vratiKoloneZaJoin() {
        return "tipopreme.sifraTipa, tipopreme.nazivTipa";
    }

    @Override
    public String vratiNazivTabeleZaJoin() {
        return "tipopreme";
    }

    @Override
    public String vratiUslovZaPretragu() {
        return "sifraTipa = " + sifraTipa;
    }
    
    
}
