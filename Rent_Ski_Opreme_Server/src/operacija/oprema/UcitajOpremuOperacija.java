/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.oprema;

import domen.Oprema;
import java.util.List;
import operacija.ApstraktnaGenerickaAplikacija;

/**
 *
 * @author djordje
 */
public class UcitajOpremuOperacija extends ApstraktnaGenerickaAplikacija{

    List<Oprema> oprema;

    public List<Oprema> getOprema() {
        return oprema;
    }

    public void setOprema(List<Oprema> oprema) {
        this.oprema = oprema;
    }
    
    
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        oprema = broker.getAllWithJoin(new Oprema(), "");
    }
    
}
