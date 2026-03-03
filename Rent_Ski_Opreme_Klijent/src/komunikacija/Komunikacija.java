/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import domen.Klijent;
import domen.Oprema;
import domen.Rezervacija;
import domen.Zaposleni;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author djordje
 */
public class Komunikacija {
    private static Komunikacija instance;
    private Socket s;
    private Posiljalac posiljalac;
    private Primalac primalac;


    private Komunikacija() {
    }
    
    public static Komunikacija getInstance() {
        if (instance == null) {
            instance = new Komunikacija();
        }
        return instance;
    }
    
    public void konekcija(){
        try {
            s=new Socket("localhost", 9000);
            posiljalac=new Posiljalac(s);
            primalac=new Primalac(s);
        } catch (IOException ex) {
            System.out.println("Server nije povezan");
        }
    }
    
    public Zaposleni login(String username, String password) throws Exception {
        Zaposleni z=new Zaposleni();
        z.setUsername(username);
        z.setPassword(password);
        Zahtev zahtev=new Zahtev(Operacija.LOGIN, z);
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();

        if (odgovor.getOdgovor() instanceof Zaposleni) {
            return (Zaposleni) odgovor.getOdgovor();
        } else if (odgovor.getOdgovor() instanceof Exception) {
            throw (Exception) odgovor.getOdgovor(); 
        } else {
            throw new Exception("Nepoznata greška pri logovanju.");
        }
        
    }

    public List<Klijent> ucitajKlijente() {
        Zahtev z=new Zahtev(Operacija.UCITAJ_KLIJENTE, null);
        List<Klijent> klijenti=new ArrayList<>();
        posiljalac.posalji(z);
        Odgovor o= (Odgovor) primalac.primi();
        klijenti=(List<Klijent>) o.getOdgovor();
        
        return klijenti;
    }
    
    public void obrisiKlijenta(Klijent k) throws Exception {
        Zahtev z= new Zahtev(Operacija.OBRISI_KLIJENTA, k);
        posiljalac.posalji(z);
        Odgovor o=(Odgovor) primalac.primi();
        if (o.getOdgovor() instanceof Boolean && !(Boolean) o.getOdgovor()) {

        throw new Exception("Klijent ne može biti obrisan jer ima rezervacije.");
        } else if (o.getOdgovor() instanceof Exception) {
            Exception ex = (Exception) o.getOdgovor();
            ex.printStackTrace();
            throw ex;
        } else if (o.getOdgovor() != null) {
            coordinator.Coordinator.getInstance().azurirajFormu();
        } 
    }

    public void kreirajKijenta(Klijent k) {
    Zahtev z = new Zahtev(Operacija.KREIRAJ_KLIJENTA, k);
    posiljalac.posalji(z);
    Odgovor o = (Odgovor) primalac.primi();
    if (o.getOdgovor() == null) {
        coordinator.Coordinator.getInstance().azurirajFormu();
    } else {
        System.out.println("Greska prilikom kreiranja klijenta");
        ((Exception)o.getOdgovor()).printStackTrace();
    }
}
    
    public void izmeniKijenta(Klijent k) {
        Zahtev z=new Zahtev(Operacija.IZMENI_KLIJENTA, k);
        posiljalac.posalji(z);
        Odgovor o=(Odgovor) primalac.primi();
        if(o.getOdgovor()==null){
            coordinator.Coordinator.getInstance().azurirajFormu();
        }else{
            System.out.println("Greska prilikom azuriranja klijenta");
            
        }
        
    }
    
    public List<Oprema> ucitajOpremu() {
        Zahtev z=new Zahtev(Operacija.UCITAJ_OPREMU, null);
        List<Oprema> oprema=new ArrayList<>();
        posiljalac.posalji(z);
        Odgovor o= (Odgovor) primalac.primi();
        oprema=(List<Oprema>) o.getOdgovor();
        
        return oprema;
        
    }
    
     public void kreirajOpremu(Oprema op) {
        Zahtev z = new Zahtev(Operacija.KREIRAJ_OPREMU, op);
        posiljalac.posalji(z);
        Odgovor o = (Odgovor) primalac.primi();
        if (o.getOdgovor() == null) {
            coordinator.Coordinator.getInstance().azurirajFormuOpreme();
        } else {
            System.out.println("Greska prilikom kreiranja opreme");
            ((Exception)o.getOdgovor()).printStackTrace();
    }
        
    }
     
     public void izmeniOpremu(Oprema op) {
        Zahtev z=new Zahtev(Operacija.IZMENI_OPREMU, op);
        posiljalac.posalji(z);
        Odgovor o=(Odgovor) primalac.primi();
        if(o.getOdgovor()==null){
            coordinator.Coordinator.getInstance().azurirajFormuOpreme();
        }else{
            System.out.println("Greska prilikom azuriranja opreme");
            
        }
    }
     
