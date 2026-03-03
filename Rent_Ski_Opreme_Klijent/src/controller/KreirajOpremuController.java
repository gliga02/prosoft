/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import coordinator.Coordinator;
import domen.Oprema;
import domen.TipOpreme;
import forme.FormaMode;
import forme.KreirajOpremuForm;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author djordje
 */
public class KreirajOpremuController {
    private final KreirajOpremuForm kuf;
    
    public KreirajOpremuController (KreirajOpremuForm kuf) {
        this.kuf=kuf;
        addActionListener();
        
    }
    
    public void otvoriFormu(FormaMode mode) {
        pripremiFormu(mode);
        kuf.setVisible(true);
        
    }
    
    private void pripremiFormu(FormaMode mode) {
        switch (mode) {
            case KREIRAJ_OPREMU:
                kuf.getjButtonIzmeni().setVisible(false);
                kuf.getjButtonDodaj().setVisible(true);
                kuf.getjButtonDodaj().setEnabled(true);
                kuf.getjTextFieldSifra().setEnabled(false);

                
                break;
            case IZMENI_OPREMU:
                
                kuf.getjButtonDodaj().setVisible(false);
                kuf.getjButtonIzmeni().setVisible(true);          
                kuf.getjButtonIzmeni().setEnabled(true);
                kuf.getjTextFieldSifra().setEnabled(false);


                Oprema o=(Oprema) coordinator.Coordinator.getInstance().vratiParam("oprema");
                kuf.getjTextFieldNaziv().setText(o.getNaziv());
                kuf.getjTextFieldCena().setText(String.valueOf(o.getCena()));
                kuf.getjTextFieldSifra().setText(String.valueOf(o.getSifraOpreme()));
                
                    String nazivTipa = o.getTipOpreme().getNaziv();


                JComboBox<String> comboBoxTipOpreme = kuf.getjComboBoxTipOpreme();
                      for (int i = 0; i < comboBoxTipOpreme.getItemCount(); i++) {
                            if (comboBoxTipOpreme.getItemAt(i).equals(nazivTipa)) {
                            comboBoxTipOpreme.setSelectedIndex(i); 
                            break;
                    }
                }
                break;
            case PREGLED_OPREME:               
                kuf.getjButtonDodaj().setVisible(false);
                         
                kuf.getjButtonIzmeni().setVisible(false);
                kuf.getjTextFieldSifra().setEnabled(false);
                kuf.getjTextFieldNaziv().setEnabled(false);
                kuf.getjTextFieldCena().setEnabled(false);
                kuf.getjComboBoxTipOpreme().setEnabled(false);

                Oprema o1=(Oprema) coordinator.Coordinator.getInstance().vratiParam("oprema");
                kuf.getjTextFieldNaziv().setText(o1.getNaziv());
                kuf.getjTextFieldCena().setText(String.valueOf(o1.getCena()));
                kuf.getjTextFieldSifra().setText(String.valueOf(o1.getSifraOpreme()));
                
                    String nazivTipa1 = o1.getTipOpreme().getNaziv();

                
                JComboBox<String> comboBoxTipOpreme1 = kuf.getjComboBoxTipOpreme();
                      for (int i = 0; i < comboBoxTipOpreme1.getItemCount(); i++) {
                            if (comboBoxTipOpreme1.getItemAt(i).equals(nazivTipa1)) {
                            comboBoxTipOpreme1.setSelectedIndex(i); 
                            break;
                    }
                }

                break;
            default:
                throw new AssertionError();
        }
        
    }
    
    
    private void addActionListener() {
        kuf.kreirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kreiraj(e);
                System.out.println("Akcija dodaj za opremu je pokrenuta");
            }
            private void kreiraj(ActionEvent e) {
                String naziv = kuf.getjTextFieldNaziv().getText().trim();
                String nazivTipa = (String) kuf.getjComboBoxTipOpreme().getSelectedItem(); 

                TipOpreme tipOpreme = null;


                List<Oprema> opremaList = kuf.getOpremaList();

  
                for (Oprema oprema : opremaList) {
                    if (oprema.getTipOpreme().getNaziv().equals(nazivTipa)) {
                        tipOpreme = oprema.getTipOpreme();
                        break; 
                    }
                }
                
                if (naziv.isEmpty()) {
                    JOptionPane.showMessageDialog(kuf, "Sistem nije kreirao opremu", "Greska", JOptionPane.ERROR_MESSAGE);
                }
                
                else if (kuf.getjTextFieldCena().getText().isEmpty()) {
                    JOptionPane.showMessageDialog(kuf, "Cena ne sme biti prazna.", "Greska", JOptionPane.ERROR_MESSAGE);
                }
                
                else if (nazivTipa.isEmpty()) {
                    JOptionPane.showMessageDialog(kuf, "Mora biti izabran tip opreme.", "Greska", JOptionPane.ERROR_MESSAGE);
                }
                
                else {
                double cena = Double.parseDouble(kuf.getjTextFieldCena().getText().trim());

                Oprema o = new Oprema(-1, naziv, cena, tipOpreme);
                System.out.println("Kreiranje opreme: " + o.getNaziv() + " " + o.getTipOpreme().getNaziv());
                try {
                    Komunikacija.getInstance().kreirajOpremu(o);
                    JOptionPane.showMessageDialog(kuf, "Sistem je uspešno kreirao opremu", "Uspeh", JOptionPane.INFORMATION_MESSAGE);

                    
                    Coordinator.getInstance().azurirajFormuOpreme();

                    kuf.dispose();
                } catch (Exception exp) {
                    JOptionPane.showMessageDialog(kuf, "Sistem nije kreirao opremu", "Greška", JOptionPane.ERROR_MESSAGE);
                    exp.printStackTrace();
                }
            }
                
            }

        });

        kuf.izmeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                izmeni(e);
            }

            private void izmeni(ActionEvent e) {
                String naziv = kuf.getjTextFieldNaziv().getText().trim();
                String nazivTipa = (String) kuf.getjComboBoxTipOpreme().getSelectedItem(); 
                double cena;
                cena = Double.parseDouble(kuf.getjTextFieldCena().getText().trim());
                long id = Long.parseLong(kuf.getjTextFieldSifra().getText().trim());

                
                TipOpreme tipOpreme = null;
                List<Oprema> opremaList = kuf.getOpremaList();
                for (Oprema oprema : opremaList) {
                    if (oprema.getTipOpreme().getNaziv().equals(nazivTipa)) {
                        tipOpreme = oprema.getTipOpreme();
                        break;
                    }
                }
                
                if (naziv.isEmpty()) {
                    JOptionPane.showMessageDialog(kuf, "Naziv ne sme biti prazan.", "Greska", JOptionPane.ERROR_MESSAGE);
                }
                
                else if (kuf.getjTextFieldCena().getText().isEmpty()) {
                    JOptionPane.showMessageDialog(kuf, "Cena ne sme biti prazna.", "Greska", JOptionPane.ERROR_MESSAGE);
                }
                
                else if (nazivTipa.isEmpty()) {
                    JOptionPane.showMessageDialog(kuf, "Mora biti izabran tip opreme.", "Greska", JOptionPane.ERROR_MESSAGE);
                }
                
                else {
             
                Oprema o = new Oprema(id, naziv, cena, tipOpreme);
                System.out.println("Izmena opreme: " + o.getNaziv()+ " " + o.getTipOpreme().getNaziv());

                try {
                    Komunikacija.getInstance().izmeniOpremu(o);
                    JOptionPane.showMessageDialog(kuf, "Sistem je zapamtio opremu", "Uspeh", JOptionPane.INFORMATION_MESSAGE);

                    Coordinator.getInstance().azurirajFormuOpreme();

                    kuf.dispose();
                } catch (Exception exp) {
                    JOptionPane.showMessageDialog(kuf, "Sistem ne može da zapamti opremu", "Greška", JOptionPane.ERROR_MESSAGE);
                    exp.printStackTrace(); 
                }
                
                }
            }
        });
    }
    
}
