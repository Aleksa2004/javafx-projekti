import java.time.LocalDate;

public class Iznajmljivanje {
	private int id;
	private Knjiga knjiga;
	private Clan clan;
	private LocalDate datumIznajmljivanja;
	private LocalDate rokVracanja;
	private boolean vraceno;// true - vraceno ,false -aktivno

	public Iznajmljivanje(int id, Knjiga knjiga, Clan clan, LocalDate datumIznajmljivanja, LocalDate rokVracanja,
			boolean vraceno) {
		super();
		this.id = id;
		this.knjiga = knjiga;
		this.clan = clan;
		this.datumIznajmljivanja = datumIznajmljivanja;
		this.rokVracanja = rokVracanja;
		this.vraceno = vraceno;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Knjiga getKnjiga() {
		return knjiga;
	}

	public void setKnjiga(Knjiga knjiga) {
		this.knjiga = knjiga;
	}

	public Clan getClan() {
		return clan;
	}

	public void setClan(Clan clan) {
		this.clan = clan;
	}

	public LocalDate getDatumIznajmljivanja() {
		return datumIznajmljivanja;
	}

	public void setDatumIznajmljivanja(LocalDate datumIznajmljivanja) {
		this.datumIznajmljivanja = datumIznajmljivanja;
	}

	public LocalDate getRokVracanja() {
		return rokVracanja;
	}

	public void setRokVracanja(LocalDate rokVracanja) {
		this.rokVracanja = rokVracanja;
	}

	public boolean isVraceno() {
		return vraceno;
	}

	public void setVraceno(boolean vraceno) {
		this.vraceno = vraceno;
	}

	public String toString() {
		return knjiga.getNaslov() + " - " + clan.getIme() + " " + clan.getPrezime();
	}
}
