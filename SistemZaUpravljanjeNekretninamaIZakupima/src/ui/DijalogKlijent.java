package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import sistem.Agencija;
import sistem.Klijent;

public class DijalogKlijent extends JDialog {

    private static final long serialVersionUID = 1L;

    private final Agencija agencija;
    private final JTextField tfJmbg = new JTextField(18);
    private final JTextField tfIme = new JTextField(18);
    private final JTextField tfPrezime = new JTextField(18);
    private final JTextField tfTelefon = new JTextField(18);
    private final JTextField tfEmail = new JTextField(18);

    public DijalogKlijent(Frame vlasnik, Agencija agencija) {
        super(vlasnik, "Novi klijent", true);
        this.agencija = agencija;

        JPanel forma = new JPanel(new GridLayout(5, 2, 8, 8));
        forma.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        forma.add(new JLabel("JMBG:"));
        forma.add(tfJmbg);
        forma.add(new JLabel("Ime:"));
        forma.add(tfIme);
        forma.add(new JLabel("Prezime:"));
        forma.add(tfPrezime);
        forma.add(new JLabel("Telefon:"));
        forma.add(tfTelefon);
        forma.add(new JLabel("Email:"));
        forma.add(tfEmail);

        JPanel dugmad = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSacuvaj = new JButton("Sačuvaj");
        JButton btnOtkazi = new JButton("Otkaži");

        btnSacuvaj.addActionListener(e -> sacuvaj());
        btnOtkazi.addActionListener(e -> dispose());

        dugmad.add(btnSacuvaj);
        dugmad.add(btnOtkazi);

        setLayout(new BorderLayout());
        add(forma, BorderLayout.CENTER);
        add(dugmad, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(vlasnik);
    }

    private void sacuvaj() {
        try {
            Klijent klijent = new Klijent(
                    tfJmbg.getText().trim(),
                    tfIme.getText().trim(),
                    tfPrezime.getText().trim(),
                    tfTelefon.getText().trim(),
                    tfEmail.getText().trim()
            );
            agencija.dodajKlijenta(klijent);
            dispose();
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greška pri unosu", JOptionPane.ERROR_MESSAGE);
        }
    }
}