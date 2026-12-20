package sistem;

public class Kuca extends Nekretnina {
	private int brojSpratova;
	private double povrsinaDvorista;
	
	public Kuca(String sifra, String adresa, double povrsina, double mesecniZakup, double povrsinaDvorista, int brojSpratova) {
		super(sifra, adresa, povrsina,mesecniZakup);
		setPovrsinaDvorista(povrsinaDvorista);
		setBrojSpratova(brojSpratova);		
	}
	
	public double getPovrsinaDvorista() {
		return povrsinaDvorista;
		
	}
	
	public void setPovrsinaDvorista(double povrsinaDvorista) {
		if (povrsinaDvorista < 0) {
			throw new IllegalArgumentException("Površina dvorišta ne može biti negativna!");
		}		
		this.povrsinaDvorista = povrsinaDvorista;
			
		
	}
	
	public int getBrojSpratova() {
		return brojSpratova;
		
	}

	public void setBrojSpratova(int brojSpratova) {
		if (brojSpratova < 1) {
			throw new IllegalArgumentException("Kuća mora imati bar 1 sprat!");
		}			
		this.brojSpratova = brojSpratova;
		
	}
	
	@Override
	public double getUkupnaPovrsina() {
		return (getPovrsina() * brojSpratova) + povrsinaDvorista;
		
	}
	
}
