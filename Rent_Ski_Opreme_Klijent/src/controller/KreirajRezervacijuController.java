/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Klijent;
import domen.Oprema;
import domen.Rezervacija;
import domen.StavkaRezervacije;
import domen.Zaposleni;
import forme.FormaMode;
import forme.PrikazRezervacijaForm;
import forme.UcitanaRezervacijaForm;
import forme.model.ModelTabeleRezervacija;
import forme.model.ModelTabeleSelektovanaOprema;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;

/**
 *
 * @author djordje
 */
public class KreirajRezervacijuController {
    private final PrikazRezervacijaForm prf;
    public List<Klijent> ucitaniKlijenti;
    public List<Oprema> ucitanaOprema;
    public Zaposleni zaposleni = coordinator.Coordinator.getInstance().getUlogovani();


    private boolean dozvoliKlikNaRezultate = false;

    public List<Oprema> getUcitanaOprema() {
        if (ucitanaOprema == null) {
            ucitanaOprema = komunikacija.Komunikacija.getInstance().ucitajOpremu();
        }
        return ucitanaOprema;
    }

    public List<Klijent> getUcitaneKlijente() {
        if (ucitaniKlijenti == null) {
            ucitaniKlijenti = komunikacija.Komunikacija.getInstance().ucitajKlijente();
        }
        return ucitaniKlijenti;
    }

    public KreirajRezervacijuController(PrikazRezervacijaForm prf) {
        this.prf = prf;
        addActionListener();
        pripremiJComboBoxKlijenti();
        pripremiJComboBoxOprema();
        pripremiJTableSelektovanaOprema();
        prf.getjButtonObrisi().setEnabled(false);
    }

