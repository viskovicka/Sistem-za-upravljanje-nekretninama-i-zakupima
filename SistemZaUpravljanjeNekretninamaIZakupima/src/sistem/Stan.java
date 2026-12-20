package sistem;

public class Stan extends Nekretnina {
	
	private int sprat;
	private boolean imaLift;
	private double povrsinaTerase;
	
	public Stan(String sifra, String adresa, double povrsina, double mesecniZakup, int sprat, boolean imaLift, double povrsinaTerase ) {
		super(sifra, adresa, povrsina, mesecniZakup);
		this.sprat = sprat;
		this.imaLift = imaLift;
		setPovrsinaTerase(povrsinaTerase);		
	}
	
	public int getSprat() {
		return sprat;
		
	}

	public void setSprat(int sprat) {
		this.sprat = sprat;
		
	}
	
	public boolean isImaLift() {
		return imaLift;
		
	}
	
	public void setImaLift(boolean imaLift) {
		this.imaLift = imaLift;
		
	}
	
	public double getPovrsinaTerase() {
		return povrsinaTerase;
	}
	
	public void setPovrsinaTerase(double povrsinaTerase) {
		if (povrsinaTerase < 0) {
			throw new IllegalArgumentException("Površina terase ne može biti negativna!");
		}
		this.povrsinaTerase = povrsinaTerase;
		
	}
	
	@Override
	public double getUkupnaPovrsina() {
		return getPovrsina() + povrsinaTerase;
	}
	
}
