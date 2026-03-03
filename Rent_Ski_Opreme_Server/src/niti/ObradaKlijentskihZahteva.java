/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niti;

import controller.Controller;
import domen.Klijent;
import domen.Oprema;
import domen.Rezervacija;
import domen.Zaposleni;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import komunikacija.Odgovor;
import komunikacija.Posiljalac;
import komunikacija.Primalac;
import komunikacija.Zahtev;
import server.Server;

/**
 *
 * @author djordje
 */
public class ObradaKlijentskihZahteva extends Thread{
    private Socket socket;
    private Posiljalac posiljalac;
    private Primalac primalac;
    private boolean kraj = false;
    private Server server;

    public ObradaKlijentskihZahteva(Socket socket, Server server) {
        this.socket = socket;
        this.server = server;
        this.posiljalac = new Posiljalac(socket);
        this.primalac = new Primalac(socket);
    }

    @Override
    public void run() {
         while (!kraj) {
            try {
                Zahtev zahtev = (Zahtev) primalac.primi();
                Odgovor odgovor = new Odgovor();
                
                switch (zahtev.getOperacija()) {
                    case LOGIN:
                        Zaposleni z = (Zaposleni) zahtev.getParametar();
                        Zaposleni autentifikovaniZaposleni = Controller.getInstance().login(z);
                        if (autentifikovaniZaposleni != null) {
                            if (server.dodajUlogovanog(autentifikovaniZaposleni)) {
                                odgovor.setOdgovor(autentifikovaniZaposleni);
                            } else {
                                 odgovor.setOdgovor(new Exception("Neuspešan pokušaj, maksimalan broj ulogovanih dostignut."));
                            }
                        } else {
                            odgovor.setOdgovor(new Exception("Sistem ne moze da pronadje nalog."));
                        }
                        break;
                    
                    case UCITAJ_KLIJENTE:
                        List<Klijent> klijenti = Controller.getInstance().ucitajKlijente();
                        odgovor.setOdgovor(klijenti);
                        break;
                    case OBRISI_KLIJENTA:
                        Klijent k = (Klijent) zahtev.getParametar();
                        try {
                            Controller.getInstance().obrisiKijenta(k);
                            odgovor.setOdgovor(true); 
                        } catch (Exception e) {
                            e.printStackTrace(); 
                            odgovor.setOdgovor(e); 
                        }
                        break;
                    case KREIRAJ_KLIJENTA:
                        Klijent k1 = (Klijent) zahtev.getParametar();
                        Controller.getInstance().kreirajKlijenta(k1);
                        odgovor.setOdgovor(null);
                        break;
                    case IZMENI_KLIJENTA:
                        Klijent k2 = (Klijent) zahtev.getParametar();
                        Controller.getInstance().izmeniKlijenta(k2);
                        odgovor.setOdgovor(null);
                        break;
                    
                    case UCITAJ_OPREMU:
                        List<Oprema> oprema = Controller.getInstance().ucitajOpremu();
                        odgovor.setOdgovor(oprema);
                        break; 
                    case KREIRAJ_OPREMU:
                        Oprema o = (Oprema) zahtev.getParametar();
                        Controller.getInstance().kreirajOpremu(o);
                        odgovor.setOdgovor(null);
                        break;
                    case IZMENI_OPREMU:
                        Oprema o1 = (Oprema) zahtev.getParametar();
                        Controller.getInstance().izmeniOpremu(o1);
                        odgovor.setOdgovor(null);
                        break;
                    case PRETRAZI_OPREMU:
                        Oprema o2 = (Oprema) zahtev.getParametar();
                        List<Oprema> oprema1 = Controller.getInstance().pronadjiOpremu(o2);
                        odgovor.setOdgovor(oprema1);
                        break;
                    
                    case UCITAJ_REZERVACIJU:
                        List<Rezervacija> rezervacije = Controller.getInstance().ucitajRezervacije();
                        odgovor.setOdgovor(rezervacije);
                        break;
                    case KREIRAJ_REZERVACIJU:
                        Rezervacija r = (Rezervacija) zahtev.getParametar();
                        Controller.getInstance().kreirajRezervaciju(r);
                        odgovor.setOdgovor(null);
                        break;
                    case OBRISI_REZERVACIJU:
                        Rezervacija r1 = (Rezervacija) zahtev.getParametar();
                        Controller.getInstance().obrisiRezervaciju(r1);
                        odgovor.setOdgovor(null);
                        break;
                    case PRETRAZI_REZERVACIJE:
                        Rezervacija r2 = (Rezervacija) zahtev.getParametar();
                        List<Rezervacija> rezervacije1 = Controller.getInstance().pretraziRezervacije(r2);
                        odgovor.setOdgovor(rezervacije1);
                        break;
                        
                    case PRETRAZI_KLIJENTE:
                        Klijent k3=(Klijent) zahtev.getParametar();
                        List<Klijent> klijenti1=Controller.getInstance().pronadjiKlijente(k3);
                        odgovor.setOdgovor(klijenti1);
                        break;
                    
                    
                    case IZLOGUJ:
                        Zaposleni z1 = (Zaposleni) zahtev.getParametar();
                        boolean uspehIzlogovanja = server.izlogujZaposlenog(z1);
                        if (uspehIzlogovanja) {
                        System.out.println("Korisnik " + z1.getUsername() + " uspešno izlogovan.");
                        odgovor.setOdgovor(true); 
                    } else {
                        System.out.println("Korisnik " + z1.getUsername() + " nije pronađen u listi ulogovanih.");
                        odgovor.setOdgovor(false); 
                    }

                    posiljalac.posalji(odgovor); 

                    if (uspehIzlogovanja) {
                        prekiniNit(); 
                    }
                    break;
 
                    default:
                        System.out.println("Greska, operacija ne postoji");
                }
                posiljalac.posalji(odgovor);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
    
    public void prekiniNit() {
        kraj = true;
        try {
            socket.close();  
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
