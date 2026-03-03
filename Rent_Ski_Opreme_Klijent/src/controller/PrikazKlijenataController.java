/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import forme.model.ModelTabeleKlijent;
import coordinator.Coordinator;
import domen.Klijent;
import forme.PrikazKlijenataForm;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;

/**
 *
 * @author djordje
 */
public class PrikazKlijenataController {
    private final PrikazKlijenataForm pkf;


    private boolean dozvoliKlikNaRezultate = false;

    public PrikazKlijenataController(PrikazKlijenataForm pkf) {
        this.pkf = pkf;
        addActionListener();
    }

    public void otvoriFormu() {

        dozvoliKlikNaRezultate = false;
        pripremiFormu();
        pkf.setVisible(true);
    }

    public void pripremiFormu() { 
        List<Klijent> klijenti = komunikacija.Komunikacija.getInstance().ucitajKlijente();
        ModelTabeleKlijent mtk = new ModelTabeleKlijent(klijenti);
        pkf.getjTableKlijenti().setModel(mtk);
        pkf.getjTableKlijenti().clearSelection();


        dozvoliKlikNaRezultate = false;
    }

    private void addActionListener() {
        pkf.addBtnObrisiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = pkf.getjTableKlijenti().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(pkf, "Sistem ne moze da ucita klijenta", "Greska", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleKlijent mtk = (ModelTabeleKlijent) pkf.getjTableKlijenti().getModel();
                    if (red < 0 || red >= mtk.getRowCount()) { 
                        JOptionPane.showMessageDialog(pkf, "Izabrani red nije validan", "Greska", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    Klijent k = mtk.getLista().get(red); 
                    coordinator.Coordinator.getInstance().dodajParam("klijent", k);
                    Coordinator.getInstance().otvoriObrisiKlijentaFormu();
                }
            }
        });

        pkf.addBtnIzmeniActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = pkf.getjTableKlijenti().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(pkf, "Sistem ne moze da izmeni klijenta", "Greska", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleKlijent mtk = (ModelTabeleKlijent) pkf.getjTableKlijenti().getModel();
                    if (red < 0 || red >= mtk.getRowCount()) { 
                        JOptionPane.showMessageDialog(pkf, "Izabrani red nije validan", "Greska", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    Klijent k = mtk.getLista().get(red); 
                    coordinator.Coordinator.getInstance().dodajParam("klijent", k);
                    Coordinator.getInstance().otvoriIzmeniKlijentaFormu();
                }
            }
        });

        pkf.addBtnPretraziActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ime = pkf.getjTextFieldIme().getText().trim();
                String prezime = pkf.getjTextFieldPrezime().getText().trim();
                String telefon = pkf.getjTextFieldTelefon().getText().trim();

                if (ime.isEmpty() && prezime.isEmpty() && telefon.isEmpty()) {
                    JOptionPane.showMessageDialog(pkf, "Sistem ne moze da nadje klijenta po zadatoj vrednosti", "Greska", JOptionPane.ERROR_MESSAGE);
                } else {
                    Klijent k = new Klijent(-1, ime, prezime, telefon);
                    try {
                        List<Klijent> rezultatPretrage = komunikacija.Komunikacija.getInstance().pretraziKlijente(k);
                        if (rezultatPretrage.isEmpty()) {
                            JOptionPane.showMessageDialog(pkf, "Sistem ne može da nađe klijente po zadatoj vrednosti", "Greska", JOptionPane.ERROR_MESSAGE);

                            dozvoliKlikNaRezultate = false;
                        } else {
                            JOptionPane.showMessageDialog(pkf, "Sistem je nasao klijente po zadatoj vrednosti", "Uspeh", JOptionPane.INFORMATION_MESSAGE);

                            ModelTabeleKlijent mtk = (ModelTabeleKlijent) pkf.getjTableKlijenti().getModel();
                            mtk.setLista(rezultatPretrage);
                            mtk.fireTableDataChanged();
                            pkf.getjTableKlijenti().clearSelection();

  
                            dozvoliKlikNaRezultate = true;
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(pkf, "Sistem ne može da nađe klijente po zadatoj vrednosti", "Greška", JOptionPane.ERROR_MESSAGE);
                        dozvoliKlikNaRezultate = false;
                    }
                }
            }
        });

        pkf.addBtnResetujActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pripremiFormu(); 

                dozvoliKlikNaRezultate = false;
            }
        });


        pkf.getjTableKlijenti().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!dozvoliKlikNaRezultate) return; 

                JTable tbl = pkf.getjTableKlijenti();
                int red = tbl.getSelectedRow();
                if (red == -1) return;

                ModelTabeleKlijent mtk = (ModelTabeleKlijent) tbl.getModel();
                if (red < 0 || red >= mtk.getRowCount()) return; 

                Klijent k = mtk.getLista().get(red);
                coordinator.Coordinator.getInstance().dodajParam("klijent", k);
                Coordinator.getInstance().otvoriPregledKlijenataFormu();
            }
        });
    }

    public void osveziFormu() {
        pripremiFormu();

        dozvoliKlikNaRezultate = false;
    }
}
