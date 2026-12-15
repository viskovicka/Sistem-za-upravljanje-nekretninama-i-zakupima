package sistem;

public class Nekretnina {
	private String sifra;
	private String adresa;
	private double povrsina;
	private double mesecniZakup;
	private boolean dostupna;
	
	public Nekretnina(String sifra, String adresa, double povrsina, double mesecniZakup) {
		this.sifra = sifra;
		this.adresa = adresa;
		this.povrsina = povrsina;
		this.mesecniZakup = mesecniZakup;
		this.dostupna = true;
	}
	
	public String getSifra() {
		return sifra;
	}
	
	public String getAdresa() {
		return adresa;
	}
	
	public void setAdresa(String adresa) {
		this.adresa = adresa;
	}
	
	public double getPovrsina() {
		return povrsina;
	}
	
	public void setPovrsina(double povrsina) {
		if(povrsina > 0) {
			this.povrsina = povrsina;
		}
	}
	
	public double getUkupnaPovrsina() {
		return povrsina;
		
	}
	
	public double getmesecniZakup() {
		return mesecniZakup;
		
	}
	
	public void setMesecniZakup(double mesecniZakup) {
		if(mesecniZakup >= 0) {
			this.mesecniZakup = mesecniZakup;
			
		}
	}
	
	public boolean isDostupna() {
		return dostupna;
		
	}
	
	public void setDostupna(boolean dostupna) {
		this.dostupna = dostupna;
		
	}
	

}
