package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import sistem.Agencija;
import sistem.Kuca;
import sistem.Nekretnina;
import sistem.Stan;

public class DijalogNekretnina extends JDialog {

    private static final long serialVersionUID = 1L;

    private final Agencija agencija;
    private final JComboBox<String> cbTip = new JComboBox<>(new String[]{"Stan", "Kuća"});
    private final JTextField tfSifra = new JTextField(18);
    private final JTextField tfAdresa = new JTextField(18);
    private final JTextField tfPovrsina = new JTextField(18);
    private final JTextField tfZakup = new JTextField(18);

    // Polja za Stan
    private final JLabel lblSprat = new JLabel("Sprat:");
    private final JTextField tfSprat = new JTextField(18);
    private final JLabel lblTerasa = new JLabel("Površina terase (m²):");
    private final JTextField tfTerasa = new JTextField("0", 18);
    private final JCheckBox chkLift = new JCheckBox("Ima lift", true);

    // Polja za Kuću
    private final JLabel lblSpratovi = new JLabel("Broj spratova:");
    private final JTextField tfSpratovi = new JTextField("1", 18);
    private final JLabel lblDvoriste = new JLabel("Površina dvorišta (m²):");
    private final JTextField tfDvoriste = new JTextField("0", 18);

    private final JPanel panelSpec = new JPanel(new GridLayout(3, 2, 8, 8));

    public DijalogNekretnina(Frame vlasnik, Agencija agencija) {
        super(vlasnik, "Nova nekretnina", true);
        this.agencija = agencija;

        JPanel forma = new JPanel(new BorderLayout(0, 8));
        forma.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel osnovno = new JPanel(new GridLayout(5, 2, 8, 8));
        osnovno.add(new JLabel("Tip nekretnine:"));
        osnovno.add(cbTip);
        osnovno.add(new JLabel("Šifra:"));
        osnovno.add(tfSifra);
        osnovno.add(new JLabel("Adresa:"));
        osnovno.add(tfAdresa);
        osnovno.add(new JLabel("Površina (m²):"));
        osnovno.add(tfPovrsina);
        osnovno.add(new JLabel("Mesečni zakup (EUR):"));
        osnovno.add(tfZakup);

        cbTip.addActionListener(e -> azurirajSpecifinaPolja());
        azurirajSpecifinaPolja();

        forma.add(osnovno, BorderLayout.NORTH);
        forma.add(panelSpec, BorderLayout.CENTER);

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

    private void azurirajSpecifinaPolja() {
        panelSpec.removeAll();
        if ("Stan".equals(cbTip.getSelectedItem())) {
            panelSpec.add(lblSprat);
            panelSpec.add(tfSprat);
            panelSpec.add(lblTerasa);
            panelSpec.add(tfTerasa);
            panelSpec.add(new JLabel("Lift:"));
            panelSpec.add(chkLift);
        } else {
            panelSpec.add(lblSpratovi);
            panelSpec.add(tfSpratovi);
            panelSpec.add(lblDvoriste);
            panelSpec.add(tfDvoriste);
            panelSpec.add(new JLabel(""));
            panelSpec.add(new JLabel(""));
        }
        panelSpec.revalidate();
        panelSpec.repaint();
        pack();
    }

    private void sacuvaj() {
        try {
            String sifra = tfSifra.getText().trim();
            String adresa = tfAdresa.getText().trim();
            double povrsina = Double.parseDouble(tfPovrsina.getText().trim());
            double zakup = Double.parseDouble(tfZakup.getText().trim());

            Nekretnina nekretnina;
            if ("Stan".equals(cbTip.getSelectedItem())) {
                int sprat = Integer.parseInt(tfSprat.getText().trim());
                double terasa = Double.parseDouble(tfTerasa.getText().trim());
                nekretnina = new Stan(sifra, adresa, povrsina, zakup, sprat, chkLift.isSelected(), terasa);
            } else {
                int spratovi = Integer.parseInt(tfSpratovi.getText().trim());
                double dvoriste = Double.parseDouble(tfDvoriste.getText().trim());
                nekretnina = new Kuca(sifra, adresa, povrsina, zakup, dvoriste, spratovi);
            }

            agencija.dodajNekretninu(nekretnina);
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Proverite numerička polja.", "Greška formata", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greška pri unosu", JOptionPane.ERROR_MESSAGE);
        }
    }
}