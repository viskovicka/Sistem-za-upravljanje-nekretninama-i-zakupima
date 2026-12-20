package ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import sistem.Agencija;
import sistem.Klijent;
import sistem.Kuca;
import sistem.Nekretnina;
import sistem.Stan;
import sistem.UgovorOZakupu;

public class GlavniProzor extends JFrame {

    private static final long serialVersionUID = 1L;
    private static final String PUTANJA_SLIKE = "/slika.jpg";

    private final Agencija agencija;
    private final CardLayout kartice = new CardLayout();
    private final JPanel kontejner = new JPanel(kartice);

    private DefaultTableModel modelNekretnine;
    private DefaultTableModel modelKlijenti;
    private DefaultTableModel modelUgovori;

    private JTable tabelaNekretnine;
    private JTable tabelaKlijenti;
    private JTable tabelaUgovori;

    private JLabel lblPrihod;
    private JLabel lblAktivniUgovori;

    public GlavniProzor(Agencija agencija) {
        this.agencija = agencija;

        setTitle("Sistem za upravljanje nekretninama - " + agencija.getNaziv());
        setSize(1040, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel splashKartica = napraviSplashKarticu(
                PUTANJA_SLIKE,
                () -> kartice.show(kontejner, "GLAVNI")
        );
        JPanel glavniPanel = napraviGlavniPanel();

        kontejner.add(splashKartica, "SPLASH");
        kontejner.add(glavniPanel, "GLAVNI");

        setContentPane(kontejner);
        kartice.show(kontejner, "SPLASH");

        osveziSvePrikaze();
    }

    private JPanel napraviGlavniPanel() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        JPanel zaglavlje = new JPanel(new BorderLayout());
        JLabel naslov = new JLabel(agencija.getNaziv());
        naslov.setFont(new Font("SansSerif", Font.BOLD, 18));

        JPanel statistikaPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 0));
        lblAktivniUgovori = new JLabel("Aktivni ugovori: 0");
        lblPrihod = new JLabel("Mesečni prihod: 0.00 EUR");
        lblPrihod.setFont(new Font("SansSerif", Font.BOLD, 13));
        statistikaPanel.add(lblAktivniUgovori);
        statistikaPanel.add(lblPrihod);

        zaglavlje.add(naslov, BorderLayout.WEST);
        zaglavlje.add(statistikaPanel, BorderLayout.EAST);

        JTabbedPane tabovi = new JTabbedPane();
        tabovi.addTab("Nekretnine", napraviTabNekretnine());
        tabovi.addTab("Klijenti", napraviTabKlijenti());
        tabovi.addTab("Ugovori o zakupu", napraviTabUgovori());

        root.add(zaglavlje, BorderLayout.NORTH);
        root.add(tabovi, BorderLayout.CENTER);
        return root;
    }

    private JPanel napraviTabNekretnine() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));

        modelNekretnine = napraviReadOnlyModel(
                new String[]{"Šifra", "Tip", "Adresa", "Ukupna površina (m²)", "Mesečni zakup", "Detalji", "Status"}
        );
        tabelaNekretnine = new JTable(modelNekretnine);
        tabelaNekretnine.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel dugmad = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnDodaj = new JButton("Dodaj nekretninu");
        JButton btnSamoSlobodne = new JButton("Prikaži samo slobodne");
        JButton btnSve = new JButton("Prikaži sve");

        btnDodaj.addActionListener(e -> {
            DijalogNekretnina dijalog = new DijalogNekretnina(this, agencija);
            dijalog.setVisible(true);
            osveziSvePrikaze();
        });

        btnSamoSlobodne.addActionListener(e -> popuniTabeluNekretnina(agencija.getSlobodneNekretnine()));
        btnSve.addActionListener(e -> popuniTabeluNekretnina(agencija.getNekretnine()));

        dugmad.add(btnDodaj);
        dugmad.add(btnSamoSlobodne);
        dugmad.add(btnSve);

        panel.add(new JScrollPane(tabelaNekretnine), BorderLayout.CENTER);
        panel.add(dugmad, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel napraviTabKlijenti() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));

        modelKlijenti = napraviReadOnlyModel(
                new String[]{"JMBG", "Ime", "Prezime", "Telefon", "Email"}
        );
        tabelaKlijenti = new JTable(modelKlijenti);
        tabelaKlijenti.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel dugmad = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnDodaj = new JButton("Dodaj klijenta");
        btnDodaj.addActionListener(e -> {
            DijalogKlijent dijalog = new DijalogKlijent(this, agencija);
            dijalog.setVisible(true);
            osveziSvePrikaze();
        });
        dugmad.add(btnDodaj);

        panel.add(new JScrollPane(tabelaKlijenti), BorderLayout.CENTER);
        panel.add(dugmad, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel napraviTabUgovori() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));

        modelUgovori = napraviReadOnlyModel(
                new String[]{"Broj", "Klijent", "Nekretnina", "Datum početka", "Trajanje (mes.)", "Kirija", "Status"}
        );
        tabelaUgovori = new JTable(modelUgovori);
        tabelaUgovori.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel dugmad = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnSklopi = new JButton("Sklopi ugovor");
        JButton btnRaskini = new JButton("Raskini izabrani ugovor");

        btnSklopi.addActionListener(e -> {
            DijalogUgovor dijalog = new DijalogUgovor(this, agencija);
            dijalog.setVisible(true);
            osveziSvePrikaze();
        });

        btnRaskini.addActionListener(e -> raskiniIzabraniUgovor());

        dugmad.add(btnSklopi);
        dugmad.add(btnRaskini);

        panel.add(new JScrollPane(tabelaUgovori), BorderLayout.CENTER);
        panel.add(dugmad, BorderLayout.SOUTH);
        return panel;
    }

    private void raskiniIzabraniUgovor() {
        int red = tabelaUgovori.getSelectedRow();
        if (red == -1) {
            JOptionPane.showMessageDialog(this, "Izaberite ugovor iz tabele.", "Upozorenje", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int potvrda = JOptionPane.showConfirmDialog(
                this,
                "Da li ste sigurni da želite da raskinete izabrani ugovor?",
                "Potvrda raskida",
                JOptionPane.YES_NO_OPTION
        );
        if (potvrda != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            UgovorOZakupu izabrani = agencija.getUgovori().get(red);
            agencija.raskiniUgovor(izabrani.getBrojUgovoa());
            osveziSvePrikaze();
            JOptionPane.showMessageDialog(this, "Ugovor je uspešno raskinut.", "Info", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }

    public final void osveziSvePrikaze() {
        popuniTabeluNekretnina(agencija.getNekretnine());
        popuniTabeluKlijenata(agencija.getKlijenti());
        popuniTabeluUgovora(agencija.getUgovori());

        long brojAktivnih = agencija.getAktivniUgovori().size();
        lblAktivniUgovori.setText("Aktivni ugovori: " + brojAktivnih);
        lblPrihod.setText(String.format("Mesečni prihod: %.2f EUR", agencija.izracunajUkupanMesecniprihod()));
    }

    private void popuniTabeluNekretnina(List<Nekretnina> lista) {
        modelNekretnine.setRowCount(0);
        for (Nekretnina n : lista) {
            String tip = (n instanceof Stan) ? "Stan" : (n instanceof Kuca) ? "Kuća" : "Nekretnina";
            String detalji = "";
            if (n instanceof Stan) {
                Stan s = (Stan) n;
                detalji = "Sprat: " + s.getSprat() + (s.isImaLift() ? ", lift" : ", bez lifta") + ", terasa: " + s.getPovrsinaTerase() + " m²";
            } else if (n instanceof Kuca) {
                Kuca k = (Kuca) n;
                detalji = "Spratova: " + k.getBrojSpratova() + ", dvorište: " + k.getPovrsinaDvorista() + " m²";
            }
            String status = agencija.daLiJeNekretninaSlobodna(n) ? "Slobodna" : "Zauzeta";

            modelNekretnine.addRow(new Object[]{
                n.getSifra(),
                tip,
                n.getAdresa(),
                n.getUkupnaPovrsina(),
                String.format("%.2f EUR", n.getMesecniZakup()),
                detalji,
                status
            });
        }
    }

    private void popuniTabeluKlijenata(List<Klijent> lista) {
        modelKlijenti.setRowCount(0);
        for (Klijent k : lista) {
            modelKlijenti.addRow(new Object[]{
                k.getJmbg(),
                k.getIme(),
                k.getPrezime(),
                k.getTelefon(),
                k.getEmail()
            });
        }
    }

    private void popuniTabeluUgovora(List<UgovorOZakupu> lista) {
        modelUgovori.setRowCount(0);
        for (UgovorOZakupu u : lista) {
            Klijent k = u.getKlijent();
            Nekretnina n = u.getNekretnina();
            String klijentTekst = (k != null) ? k.getIme() + " " + k.getPrezime() : "-";
            String nekretninaTekst = (n != null) ? n.getSifra() + " - " + n.getAdresa() : "-";
            String status = u.getAktivan() ? "Aktivan" : "Raskinut";

            modelUgovori.addRow(new Object[]{
                u.getBrojUgovoa(),
                klijentTekst,
                nekretninaTekst,
                u.getDatumPocetka(),
                u.getTrajanjeUMesecima(),
                String.format("%.2f EUR", u.getMesecnaKirija()),
                status
            });
        }
    }

    private DefaultTableModel napraviReadOnlyModel(String[] kolone) {
        return new DefaultTableModel(kolone, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private JPanel napraviSplashKarticu(String putanja, Runnable naKlik) {
        URL url = getClass().getResource(putanja);
        Image ucitanaSlika = null;
        if (url != null) {
            try {
                ucitanaSlika = ImageIO.read(url);
            } catch (IOException ex) {
                System.err.println("Greška pri čitanju slike " + putanja + ": " + ex.getMessage());
            }
        }
        final Image slika = ucitanaSlika;

        JPanel panel = new JPanel() {
            private static final long serialVersionUID = 1L;

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (slika == null) {
                    g.setColor(new Color(30, 35, 42));
                    g.fillRect(0, 0, getWidth(), getHeight());
                    g.setColor(Color.WHITE);
                    g.setFont(new Font("SansSerif", Font.BOLD, 16));
                    g.drawString("Slika " + putanja + " nije pronađena. Klikni za nastavak.", 40, 80);
                    return;
                }

                int panelW = getWidth();
                int panelH = getHeight();
                int imgW = slika.getWidth(this);
                int imgH = slika.getHeight(this);
                if (imgW <= 0 || imgH <= 0) {
                    return;
                }

                double razmera = Math.max((double) panelW / imgW, (double) panelH / imgH);
                int drawW = (int) Math.round(imgW * razmera);
                int drawH = (int) Math.round(imgH * razmera);
                int x = (panelW - drawW) / 2;
                int y = (panelH - drawH) / 2;

                g.drawImage(slika, x, y, drawW, drawH, this);
            }
        };

        panel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                naKlik.run();
            }
        });
        return panel;
    }
}