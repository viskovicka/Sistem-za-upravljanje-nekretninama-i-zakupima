package sistem;

public abstract class Nekretnina implements Iznajmljivo {
	private String sifra;
	private String adresa;
	private double povrsina;
	private double mesecniZakup;
	private boolean dostupna;
	
	public Nekretnina(String sifra, String adresa, double povrsina, double mesecniZakup) {
		if (sifra == null || sifra.trim().isEmpty()) {
			throw new IllegalArgumentException("Šifra ne može biti prazna!");
		}
		if (adresa == null || adresa.trim().isEmpty()) {
			throw new IllegalArgumentException("Adresa ne može biti prazna!");
		}
		this.sifra = sifra.trim();
		setAdresa(adresa);
		setPovrsina(povrsina);
		setMesecniZakup(mesecniZakup);
		this.dostupna = true;
	}
	
	public String getSifra() {
		return sifra;
	}
	
	public String getAdresa() {
		return adresa;
	}
	
	public void setAdresa(String adresa) {
		if(adresa == null || adresa.trim().isEmpty()) {
			throw new IllegalArgumentException("Polje adresa ne može biti prazna!");
		}
		this.adresa = adresa;
	}
	
	public double getPovrsina() {
		return povrsina;
	}
	
	public void setPovrsina(double povrsina) {
		if (povrsina <= 0) {
			throw new IllegalArgumentException("Površina mora biti veća od 0!");
		}
		this.povrsina = povrsina;
		
	}
	
	public double getUkupnaPovrsina() {
		return povrsina;
		
	}
	
	public double getMesecniZakup() {
		return mesecniZakup;
		
	}
	
	public void setMesecniZakup(double mesecniZakup) {
		if (mesecniZakup <= 0) {
			throw new IllegalArgumentException("Mesečni zakup mora biti veći od 0!");
		}
		this.mesecniZakup = mesecniZakup;
			
		}
	
	
	public boolean isDostupna() {
		return dostupna;
		
	}
	
	public void setDostupna(boolean dostupna) {
		this.dostupna = dostupna;
		
	}
	

}
