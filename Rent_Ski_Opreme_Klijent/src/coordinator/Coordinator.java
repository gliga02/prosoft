/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coordinator;

import controller.KreirajKlijentaController;
import controller.KreirajOpremuController;
import controller.KreirajRezervacijuController;
import controller.LoginController;
import controller.MainFormController;
import controller.PrikazKlijenataController;
import controller.PrikazOpremeController;
import domen.Oprema;
import domen.Zaposleni;
import forme.FormaMode;
import forme.KreirajKlijentaForm;
import forme.KreirajOpremuForm;
import forme.LoginForm;
import forme.MainForm;
import forme.PrikazKlijenataForm;
import forme.PrikazOpremeForm;
import forme.PrikazRezervacijaForm;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author djordje
 */
public class Coordinator {
    private static Coordinator instance;
    private Zaposleni ulogovani;
    private LoginController loginController;
    private MainFormController mainFormController;
    private PrikazKlijenataController prikazKlijenataController;
    private KreirajKlijentaController kreirajKlijentaController;
    private Map <String, Object> parametri;
    private KreirajKlijentaForm kkf;
    private PrikazOpremeController prikazOpremeController;
    private KreirajOpremuController kreirajOpremuController;
    private KreirajRezervacijuController kreirajRezervacijeController;
    private KreirajRezervacijuController obrisiRezervacijeController;
    
    
    private Coordinator() {
        parametri=new HashMap<>(); 
    }

    public void setUlogovani(Zaposleni ulogovani) {
        this.ulogovani = ulogovani;
    }

    public Zaposleni getUlogovani() {
        return ulogovani;
    }
     

    public static Coordinator getInstance() {
        if(instance==null)
            instance=new Coordinator();
        return instance;
    }

    public void otvoriLoginFormu() {
        loginController=new LoginController(new LoginForm());
        loginController.otvoriFormu();
    }
    
    
    public void otvoriMainFormu() {
        mainFormController=new MainFormController(new MainForm());
        mainFormController.otvoriFormu();
    }


    public void otvoriKreiranjeKlijentaFormu() {
        kreirajKlijentaController = new KreirajKlijentaController(new KreirajKlijentaForm());
        kreirajKlijentaController.otvoriFormu(FormaMode.KREIRAJ);
        
    }
    
    public void dodajParam(String s, Object o){
        parametri.put(s,o);
    }

    public Object vratiParam(String s){
        return parametri.get(s);
    }

    public void otvoriIzmeniKlijentaFormu() {
        kreirajKlijentaController=new KreirajKlijentaController(new KreirajKlijentaForm());
        kreirajKlijentaController.otvoriFormu(FormaMode.IZMENI);
    }
    
    public void otvoriPregledKlijenataFormu() {
        kreirajKlijentaController=new KreirajKlijentaController(new KreirajKlijentaForm());
        kreirajKlijentaController.otvoriFormu(FormaMode.PREGLED);
    }
    
    public void otvoriObrisiKlijentaFormu() {
        kreirajKlijentaController=new KreirajKlijentaController(new KreirajKlijentaForm());
        kreirajKlijentaController.otvoriFormu(FormaMode.OBRISI);
    }
    public void otvoriDetaljiKlijentaFormu() {
        prikazKlijenataController = new PrikazKlijenataController(new PrikazKlijenataForm());
        prikazKlijenataController.otvoriFormu();
    }
    
     public void otvoriDetaljiOpremeFormu() {
        List<Oprema> oprema = prikazOpremeController.getUcitanaOprema();
        kreirajOpremuController = new KreirajOpremuController(new KreirajOpremuForm(oprema));
        kreirajOpremuController.otvoriFormu(FormaMode.PREGLED_OPREME);
    }

    public void azurirajFormu() {
        if (prikazKlijenataController == null) {
        prikazKlijenataController = new PrikazKlijenataController(new PrikazKlijenataForm());
    }
        prikazKlijenataController.osveziFormu();
    }
    
