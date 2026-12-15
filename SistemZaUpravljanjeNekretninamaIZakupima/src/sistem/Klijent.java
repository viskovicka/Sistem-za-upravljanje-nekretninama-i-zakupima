package sistem;

public class Klijent {
	private String jmbg;
	private String ime;
	private String prezime;
	private String telefon;
	private String email;
	
	public Klijent(String jmbg, String ime, String prezime, String telefon, String email) {
		this.jmbg = jmbg;
		this.ime = ime;
		this.prezime = prezime;
		this.telefon = telefon;
		this.email = email;
		
	}
	
	public String getJmbg() {
		return jmbg;
	}
	
	public String getIme() {
		return ime;
	}
	
	public void setIme(String ime) {
		this.ime = ime;
	}
	
	public String getPrezime() {
		return prezime;
	}
	
	public void setPrezime(String prezime) {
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
		if(email == null || !email.trim().matches("[^@\\\\s]+@[^@\\\\s]+\\\\.[^@\\\\s]+")) {
			throw new IllegalArgumentException("Neispravna email adresa !");
		}
		this.email = email.trim();
	}
	
}
