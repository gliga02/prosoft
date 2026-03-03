/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import coordinator.Coordinator;
import domen.Zaposleni;
import forme.LoginForm;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author djordje
 */
public class LoginController {
    private final LoginForm lf;
    
    public LoginController(LoginForm lf) {
        this.lf = lf;
        addActionListeners();
    }
    
    private void addActionListeners() {
        
        lf.loginAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prijava(e);
            }

            private void prijava(ActionEvent e) {
                String username=lf.getjTextFieldUsername().getText().trim();
                String password=String.valueOf(lf.getjPasswordField().getPassword());
                
                Komunikacija.getInstance().konekcija();
                
                try {
                Zaposleni ulogovani = Komunikacija.getInstance().login(username, password);

                if (ulogovani == null) {
                JOptionPane.showMessageDialog(lf, "Sistem ne može da pronađe nalog.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    Coordinator.getInstance().setUlogovani(ulogovani);
                    JOptionPane.showMessageDialog(lf, "Uspešna prijava.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    Coordinator.getInstance().otvoriMainFormu();
                    lf.dispose();
                }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(lf, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
                }

            }
        });
        
    }
    
    public void otvoriFormu() {
        lf.setVisible(true);
    }
    
    
}