     public void otvoriPrikazOpremeFormu() {
        if (prikazOpremeController == null) {
            prikazOpremeController = new PrikazOpremeController(new PrikazOpremeForm());
        }
        System.out.println("Otvaranje forme - Instanca kontrolera: " + prikazOpremeController);
        prikazOpremeController.otvoriFormu();
    }

    public void otvoriKreiranjeOpremeFormu() {
        if (prikazOpremeController == null) {
            prikazOpremeController = new PrikazOpremeController(new PrikazOpremeForm());
        }
        List<Oprema> oprema = prikazOpremeController.getUcitanaOprema();
        KreirajOpremuForm kreirajOpremuForm = new KreirajOpremuForm(oprema);
        kreirajOpremuController = new KreirajOpremuController(kreirajOpremuForm);
        kreirajOpremuController.otvoriFormu(FormaMode.KREIRAJ_OPREMU);
    }

    
    public void azurirajFormuOpreme() {
        if (prikazOpremeController == null) {
            prikazOpremeController = new PrikazOpremeController(new PrikazOpremeForm());
        }
        System.out.println("Ažuriranje forme - Instanca kontrolera: " + prikazOpremeController);
        prikazOpremeController.osveziFormuOpreme();
    }
    
    public void otvoriIzmeniOpremuFormu() {
        if (prikazOpremeController == null) {
            prikazOpremeController = new PrikazOpremeController(new PrikazOpremeForm());
        }
        List<Oprema> oprema = prikazOpremeController.getUcitanaOprema();
        KreirajOpremuForm kreirajOpremuForm = new KreirajOpremuForm(oprema);
        kreirajOpremuController = new KreirajOpremuController(kreirajOpremuForm);
        kreirajOpremuController.otvoriFormu(FormaMode.IZMENI_OPREMU);

    }

    public void otvoriPregledOpremeFormu() {
        if (prikazOpremeController == null) {
            prikazOpremeController = new PrikazOpremeController(new PrikazOpremeForm());
        }
        List<Oprema> oprema = prikazOpremeController.getUcitanaOprema();
        KreirajOpremuForm kreirajOpremuForm = new KreirajOpremuForm(oprema);
        kreirajOpremuController = new KreirajOpremuController(kreirajOpremuForm);
        kreirajOpremuController.otvoriFormu(FormaMode.PREGLED_OPREME);

    }

    public void otvoriKreirajRezervacijuFormu() {
        if (kreirajRezervacijeController == null) {
            kreirajRezervacijeController = new KreirajRezervacijuController(new PrikazRezervacijaForm());
        }
        System.out.println("Otvaranje forme rez - Instanca kontrolera: " + kreirajRezervacijeController);
        kreirajRezervacijeController.otvoriFormu(FormaMode.KREIRAJ_REZERVACIJU);
    }
    
    public void azurirajFormuRezervacije() {
        if (kreirajRezervacijeController != null) {
            System.out.println("Ažuriranje forme za kreiranje rezervacija - Instanca kontrolera: " + kreirajRezervacijeController);
            kreirajRezervacijeController.osveziFormuRezervacije();
        }
        if (obrisiRezervacijeController != null) {
            System.out.println("Ažuriranje forme za izmenu rezervacija - Instanca kontrolera: " + obrisiRezervacijeController);
            obrisiRezervacijeController.osveziFormuRezervacije();
        }
    }

    public void otvoriObrisiRezervacijaFormu() {
        if (obrisiRezervacijeController == null) {
            obrisiRezervacijeController = new KreirajRezervacijuController(new PrikazRezervacijaForm());
        }
        System.out.println("Otvaranje forme rez - Instanca kontrolera: " + obrisiRezervacijeController);
        obrisiRezervacijeController.otvoriFormu(FormaMode.OBRISI_REZERVACIJU);
    }
    
    
}
