package forme.model;


import domen.Klijent;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author djordje
 */
public class ModelTabeleKlijent extends AbstractTableModel{
    List<Klijent> lista;
    String[] kolone={"Sifra","Ime","Prezime","Telefon"};

    public ModelTabeleKlijent(List<Klijent> lista) {
        this.lista = lista;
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

    public List<Klijent> getLista() {
        return lista;
    }
    public void setLista(List<Klijent> lista) {
        this.lista = lista;
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Klijent k=lista.get(rowIndex);
        switch(columnIndex){
            case 0: return k.getSifraKlijenta();
            case 1: return k.getIme();
            case 2: return k.getPrezime();
            case 3: return k.getTelefon();
            default: return "N/A";
        }
    }
}
