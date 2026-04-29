import java.time.LocalDate;

public class Clan {
	private int id;
	private String ime;
	private String prezime;
	private String email;
	private LocalDate datumUclanjenja;

	public Clan(int id, String ime, String prezime, String email, LocalDate datumUclanjenja) {
		super();
		this.id = id;
		this.ime = ime;
		this.prezime = prezime;
		this.email = email;
		this.datumUclanjenja = datumUclanjenja;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDate getDatumUclanjenja() {
		return datumUclanjenja;
	}

	public void setDatumUclanjenja(LocalDate datumUclanjenja) {
		this.datumUclanjenja = datumUclanjenja;
	}

	public String toString() {
		return ime + " " + prezime;
	}
}
