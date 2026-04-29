import java.time.LocalDate;

public class Student {
	private int id;
	private String ime;
	private String prezime;
	private String email;
	private int godine;
	private String studij;
	private double prosjek;

	public enum STATUS {
		AKTIVAN, NEAKTIVAN, DIPLOMIRAO
	}

	private STATUS status;
	private LocalDate datum;

	public Student(int id, String ime, String prezime, String email, int godine, String studij, double prosjek,
			Student.STATUS status, LocalDate datum) {
		super();
		this.id = id;
		this.ime = ime;
		this.prezime = prezime;
		this.email = email;
		this.godine = godine;
		this.studij = studij;
		this.prosjek = prosjek;
		this.status = status;
		this.datum = datum;
	}

	public int getId() {
		return id;
	}

	public String getIme() {
		return ime;
	}

	public String getPrezime() {
		return prezime;
	}

	public String getEmail() {
		return email;
	}

	public int getGodine() {
		return godine;
	}

	public String getStudij() {
		return studij;
	}

	public double getProsjek() {
		return prosjek;
	}

	public STATUS getStatus() {
		return status;
	}

	public LocalDate getDatum() {
		return datum;
	}

}
