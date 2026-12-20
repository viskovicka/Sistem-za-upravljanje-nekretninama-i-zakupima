package sistem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Agencija {
	private final String naziv;
	private final List<Klijent> klijenti = new ArrayList<>();
	private final List<Nekretnina> nekretnine = new ArrayList<>();
	private final List<UgovorOZakupu> ugovori = new ArrayList<>();
	private int sledeciBrojUgovora = 1;
	
	public Agencija(String naziv) {
		if(naziv == null || naziv.trim().isEmpty()) {
			throw new IllegalArgumentException("Naziv agencije ne može biti prazan !");
		}
		this.naziv = naziv.trim();
	}
	
	
	public String getNaziv() {
		return naziv;
	}
	
	public void dodajNekretninu(Nekretnina nekretnina) {
		if(nekretnina == null) {
			throw new IllegalArgumentException("Polje nekretnina ne može biti prazno !");
		}
		if(!nekretnine.contains(nekretnina)) {
			nekretnine.add(nekretnina);
		}
	}
	
	public void dodajKlijenta(Klijent klijent) {
		if(klijent == null) {
			throw new IllegalArgumentException("Polje klijent ne može biti prazno !");
		}
		if(!klijenti.contains(klijent)) {
			klijenti.add(klijent);
		}
	}
	
	
	public boolean daLiJeNekretninaSlobodna(Nekretnina nekretnina) {
		if(nekretnina == null) {
			return false;
		}
		for (UgovorOZakupu ugovor : ugovori) {
			if(ugovor.getAktivan() && nekretnina.equals(ugovor.getNekretnina())) {
				return false;
			}
		}
		return true;
	}
	
	public UgovorOZakupu sklopiUgovor(Klijent klijent, Nekretnina nekretnina, LocalDate datumPocetka, int trajanjeUMesecima, double mesecnaKirija ) {
		if(klijent == null || !klijenti.contains(klijent)) {
			throw new IllegalArgumentException("Klijent mora biti registrovan u agenciji.");
		}
		if(nekretnina == null || !nekretnine.contains(nekretnina)) {
			throw new IllegalArgumentException("Nekretnina mora biti registrovana u agenciji.");
		}
		if(!daLiJeNekretninaSlobodna(nekretnina)) {
			throw new IllegalArgumentException("Nekretnina je već pod aktivnim ugovorom.");
		}
		
		int brojUgovora = sledeciBrojUgovora++;
		UgovorOZakupu ugovor = new UgovorOZakupu(brojUgovora, klijent, nekretnina, datumPocetka, trajanjeUMesecima, mesecnaKirija);
		ugovori.add(ugovor);
		return ugovor;	
	}
	
	public void raskiniUgovor(int brojUgovora) {
		UgovorOZakupu ugovor = pronadjiUgovorPoBroju(brojUgovora);
		if(ugovor == null) {
			throw new IllegalArgumentException("Ugovor br. " + brojUgovora + "ne postoji.");
		}
		ugovor.raskiniUgovor();
	}
	
	public UgovorOZakupu pronadjiUgovorPoBroju(int brojUgovora) {
		for(UgovorOZakupu ugovor : ugovori) {
			if(ugovor.getBrojUgovoa() == brojUgovora) {
				return ugovor;
			}
		}
		return null;
	}
	
	public List<Nekretnina> getSlobodneNekretnine(){
		List<Nekretnina> slobodne =  new ArrayList<>();
		for(Nekretnina nekretnina : nekretnine) {
			if(daLiJeNekretninaSlobodna(nekretnina)) {
				slobodne.add(nekretnina);
			}
		}
		return slobodne;
	}
	
	public List<UgovorOZakupu> getAktivniUgovori() {
		List<UgovorOZakupu> aktivni = new ArrayList<>();
		for(UgovorOZakupu ugovor : ugovori) {
			if(ugovor.getAktivan()) {
				aktivni.add(ugovor);
			}
		}
		return aktivni;
	}
	
	public double izracunajUkupanMesecniprihod() {
		double suma = 0.0;
		for(UgovorOZakupu ugovor : ugovori) {
			if(ugovor.getAktivan()) {
				suma +=  ugovor.getMesecnaKirija();
			}
		}
		return suma;
	}
	
	public List<Nekretnina> getNekretnine() {
		return Collections.unmodifiableList(nekretnine);
	}
	
	public List<Klijent> getKlijenti() {
		return Collections.unmodifiableList(klijenti);
	}
	
	public List<UgovorOZakupu> getUgovori() {
		return Collections.unmodifiableList(ugovori);
	}
	
}