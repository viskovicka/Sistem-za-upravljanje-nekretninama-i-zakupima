package sistem;

public class Kuca extends Nekretnina {
	private int brojSpratova;
	private double povrsinaDvorista;
	
	public Kuca(String sifra, String adresa, double povrsina, double mesecniZakup, double povrsinaDvorista, int brojSpratova) {
		super(sifra, adresa, povrsina,mesecniZakup);
		this.povrsinaDvorista = povrsinaDvorista;
		this.brojSpratova = brojSpratova;
		
	}
	
	public double getPovrsinaDvorista() {
		return povrsinaDvorista;
		
	}
	
	public void setPovrsinaDvorista(double povrsinaDvorista) {
		if(povrsinaDvorista >= 0) {
			this.povrsinaDvorista = povrsinaDvorista;
			
		}
	}
	
	public int getBrojSpratova() {
		return brojSpratova;
		
	}

	public void setBrojSpratova(int brojSpratova) {
		if(brojSpratova >= 1) {
			this.brojSpratova = brojSpratova;
		}
	}
	
	@Override
	public double getUkupnaPovrsina() {
		return (getPovrsina() * brojSpratova) + povrsinaDvorista;
		
	}
	
}
