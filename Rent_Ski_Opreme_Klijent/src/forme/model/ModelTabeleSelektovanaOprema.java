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
public class ModelTabeleSelektovanaOprema extends AbstractTableModel{
    private final List<Oprema> listaOpreme;
    private final String[] kolone = {"Naziv opreme", "Cena"};

    public ModelTabeleSelektovanaOprema(List<Oprema> listaOpreme) {
        this.listaOpreme = listaOpreme;
    }

    @Override
    public int getRowCount() {
        return listaOpreme.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Oprema oprema = listaOpreme.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return oprema.getNaziv();
            case 1:
                return oprema.getCena();
            default:
                return "N/A";
        }
    }
    
     public void dodajOpremu(Oprema oprema) {
        listaOpreme.add(oprema);
        fireTableDataChanged();
    }

    public List<Oprema> getListaOpreme() {
        return listaOpreme;
    }

}
