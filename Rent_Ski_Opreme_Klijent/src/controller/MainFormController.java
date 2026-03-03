/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import coordinator.Coordinator;
import forme.MainForm;

/**
 *
 * @author djordje
 */
public class MainFormController {
    private final MainForm mf;

    public MainFormController(MainForm mf) {
        this.mf=mf;
        addActionListeners();
    }

    private void addActionListeners() {
    }

    public void otvoriFormu() {
        String imeUlogovanog=Coordinator.getInstance().getUlogovani().getIme()+" "+Coordinator.getInstance().getUlogovani().getPrezime();
        mf.setVisible(true);
        mf.getjLabel2().setText("Zdravo " + imeUlogovanog);
    }
}
