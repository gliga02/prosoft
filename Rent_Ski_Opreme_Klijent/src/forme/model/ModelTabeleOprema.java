/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Oprema;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author djordje
 */
public class ModelTabeleOprema extends AbstractTableModel{
    List<Oprema> lista;
    String[] kolone={"Sifra","Naziv","Tip","Cena"};

    public ModelTabeleOprema(List<Oprema> lista) {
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

    public List<Oprema> getLista() {
        return lista;
    }

    public void setLista(List<Oprema> lista) {
        this.lista = lista;
        fireTableDataChanged();
        System.out.println("Tabela obaveštena o promenama.");
        
    }


    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Oprema o=lista.get(rowIndex);
        switch(columnIndex){
            case 0: return o.getSifraOpreme();
            case 1: return o.getNaziv();
            case 2: return o.getTipOpreme().getNaziv();
            case 3: return o.getCena();
            default: return "N/A";
        }
    }
    
}
