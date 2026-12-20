package ui;

import java.time.LocalDate;
import javax.swing.SwingUtilities;
import sistem.Agencija;
import sistem.Klijent;
import sistem.Kuca;
import sistem.Stan;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Agencija agencija = inicijalizujPodatke();
            GlavniProzor prozor = new GlavniProzor(agencija);
            prozor.setVisible(true);
        });
    }

    private static Agencija inicijalizujPodatke() {
        Agencija agencija = new Agencija("Nekretnine i Zakupi");

        Klijent k1 = new Klijent("0101995800011", "Ana", "Kovačević", "0641122334", "ana@primer.rs");
        Klijent k2 = new Klijent("0202994800022", "Marko", "Petrović", "0639988776", "marko@primer.rs");
        agencija.dodajKlijenta(k1);
        agencija.dodajKlijenta(k2);

        Stan s1 = new Stan("S-101", "Bulevar oslobođenja 45", 58.0, 480.0, 3, true, 6.0);
        Stan s2 = new Stan("S-102", "Cara Dušana 12", 42.0, 370.0, 1, false, 0.0);
        Kuca ku1 = new Kuca("K-201", "Fruškogorski put 8", 135.0, 950.0, 420.0, 2);
        agencija.dodajNekretninu(s1);
        agencija.dodajNekretninu(s2);
        agencija.dodajNekretninu(ku1);

        agencija.sklopiUgovor(k1, s1, LocalDate.now(), 12, 480.0);
        return agencija;
    }
}