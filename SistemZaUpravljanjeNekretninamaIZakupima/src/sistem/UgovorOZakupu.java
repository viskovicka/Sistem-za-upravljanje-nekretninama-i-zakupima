package sistem;

import java.time.LocalDate;

public class UgovorOZakupu {
	private final int brojUgovora;
	private final Klijent klijent;
	private final Nekretnina nekretnina;
	private final LocalDate datumPocetka;
	private int trajanjeUMesecima;
	private double mesecnaKirija;
	private boolean aktivan;
	
	public UgovorOZakupu(int brojUgovora,Klijent klijent, Nekretnina nekretnina, LocalDate datumPocetka, int trajanjeUMesecima, double mesecnaKirija) {
		if(brojUgovora <= 0) {
			throw new IllegalArgumentException("Broj ugovora ne može biti prazan !");
		}
		
		if(klijent == null) {
			throw new IllegalArgumentException("Polje klijent ne može biti prazno !");
		}
		if(nekretnina == null) {
			
			throw new IllegalArgumentException("Polje nekretnina ne može biti prazno !");
		}
		
		if(datumPocetka == null) {
			throw new IllegalArgumentException("Polje datum početka ne može biti prazno !");
		}
		
		this.brojUgovora = brojUgovora;
		this.klijent = klijent;
		this.nekretnina = nekretnina;
		this.datumPocetka = datumPocetka;
		setTrajanjeUMesecima(trajanjeUMesecima);
		setMesecnaKirija(mesecnaKirija);
		this.aktivan = true;
	
	}
	
	public int getBrojUgovoa() {
		return brojUgovora;
	}
	
	public Klijent getKlijent() {
		return klijent;
	}
	
	public Nekretnina getNekretnina() {
		return nekretnina;
	}
	
	public LocalDate getDatumPocetka() {
		return datumPocetka;
	}
	
	public int getTrajanjeUMesecima() {
		return trajanjeUMesecima;
	}
	
	public void setTrajanjeUMesecima(int trajanjeUMesecima) {
		if(trajanjeUMesecima <= 0) {
			throw new IllegalArgumentException("Tranajne u mesecima mora biti veće od 0 !");
		}
		this.trajanjeUMesecima = trajanjeUMesecima;
	}
	
	public double getMesecnaKirija() {
		return mesecnaKirija;
	}
	
	public void setMesecnaKirija (double mesecnaKirija) {
		if(mesecnaKirija <= 0) {
			throw new IllegalArgumentException("Kirija mora biti veća od 0 !");
		}
		this.mesecnaKirija = mesecnaKirija;
	}
	
	public boolean getAktivan() {
		return aktivan;
	}
	
	public LocalDate getDatumZavrsetka() {
		return datumPocetka.plusMonths(trajanjeUMesecima);
	}
	
	public double izracunajUkupnuCenu() {
		return mesecnaKirija * trajanjeUMesecima;
	}
	
	public void raskiniUgovor() {
		if(!aktivan) {
			throw new IllegalArgumentException("Ugovor je već raskinut !");
		}
		this.aktivan = false;
	}
	
	@Override
	public  String toString() {
		String status;
		if(aktivan) {
			status = "AKTIVAN";
		} else {
			status = "RASKINUT";
		}
		
		return "Ugovor br. " + brojUgovora
				+ "| Klijent: " + klijent.getIme() + " " + klijent.getPrezime()
				+ "| Nekretnina: " + nekretnina
				+ "| Važi " + getDatumPocetka() + " - " + getDatumZavrsetka()
				+ " (" + trajanjeUMesecima + " mes.)"
                + " | Kirija: " + mesecnaKirija
                + " | Ukupna cena: " + izracunajUkupnuCenu()
                + " | Status: " + status;
	}
	
	
}
