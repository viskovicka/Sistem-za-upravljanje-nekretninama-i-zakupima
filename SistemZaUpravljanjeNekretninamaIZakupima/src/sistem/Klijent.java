package sistem;

public class Klijent {
	private String jmbg;
	private String ime;
	private String prezime;
	private String telefon;
	private String email;
	
	public Klijent(String jmbg, String ime, String prezime, String telefon, String email) {
		setJmbg(jmbg);
		setIme(ime);
		setPrezime(prezime);
		setTelefon(telefon);
		setEmail(email);
		
	}
	
	public String getJmbg() {
		return jmbg;
	}
	
	public void setJmbg(String jmbg) {
		if(jmbg == null || !jmbg.trim().matches("\\d{13}")) {
			throw new IllegalArgumentException("JMBG mora imati tacno 13 cifara");
		}
		this.jmbg = jmbg.trim();
	}
	
	public String getIme() {
		return ime;
	}
	
	public void setIme(String ime) {
		if(ime == null || ime.trim().isEmpty()) {
			throw new IllegalArgumentException("Polje ime ne može biti pazno !");
		}
		this.ime = ime.trim();
	}
	
	public String getPrezime() {
		return prezime;
	}
	
	public void setPrezime(String prezime) {
		if(prezime == null  || prezime.trim().isEmpty()) {
			throw new IllegalArgumentException("Polje prezime ne momože biti pazno !");
		}
		this.prezime = prezime;
	}
	
	public String getTelefon() {
		return telefon;
	}
	
	public void setTelefon(String telefon) {
		if(telefon == null || !telefon.trim().matches("\\+?\\d{6,15}")) {
			throw new IllegalArgumentException("Neispravan broj telefona !");
		}
		this.telefon = telefon.trim();
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		if(email == null || !email.trim().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
			throw new IllegalArgumentException("Neispravna email adresa !");
		}
		this.email = email.trim();
	}
	
}
