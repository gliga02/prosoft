/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Klijent;
import forme.FormaMode;
import forme.KreirajKlijentaForm;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author djordje
 */
public class KreirajKlijentaController {
    private final KreirajKlijentaForm kkf;
    
    public KreirajKlijentaController(KreirajKlijentaForm kkf) {
        this.kkf = kkf;
        addActionListener();
    }
    
    public void otvoriFormu(FormaMode mode) {
        pripremiFormu(mode);
        kkf.setVisible(true);
    }
    
    private void addActionListener() {
        
        kkf.kreirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kreiraj(e);
            }

            private void kreiraj(ActionEvent e) {
                String ime=kkf.getjTextFieldIme().getText().trim();
                String prezime=kkf.getjTextFieldPrezime().getText().trim();
                String telefon=kkf.getjTextFieldTelefon().getText().trim();
                
                if (ime.isEmpty()) {
                    JOptionPane.showMessageDialog(kkf, "Sistem ne može da kreira klijenta", "Greska", JOptionPane.ERROR_MESSAGE);
                }
                
                else if (prezime.isEmpty()) {
                    JOptionPane.showMessageDialog(kkf, "Sistem ne može da kreira klijenta", "Greska", JOptionPane.ERROR_MESSAGE);
                }
                
                else if (telefon.isEmpty()) {
                    JOptionPane.showMessageDialog(kkf, "Sistem ne može da kreira klijenta", "Greska", JOptionPane.ERROR_MESSAGE);
                }
                
                else {
                Klijent k=new Klijent(-1,ime,prezime,telefon);
                System.out.println("Kreiranje klijenta: " + k.getIme() + " " + k.getPrezime());
                try {
                    Komunikacija.getInstance().kreirajKijenta(k);
                    JOptionPane.showMessageDialog(kkf, "Sistem je kreirao klijenta.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    kkf.dispose();
                } catch (Exception exp) {
                    JOptionPane.showMessageDialog(kkf, "Sistem ne može da kreira klijenta", "Greska", JOptionPane.ERROR_MESSAGE);
                    exp.printStackTrace(); 
                }
                }
            
            }
        });

        kkf.izmeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                izmeni(e);
            }

            private void izmeni(ActionEvent e) {
                
                String ime=kkf.getjTextFieldIme().getText().trim();
                String prezime=kkf.getjTextFieldPrezime().getText().trim();
                String telefon=kkf.getjTextFieldTelefon().getText().trim();
                
                if (ime.isEmpty()) {
                    JOptionPane.showMessageDialog(kkf, "Ime ne sme biti prazno", "Greska", JOptionPane.ERROR_MESSAGE);
                }
                
                else if (prezime.isEmpty()) {
                    JOptionPane.showMessageDialog(kkf, "Prezime ne sme biti prazno", "Greska", JOptionPane.ERROR_MESSAGE);
                }
                
                else if (telefon.isEmpty()) {
                    JOptionPane.showMessageDialog(kkf, "Telefon ne sme biti prazan", "Greska", JOptionPane.ERROR_MESSAGE);
                }
                
                else {
                long id=Long.parseLong(kkf.getjTextFieldID().getText().trim());            
                Klijent k=new Klijent(id,ime,prezime,telefon);
                try {
                    Komunikacija.getInstance().izmeniKijenta(k);
                    JOptionPane.showMessageDialog(kkf, "Sistem je izmenio klijenta", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    kkf.dispose();
                } catch (Exception exp) {
                    JOptionPane.showMessageDialog(kkf, "Sistem ne može da izmeni klijenta", "Greska", JOptionPane.ERROR_MESSAGE);
                }
                
                }
                              
                
            }
        });
    
         kkf.obrisiAddActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
      
        obrisi(e);
        
    }

    private void obrisi(ActionEvent e) {
        

            try {
                long id = Long.parseLong(kkf.getjTextFieldID().getText().trim());
                String ime = kkf.getjTextFieldIme().getText().trim();
                String prezime = kkf.getjTextFieldPrezime().getText().trim();
                String telefon = kkf.getjTextFieldTelefon().getText().trim();
                Klijent k = new Klijent(id, ime, prezime, telefon);
                Komunikacija.getInstance().obrisiKlijenta(k);
                JOptionPane.showMessageDialog(kkf, "Sistem je obrisao klijenta.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                kkf.dispose();
                
            } catch (Exception exp) {
                JOptionPane.showMessageDialog(kkf, "Sistem ne može da obriše klijenta", "Greska", JOptionPane.ERROR_MESSAGE);
                exp.printStackTrace();
            }
    }
});
    
    }
    
    private void pripremiFormu(FormaMode mode) {
        switch (mode) {
            case KREIRAJ:
                kkf.getjButtonIzmeni().setVisible(false);
                kkf.getjButtonDodaj().setVisible(true);
                kkf.getjButtonDodaj().setEnabled(true);
                kkf.getjTextFieldID().setEnabled(false);
                kkf.getjButtonObrisi().setVisible(false);
                
                break;
            case IZMENI:
                JOptionPane.showMessageDialog(kkf, "Sistem je učitao klijenta", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                kkf.getjButtonDodaj().setVisible(false);
                kkf.getjButtonObrisi().setVisible(false);
                kkf.getjButtonIzmeni().setVisible(true);          
                kkf.getjButtonIzmeni().setEnabled(true);
                kkf.getjTextFieldID().setEnabled(false);
                
                Klijent k=(Klijent) coordinator.Coordinator.getInstance().vratiParam("klijent");
                kkf.getjTextFieldIme().setText(k.getIme());
                kkf.getjTextFieldPrezime().setText(k.getPrezime());
                kkf.getjTextFieldTelefon().setText(k.getTelefon());
                kkf.getjTextFieldID().setText(String.valueOf(k.getSifraKlijenta()));
                break;
            case OBRISI:
                JOptionPane.showMessageDialog(kkf, "Sistem je učitao klijenta", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                kkf.getjButtonDodaj().setVisible(false);
                kkf.getjButtonIzmeni().setVisible(false);          
                kkf.getjButtonIzmeni().setEnabled(false);
                kkf.getjTextFieldID().setEnabled(false);
                kkf.getjTextFieldIme().setEnabled(false);
                kkf.getjTextFieldPrezime().setEnabled(false);
                kkf.getjTextFieldTelefon().setEnabled(false);             
                Klijent k1=(Klijent) coordinator.Coordinator.getInstance().vratiParam("klijent");
                kkf.getjTextFieldIme().setText(k1.getIme());
                kkf.getjTextFieldPrezime().setText(k1.getPrezime());
                kkf.getjTextFieldTelefon().setText(k1.getTelefon());
                kkf.getjTextFieldID().setText(String.valueOf(k1.getSifraKlijenta()));
                break;
            case PREGLED:
                JOptionPane.showMessageDialog(kkf, "Sistem je učitao klijenta", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                kkf.getjButtonDodaj().setVisible(false);
                kkf.getjButtonIzmeni().setVisible(false);          
                kkf.getjButtonIzmeni().setEnabled(false);
                kkf.getjTextFieldID().setEnabled(false);
                kkf.getjButtonObrisi().setVisible(false);
                kkf.getjTextFieldIme().setEnabled(false);
                kkf.getjTextFieldPrezime().setEnabled(false);
                kkf.getjTextFieldTelefon().setEnabled(false);
                Klijent k2 = (Klijent) coordinator.Coordinator.getInstance().vratiParam("klijent");
                kkf.getjTextFieldIme().setText(k2.getIme());
                kkf.getjTextFieldPrezime().setText(k2.getPrezime());
                kkf.getjTextFieldTelefon().setText(k2.getTelefon());
                kkf.getjTextFieldID().setText(String.valueOf(k2.getSifraKlijenta()));
                break;
            default:
                throw new AssertionError();
        }
    }
    
    
}