      public List<Rezervacija> ucitajRezervacije() {
        Zahtev z=new Zahtev(Operacija.UCITAJ_REZERVACIJU, null);
        List<Rezervacija> rezervacije=new ArrayList<>();
        posiljalac.posalji(z);
        Odgovor o= (Odgovor) primalac.primi();
        rezervacije=(List<Rezervacija>) o.getOdgovor(); 
        return rezervacije;
        
    }

    public void kreirajRezervaciju(Rezervacija r) {
        Zahtev z = new Zahtev(Operacija.KREIRAJ_REZERVACIJU, r);
        posiljalac.posalji(z);
        Odgovor o = (Odgovor) primalac.primi();
        if (o.getOdgovor() == null) {
            coordinator.Coordinator.getInstance().azurirajFormuRezervacije();
        } else {
            System.out.println("Greska prilikom kreiranja rezervacije");
            ((Exception) o.getOdgovor()).printStackTrace(); 
        }
        
    }
    
    public void obrisiRezervaciju(Rezervacija rezervacija) throws Exception {
        Zahtev z = new Zahtev(Operacija.OBRISI_REZERVACIJU, rezervacija); 
        posiljalac.posalji(z);
        Odgovor o = (Odgovor) primalac.primi();
        if (o.getOdgovor() == null) {
            System.out.println("Uspesno obrisan");

        } else {
            System.out.println("Greska");
            ((Exception) o.getOdgovor()).printStackTrace(); 
            throw new Exception("Greska");
        }
    }

    public List<Klijent> pretraziKlijente(Klijent k) throws Exception {
        List<Klijent> filterKlijenti = new ArrayList<>();

        Zahtev z = new Zahtev(Operacija.PRETRAZI_KLIJENTE, k); 
        posiljalac.posalji(z);
        Odgovor o = (Odgovor) primalac.primi();

        if (o.getOdgovor() instanceof List<?>) {
            filterKlijenti = (List<Klijent>) o.getOdgovor();
            System.out.println("Uspešno pretraženi klijenti");
        } else if (o.getOdgovor() instanceof Exception) {
            Exception ex = (Exception) o.getOdgovor();
            System.out.println("Greška pri pretrazi klijenata");
            ex.printStackTrace();
            throw ex;
        } else {
            throw new Exception();
        }

        return filterKlijenti;
    }
    
    
    public List<Oprema> pretraziOpremu(Oprema op) throws Exception {
        List<Oprema> filterOpreme = new ArrayList<>();

        Zahtev z = new Zahtev(Operacija.PRETRAZI_OPREMU, op); 
        posiljalac.posalji(z);
        Odgovor o = (Odgovor) primalac.primi();

        if (o.getOdgovor() instanceof List<?>) {      
            filterOpreme = (List<Oprema>) o.getOdgovor();
        } else if (o.getOdgovor() instanceof Exception) {          
            Exception ex = (Exception) o.getOdgovor();
            ex.printStackTrace();
            throw ex;
        } else {
            throw new Exception("Nepoznata greška pri pretrazi opreme");
        }

        return filterOpreme;
    }

      public List<Rezervacija> pretraziRezervacije(Rezervacija rezervacija) throws Exception {
        List<Rezervacija> filterRezervacija = new ArrayList<>();

        Zahtev z = new Zahtev(Operacija.PRETRAZI_REZERVACIJE, rezervacija);
        posiljalac.posalji(z);
        Odgovor o = (Odgovor) primalac.primi();

        if (o.getOdgovor() instanceof List<?>) {      
            filterRezervacija = (List<Rezervacija>) o.getOdgovor();
        } else if (o.getOdgovor() instanceof Exception) {          
            Exception ex = (Exception) o.getOdgovor();
            ex.printStackTrace();
            throw ex;
        } else {
            throw new Exception("Nepoznata greška pri pretrazi rez");
        }

        return filterRezervacija;
        
    }
      
      public boolean izloguj(Zaposleni ulogovani) {
        try {
            Zahtev zahtev = new Zahtev(Operacija.IZLOGUJ, ulogovani);
            posiljalac.posalji(zahtev);

            Odgovor odgovor = (Odgovor) primalac.primi();
            if (odgovor.getOdgovor() instanceof Boolean) {
                return (Boolean) odgovor.getOdgovor();
            } else {
                throw new Exception("Neuspešno izlogovanje korisnika: " + ulogovani.getUsername());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    
}
