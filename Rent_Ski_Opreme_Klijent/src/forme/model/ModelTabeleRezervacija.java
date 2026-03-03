/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Rezervacija;
import java.util.List;
import java.util.Map;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author djordje
 */
public class ModelTabeleRezervacija extends AbstractTableModel{
    List<Rezervacija> lista;
   private Map<Long, Integer> brojRezervacijaPoZaposlenom;
     String[] kolone = {"Sifra", "Klijent", "Oprema", "Zaposleni", "Datum", "Ukupna cena", "Opis", "Satnica"};

    public ModelTabeleRezervacija(List<Rezervacija> listaRezervacija) {
        this.lista = listaRezervacija;
        this.brojRezervacijaPoZaposlenom = brojRezervacijaPoZaposlenom; 
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    public List<Rezervacija> getLista() {
        return lista;
    }

    public void setLista(List<Rezervacija> lista) {
        this.lista = lista;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Rezervacija r = lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return r.getSifraRezervacije();
            case 1:
                return r.getKlijent().getIme() + " " + r.getKlijent().getPrezime();
                
            case 2:
                return r.getStavkeRezervacije().stream()
                    .map(stavka -> stavka.getOprema().getNaziv())
                    .reduce((a, b) -> a + ", " + b) 
                    .orElse("Nema opreme");
            case 3:
                return r.getZaposleni().getIme() + " " + r.getZaposleni().getPrezime();
                
            case 4:
                return r.getDatum();
            case 5:
                return r.getUkupnaCena();
            case 6:
                return r.getOpis();
            case 7: 
                int minuti = r.getBrojSati();
                int sati = minuti / 60;
                int min = minuti % 60;
                return String.format("%02d:%02d", sati, min);
            case 8:
  
                return brojRezervacijaPoZaposlenom.getOrDefault(r.getZaposleni().getSifraZaposlenog(), 0);
            default:
                return "N/A";
        }
    }
}
