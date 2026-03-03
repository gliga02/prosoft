/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import domen.Zaposleni;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import niti.ObradaKlijentskihZahteva;

/**
 *
 * @author djordje
 */
public class Server extends Thread{
    private boolean kraj = false;
    private ServerSocket serverskiSocket;
    private List<ObradaKlijentskihZahteva> klijenti;
    private Set<Zaposleni> loggedInUsers = Collections.synchronizedSet(new HashSet<>());
    private int maxLoggedIn = 5;
    
    public void setMaxLoggedIn(int max) {
        this.maxLoggedIn = max;
    }
    
    public Server() {
        klijenti = new ArrayList<>();
    }
    
    public int getBrojUlogovanih() {
        return loggedInUsers.size();
    }

    @Override
    public void run() {
        try {
            
            serverskiSocket = new ServerSocket(9000);
            System.out.println("Server socket otvoren");
            while (!kraj) {
                Socket socket = serverskiSocket.accept();
                System.out.println("Klijent povezan");
                ObradaKlijentskihZahteva nit = new ObradaKlijentskihZahteva(socket, this);
                klijenti.add(nit);
                nit.start();
            }
        } catch (IOException ex) {
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void zaustaviServer() {
        kraj = true;
        try {
            if (serverskiSocket != null && !serverskiSocket.isClosed()) {
                for (ObradaKlijentskihZahteva o : klijenti) {
                    o.prekiniNit();
                }
                serverskiSocket.close();
                System.out.println("Socket zatvoren");
            } else {
                System.out.println("Server već nije pokrenut ili je socket već zatvoren.");
            }
        } catch (IOException ex) {
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
    }


    public synchronized boolean dodajUlogovanog(Zaposleni z) {
        System.out.println("maxloggedin vrednost je "+maxLoggedIn);
        if (loggedInUsers.size() >= maxLoggedIn) {
            System.out.println("Neuspešan pokušaj, maksimalan broj ulogovanih dostignut za korisnika: " + z.getUsername());
            return false;
        }
        if (!loggedInUsers.contains(z)) {
            loggedInUsers.add(z);
            System.out.println("Zaposleni " + z.getUsername() + " dodat. Broj ulogovanih: " + loggedInUsers.size());
            return true;
        } else {
            System.out.println("Korisnik " + z.getUsername() + " je već ulogovan.");
            return false;
        }
    }
    
    public synchronized void izbaciUlogovanog(Zaposleni z) {
        loggedInUsers.remove(z);
        System.out.println("Zaposleni " + z.getUsername() + " izbačen. Broj ulogovanih: " + loggedInUsers.size());
    }

    public boolean izlogujZaposlenog(Zaposleni z1) {
        if (loggedInUsers.contains(z1)) {
            loggedInUsers.remove(z1);
            System.out.println("Zaposleni " + z1.getUsername() + " je izlogovan.");
            return true;
        }
        return false;
    }
    
    
}
