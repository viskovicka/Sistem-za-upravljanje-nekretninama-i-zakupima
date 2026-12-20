package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import sistem.Agencija;
import sistem.Klijent;
import sistem.Nekretnina;

public class DijalogUgovor extends JDialog {

    private static final long serialVersionUID = 1L;

    private final Agencija agencija;
    private final JComboBox<KlijentItem> cbKlijent = new JComboBox<>();
    private final JComboBox<NekretninaItem> cbNekretnina = new JComboBox<>();
    private final JTextField tfDatum = new JTextField(LocalDate.now().toString(), 18);
    private final JTextField tfTrajanje = new JTextField("12", 18);
    private final JTextField tfKirija = new JTextField(18);

    public DijalogUgovor(Frame vlasnik, Agencija agencija) {
        super(vlasnik, "Sklapanje ugovora o zakupu", true);
        this.agencija = agencija;

        popuniListe();

        JPanel forma = new JPanel(new GridLayout(5, 2, 8, 8));
        forma.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        forma.add(new JLabel("Klijent:"));
        forma.add(cbKlijent);
        forma.add(new JLabel("Slobodna nekretnina:"));
        forma.add(cbNekretnina);
        forma.add(new JLabel("Datum početka (GGGG-MM-DD):"));
        forma.add(tfDatum);
        forma.add(new JLabel("Trajanje (meseci):"));
        forma.add(tfTrajanje);
        forma.add(new JLabel("Mesečna kirija (EUR):"));
        forma.add(tfKirija);

        cbNekretnina.addActionListener(e -> popuniPodrazumevanuKiriju());
        popuniPodrazumevanuKiriju();

        JPanel dugmad = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSklopi = new JButton("Sklopi ugovor");
        JButton btnOtkazi = new JButton("Otkaži");

        btnSklopi.addActionListener(e -> sklopi());
        btnOtkazi.addActionListener(e -> dispose());

        dugmad.add(btnSklopi);
        dugmad.add(btnOtkazi);

        setLayout(new BorderLayout());
        add(forma, BorderLayout.CENTER);
        add(dugmad, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(vlasnik);
    }

    private void popuniListe() {
        for (Klijent k : agencija.getKlijenti()) {
            cbKlijent.addItem(new KlijentItem(k));
        }
        List<Nekretnina> slobodne = agencija.getSlobodneNekretnine();
        for (Nekretnina n : slobodne) {
            cbNekretnina.addItem(new NekretninaItem(n));
        }
    }

    private void popuniPodrazumevanuKiriju() {
        NekretninaItem item = (NekretninaItem) cbNekretnina.getSelectedItem();
        if (item != null) {
            tfKirija.setText(String.valueOf(item.nekretnina.getMesecniZakup()));
        }
    }

    private void sklopi() {
        KlijentItem izabraniKlijent = (KlijentItem) cbKlijent.getSelectedItem();
        NekretninaItem izabranaNekretnina = (NekretninaItem) cbNekretnina.getSelectedItem();

        if (izabraniKlijent == null || izabranaNekretnina == null) {
            JOptionPane.showMessageDialog(this, "Morate imati bar jednog klijenta i slobodnu nekretninu.", "Upozorenje", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            LocalDate datum = LocalDate.parse(tfDatum.getText().trim());
            int trajanje = Integer.parseInt(tfTrajanje.getText().trim());
            double kirija = Double.parseDouble(tfKirija.getText().trim());

            agencija.sklopiUgovor(
                    izabraniKlijent.klijent,
                    izabranaNekretnina.nekretnina,
                    datum,
                    trajanje,
                    kirija
            );
            dispose();
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Datum mora biti u formatu GGGG-MM-DD (npr. 2026-12-18).", "Greška formata", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Trajanje i kirija moraju biti ispravni brojevi.", "Greška formata", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static class KlijentItem {
        private final Klijent klijent;

        KlijentItem(Klijent klijent) {
            this.klijent = klijent;
        }

        @Override
        public String toString() {
            return klijent.getIme() + " " + klijent.getPrezime() + " (" + klijent.getTelefon() + ")";
        }
    }

    private static class NekretninaItem {
        private final Nekretnina nekretnina;

        NekretninaItem(Nekretnina nekretnina) {
            this.nekretnina = nekretnina;
        }

        @Override
        public String toString() {
            return nekretnina.getSifra() + " - " + nekretnina.getAdresa() + " (" + nekretnina.getUkupnaPovrsina() + " m²)";
        }
    }
}