    public void otvoriFormu(FormaMode mod) {
        dozvoliKlikNaRezultate = false;

        pripremiFormu(mod);
        prf.setVisible(true);
        if (mod == FormaMode.KREIRAJ_REZERVACIJU) {
            prf.getjButtonObrisi().setVisible(false);
            prf.getjButtonPretrazi().setVisible(false);
            prf.getjButtonResetujPretragu().setVisible(false);
        } else {
            prf.getjButtonKreiraj().setVisible(false);
            prf.getjButtonObrisi().setEnabled(true);
            prf.getjComboBoxKlijent().setVisible(true);
            prf.getjComboBoxOprema().setVisible(false);
            prf.getjTextFieldDatum().setVisible(false);
            prf.getjTextFieldZaposleni().setVisible(false);
            prf.getjLabel1().setVisible(true);
            prf.getjLabel2().setVisible(false);
            prf.getjLabel3().setVisible(false);
            prf.getjLabel4().setVisible(false);
            prf.getjTextFieldDatum().setVisible(false);
            prf.getjTextFieldSatnica().setVisible(false);
            prf.getjTextFieldOpis().setVisible(false);
            prf.getjLabel5().setVisible(false);
            prf.getjLabel6().setVisible(false);
            prf.getjTableSelektovanaOprema().setVisible(false);
            prf.getjScrollPane2().setVisible(false);

            prf.getjButtonResetuj().setVisible(false);
            prf.getjButtonDodajOpremu().setVisible(false);

            prf.getjTableRezervacija().getSelectionModel().addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    int selectedRow = prf.getjTableRezervacija().getSelectedRow();
                    prf.getjButtonObrisi().setEnabled(selectedRow != -1);
                }
            });
        }
    }

    private void pripremiFormu(FormaMode mod) {
        List<Rezervacija> rezervacije = komunikacija.Komunikacija.getInstance().ucitajRezervacije();
        rezervacije.sort(Comparator.comparingLong(Rezervacija::getSifraRezervacije));
        ModelTabeleRezervacija mtr = new ModelTabeleRezervacija(rezervacije);
        prf.getjTableRezervacija().setModel(mtr);
        prf.getjTableRezervacija().clearSelection();

        dozvoliKlikNaRezultate = false;
    }

    private void addActionListener() {

        prf.dodajOpremuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nazivOpreme = (String) prf.getjComboBoxOprema().getSelectedItem();
                Oprema odabranaOprema = null;
                for (Oprema o : getUcitanaOprema()) {
                    if (o.getNaziv().equals(nazivOpreme)) { odabranaOprema = o; break; }
                }
                ModelTabeleSelektovanaOprema model =
                        (ModelTabeleSelektovanaOprema) prf.getjTableSelektovanaOprema().getModel();
                model.dodajOpremu(odabranaOprema);
            }
        });

        prf.kreirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String imePrezimeKlijenta = (String) prf.getjComboBoxKlijent().getSelectedItem();
                String[] imePrezime = imePrezimeKlijenta.split(" ");
                String imeKlijenta = imePrezime[0];
                String prezimeKlijenta = imePrezime[1];

                Klijent klijent = null;
                for (Klijent k : getUcitaneKlijente()) {
                    if (k.getIme().equals(imeKlijenta) && k.getPrezime().equals(prezimeKlijenta)) { klijent = k; break; }
                }

                String datumStr = prf.getjTextFieldDatum().getText().trim();
                java.sql.Date sqlDatum = null;
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
                    Date parsedDate = sdf.parse(datumStr);
                    sqlDatum = new java.sql.Date(parsedDate.getTime());
                } catch (ParseException ex) {
                    JOptionPane.showMessageDialog(prf, "Datum mora biti u formatu dd.MM.yyyy", "Greška", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                ModelTabeleSelektovanaOprema model =
                        (ModelTabeleSelektovanaOprema) prf.getjTableSelektovanaOprema().getModel();
                List<Oprema> selektovanaOprema = model.getListaOpreme();
                if (selektovanaOprema.isEmpty()) {
                    JOptionPane.showMessageDialog(prf, "Morate dodati bar jednu opremu", "Greška", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String opis = prf.getjTextFieldOpis().getText().trim();
                String satnica = prf.getjTextFieldSatnica().getText().trim();
                if (satnica.isEmpty()) {
                    JOptionPane.showMessageDialog(prf, "Unesite vreme u formatu HH:mm (npr. 19:30).", "Greška", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                LocalTime lt;
                try {
                    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("H:mm");
                    lt = LocalTime.parse(satnica, fmt);
                } catch (DateTimeParseException ex) {
                    JOptionPane.showMessageDialog(prf, "Neispravno vreme. Koristite format HH:mm, npr. 09:00 ili 19:30.", "Greška", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int brojSati = lt.getHour() * 60 + lt.getMinute();
                double ukupnaCena = selektovanaOprema.stream().mapToDouble(Oprema::getCena).sum();

                Rezervacija rezervacija = new Rezervacija(-1, sqlDatum, ukupnaCena, opis, brojSati, zaposleni, klijent);

                for (Oprema oprema : selektovanaOprema) {
                    StavkaRezervacije stavka = new StavkaRezervacije(-1, rezervacija, oprema, oprema.getCena());
                    rezervacija.getStavkeRezervacije().add(stavka);
                }
                try {
                    komunikacija.Komunikacija.getInstance().kreirajRezervaciju(rezervacija);
                    JOptionPane.showMessageDialog(prf, "Sistem je kreirao rezervaciju", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    prf.getjTextFieldDatum().setText("");
                    prf.getjTextFieldOpis().setText("");
                    prf.getjTextFieldSatnica().setText("");
                    resetujOpremu();
                    osveziFormuRezervacije();
                    dozvoliKlikNaRezultate = false;
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(prf, "Sistem ne može da kreira rezervaciju", "Greška", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        });

        prf.obrisiAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = prf.getjTableRezervacija().getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(prf, "Sistem ne može da ucita rezervaciju", "Greška", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleRezervacija model = (ModelTabeleRezervacija) prf.getjTableRezervacija().getModel();
                    if (selectedRow < 0 || selectedRow >= model.getRowCount()) return;
                    Rezervacija rezervacija = model.getLista().get(selectedRow);
                    
                    try {
                        komunikacija.Komunikacija.getInstance().obrisiRezervaciju(rezervacija);
                        JOptionPane.showMessageDialog(prf, "Sistem je obrisao rezervaciju", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                        pripremiFormu(FormaMode.OBRISI_REZERVACIJU);
                        dozvoliKlikNaRezultate = false;
                    } catch (Exception exc) {
                        JOptionPane.showMessageDialog(prf, "Sistem ne može da obriše rezervaciju", "Greška", JOptionPane.ERROR_MESSAGE);
                        exc.printStackTrace();
                    }
                }
            }
        });

        prf.resetujOpremuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetujOpremu();
            }
        });

        prf.pretraziAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String imePrezimeKlijenta = (String) prf.getjComboBoxKlijent().getSelectedItem();

                if (imePrezimeKlijenta.isEmpty()) {
                    JOptionPane.showMessageDialog(prf, "Sistem ne može da nađe rezervacije po zadatoj vrednosti.", "Greška", JOptionPane.ERROR_MESSAGE);
                    dozvoliKlikNaRezultate = false;
                    return;
                }

                String[] imePrezime = imePrezimeKlijenta.split(" ");
                String imeKlijenta = imePrezime[0];
                String prezimeKlijenta = imePrezime[1];

                Klijent klijent = null;
                for (Klijent k : getUcitaneKlijente()) {
                    if (k.getIme().equals(imeKlijenta) && k.getPrezime().equals(prezimeKlijenta)) { klijent = k; break; }
                }

                if (klijent != null) {
                    try {
                        Rezervacija kriterijum = new Rezervacija();
                        kriterijum.setKlijent(klijent);
                        List<Rezervacija> rezultati = komunikacija.Komunikacija.getInstance().pretraziRezervacije(kriterijum);
                        if (rezultati.isEmpty()) {
                            JOptionPane.showMessageDialog(prf, "Sistem ne može da nađe rezervacije po zadatoj vrednosti.", "Greška", JOptionPane.ERROR_MESSAGE);
                            dozvoliKlikNaRezultate = false;
                        } else {
                            ModelTabeleRezervacija mtr = new ModelTabeleRezervacija(rezultati);
                            prf.getjTableRezervacija().setModel(mtr);
                            prf.getjTableRezervacija().clearSelection();
                            JOptionPane.showMessageDialog(prf, "Sistem je našao rezervacije po zadatoj vrednosti", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                            dozvoliKlikNaRezultate = true;
                        }
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(prf, "Greška pri pretrazi", "Greška", JOptionPane.ERROR_MESSAGE);
                        ex.printStackTrace();
                        dozvoliKlikNaRezultate = false;
                    }
                } else {
                    JOptionPane.showMessageDialog(prf, "Morate izabrati klijenta za pretragu.", "Greška", JOptionPane.ERROR_MESSAGE);
                    dozvoliKlikNaRezultate = false;
                }
            }
        });

        prf.resetujPretraguAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                osveziFormuRezervacije();
                dozvoliKlikNaRezultate = false;
            }
        });

        prf.getjTableRezervacija().getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            if (!dozvoliKlikNaRezultate) return;

            int selectedRow = prf.getjTableRezervacija().getSelectedRow();
            if (selectedRow == -1) return;

            ModelTabeleRezervacija model = (ModelTabeleRezervacija) prf.getjTableRezervacija().getModel();
            if (selectedRow < 0 || selectedRow >= model.getRowCount()) return;

            Rezervacija rezervacija = model.getLista().get(selectedRow);
            otvoriUcitanuRezervacijuForm(rezervacija);

            prf.getjTableRezervacija().clearSelection();
        });
    }

    private void resetujOpremu() {
        List<Oprema> praznaLista = new ArrayList<>();
        ModelTabeleSelektovanaOprema model = new ModelTabeleSelektovanaOprema(praznaLista);
        prf.getjTableSelektovanaOprema().setModel(model);
    }

    public void pripremiJComboBoxKlijenti() {
        prf.getjComboBoxKlijent().removeAllItems();
        prf.getjComboBoxKlijent().addItem("");

        prf.getjComboBoxKlijent().addPopupMenuListener(new PopupMenuListener() {
            private boolean itemsAdded = false;
            @Override public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                if (!itemsAdded) {
                    if (getUcitaneKlijente() != null && !getUcitaneKlijente().isEmpty()) {
                        List<String> klijenti = getUcitaneKlijente().stream()
                                .map(klijent -> klijent.getIme() + " " + klijent.getPrezime())
                                .distinct()
                                .collect(Collectors.toList());
                        prf.popuniComboBoxKlijenti(klijenti);
                        itemsAdded = true;
                    }
                }
            }
            @Override public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {}
            @Override public void popupMenuCanceled(PopupMenuEvent e) {}
        });
    }

    public void pripremiJComboBoxOprema() {
        prf.getjComboBoxOprema().removeAllItems();
        prf.getjComboBoxOprema().addItem("");

        prf.getjComboBoxOprema().addPopupMenuListener(new PopupMenuListener() {
            private boolean itemsAdded = false;
            @Override public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                if (!itemsAdded) {
                    if (getUcitanaOprema() != null && !getUcitanaOprema().isEmpty()) {
                        List<String> oprema = getUcitanaOprema().stream()
                                .map(Oprema::getNaziv)
                                .distinct()
                                .collect(Collectors.toList());
                        prf.popuniComboBoxOprema(oprema);
                        itemsAdded = true;
                    }
                }
            }
            @Override public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {}
            @Override public void popupMenuCanceled(PopupMenuEvent e) {}
        });
    }

    public void osveziFormuRezervacije() {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                List<Rezervacija> noveRezervacije = komunikacija.Komunikacija.getInstance().ucitajRezervacije();
                noveRezervacije.sort(Comparator.comparingLong(Rezervacija::getSifraRezervacije));
                ModelTabeleRezervacija noviModel = new ModelTabeleRezervacija(noveRezervacije);
                prf.getjTableRezervacija().setModel(noviModel);
                prf.getjTableRezervacija().clearSelection();
                dozvoliKlikNaRezultate = false;
            }
        });
    }

    private void pripremiJTableSelektovanaOprema() {
        List<Oprema> praznaListaOpreme = new ArrayList<>();
        ModelTabeleSelektovanaOprema model = new ModelTabeleSelektovanaOprema(praznaListaOpreme);
        prf.getjTableSelektovanaOprema().setModel(model);
    }

    public void otvoriUcitanuRezervacijuForm(Rezervacija rezervacija) {
         JOptionPane.showMessageDialog(
        prf, 
        "Sistem je učitao rezervaciju", 
        "Uspeh", 
        JOptionPane.INFORMATION_MESSAGE
    );
        
        UcitanaRezervacijaForm urf = new UcitanaRezervacijaForm();

        urf.setRezervacija(rezervacija);

        urf.addObrisiActionListener(e -> {
            try {
                komunikacija.Komunikacija.getInstance().obrisiRezervaciju(rezervacija);
                JOptionPane.showMessageDialog(urf, "Sistem je obrisao rezervaciju.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                osveziFormuRezervacije();
                urf.dispose(); 
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(urf, "Sistem ne može da obriše rezervaciju.", "Greška", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });

        urf.setLocationRelativeTo(prf);
        urf.setVisible(true);
    }
}
