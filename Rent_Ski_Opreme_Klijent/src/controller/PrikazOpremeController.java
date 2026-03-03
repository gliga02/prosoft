/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import coordinator.Coordinator;
import domen.Oprema;
import domen.TipOpreme;
import forme.PrikazOpremeForm;
import forme.model.ModelTabeleOprema;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import javax.swing.JTable;

/**
 *
 * @author djordje
 */
public class PrikazOpremeController {
    private final PrikazOpremeForm pof;
    public List<Oprema> ucitanaOprema;
    public List<Oprema> oprema;

    private boolean dozvoliKlikNaRezultate = false;

    public List<Oprema> getUcitanaOprema() {
        if (ucitanaOprema == null) {
            ucitanaOprema = komunikacija.Komunikacija.getInstance().ucitajOpremu();
        }
        return ucitanaOprema;
    }

    public PrikazOpremeController(PrikazOpremeForm pof) {
        this.pof = pof;
        addActionListener();
    }

    public void otvoriFormu() {
        dozvoliKlikNaRezultate = false;
        pripremiFormu();
        pripremiComboBoxTipoveOpreme();
        pof.setVisible(true);
    }

    private void pripremiFormu() {
        oprema = komunikacija.Komunikacija.getInstance().ucitajOpremu();
        oprema.sort((o1, o2) -> Long.compare(o1.getSifraOpreme(), o2.getSifraOpreme()));
        ModelTabeleOprema mtu = new ModelTabeleOprema(oprema);
        pof.getjTableOprema().setModel(mtu);
        pof.getjTableOprema().clearSelection();
        dozvoliKlikNaRezultate = false;
    }

    public void osveziFormuOpreme() {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                System.out.println("Osvežavanje forme opreme - instanca kontrolera: " + this);
                List<Oprema> novaOprema = komunikacija.Komunikacija.getInstance().ucitajOpremu();
                novaOprema.sort((o1, o2) -> Long.compare(o1.getSifraOpreme(), o2.getSifraOpreme()));

                ModelTabeleOprema noviModel = new ModelTabeleOprema(novaOprema);
                if (noviModel != null) {
                    pof.getjTableOprema().setModel(noviModel);
                    pof.getjTableOprema().clearSelection();
                    System.out.println("Model tabele postavljen.");
                } else {
                    System.out.println("Model tabele je null!");
                }
                dozvoliKlikNaRezultate = false;
            }
        });
    }

    private void addActionListener() {
        pof.addBtnIzmeniActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = pof.getjTableOprema().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(pof, "Sistem ne može da učita opremu", "Greška", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleOprema mtu = (ModelTabeleOprema) pof.getjTableOprema().getModel();
                    if (red < 0 || red >= mtu.getRowCount()) {
                        JOptionPane.showMessageDialog(pof, "Izabrani red nije validan", "Greška", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    Oprema o = mtu.getLista().get(red);
                    coordinator.Coordinator.getInstance().dodajParam("oprema", o);
                    JOptionPane.showMessageDialog(pof, "Sistem je učitao opremu", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    Coordinator.getInstance().otvoriIzmeniOpremuFormu();
                }
            }
        });

        pof.addBtnPretraziActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Oprema o = new Oprema();

                String nazivTipa = (String) pof.getjComboBoxTip().getSelectedItem();
                TipOpreme tipOpreme = null;
                if (ucitanaOprema == null) {
                    ucitanaOprema = komunikacija.Komunikacija.getInstance().ucitajOpremu();
                }
                List<Oprema> opremaList = ucitanaOprema;
                if (nazivTipa != null && !nazivTipa.isEmpty()) {
                    for (Oprema op : opremaList) {
                        if (op.getTipOpreme().getNaziv().equals(nazivTipa)) {
                            tipOpreme = op.getTipOpreme();
                            break;
                        }
                    }
                }
                o.setTipOpreme(tipOpreme);

                String nazivOpreme = pof.getjTextFieldNaziv().getText().trim();
                if (!nazivOpreme.isEmpty()) {
                    o.setNaziv(nazivOpreme);
                }

                String cenaText = pof.getjTextFieldCena().getText().trim();
                if (!cenaText.isEmpty()) {
                    try {
                        double cena = Double.parseDouble(cenaText);
                        o.setCena(cena);
                    } catch (NumberFormatException nfe) {
                        JOptionPane.showMessageDialog(pof, "Cena mora biti broj.", "Greška", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }

                if ((nazivOpreme == null || nazivOpreme.isEmpty())
                        && (cenaText == null || cenaText.isEmpty())
                        && (tipOpreme == null)) {
                    JOptionPane.showMessageDialog(pof, "Unesi bar jedan kriterijum (naziv, cena ili tip).", "Greška", JOptionPane.ERROR_MESSAGE);
                    dozvoliKlikNaRezultate = false;
                    return;
                }

                try {
                    List<Oprema> rezultatPretrage = komunikacija.Komunikacija.getInstance().pretraziOpremu(o);
                    if (rezultatPretrage.isEmpty()) {
                        JOptionPane.showMessageDialog(pof, "Sistem ne može da nađe opremu po zadatoj vrednosti.", "Greška", JOptionPane.ERROR_MESSAGE);
                        dozvoliKlikNaRezultate = false;
                    } else {
                        ModelTabeleOprema mto = (ModelTabeleOprema) pof.getjTableOprema().getModel();
                        mto.setLista(rezultatPretrage);
                        mto.fireTableDataChanged();
                        pof.getjTableOprema().clearSelection();
                        JOptionPane.showMessageDialog(pof, "Sistem je našao opremu po zadatoj vrednosti.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);

                        dozvoliKlikNaRezultate = true;
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(pof, "Sistem ne može da nađe opremu po zadatoj vrednosti.", "Greška", JOptionPane.ERROR_MESSAGE);
                    dozvoliKlikNaRezultate = false;
                }
            }
        });

        pof.addBtnResetujActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                osveziFormuOpreme();
                dozvoliKlikNaRezultate = false;
            }
        });

        pof.getjTableOprema().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!dozvoliKlikNaRezultate) return;

                JTable tbl = pof.getjTableOprema();
                int red = tbl.getSelectedRow();
                if (red == -1) return;

                ModelTabeleOprema mto = (ModelTabeleOprema) tbl.getModel();
                if (red < 0 || red >= mto.getRowCount()) return;

                Oprema op = mto.getLista().get(red);
                coordinator.Coordinator.getInstance().dodajParam("oprema", op);
                JOptionPane.showMessageDialog(pof, "Sistem je učitao opremu", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                Coordinator.getInstance().otvoriDetaljiOpremeFormu();
            }
        });
    }

    public void pripremiComboBoxTipoveOpreme() {
        pof.getjComboBoxTip().removeAllItems();
        pof.getjComboBoxTip().addItem("");

        pof.getjComboBoxTip().addPopupMenuListener(new PopupMenuListener() {
            private boolean itemsAdded = false;

            @Override
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                if (!itemsAdded) {
                    if (oprema != null && !oprema.isEmpty()) {
                        List<String> tipoviOpreme = oprema.stream()
                                .map(oprema -> oprema.getTipOpreme().getNaziv())
                                .distinct()
                                .collect(Collectors.toList());

                        pof.popuniComboBoxTip(tipoviOpreme);
                        itemsAdded = true;
                    }
                }
            }

            @Override
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {}

            @Override
            public void popupMenuCanceled(PopupMenuEvent e) {}
        });
    }
}
