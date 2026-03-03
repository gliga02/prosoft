/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package komunikacija;

import java.io.Serializable;

/**
 *
 * @author djordje
 */
public enum Operacija implements Serializable{
    LOGIN,
    UCITAJ_KLIJENTE,
    OBRISI_KLIJENTA,
    KREIRAJ_KLIJENTA,
    IZMENI_KLIJENTA,
    UCITAJ_OPREMU,
    KREIRAJ_OPREMU,
    IZMENI_OPREMU,
    UCITAJ_REZERVACIJU,
    KREIRAJ_REZERVACIJU,
    OBRISI_REZERVACIJU,
    PRETRAZI_KLIJENTE,
    PRETRAZI_OPREMU,
    PRETRAZI_REZERVACIJE,
    IZLOGUJ,
    PREBROJ
}
