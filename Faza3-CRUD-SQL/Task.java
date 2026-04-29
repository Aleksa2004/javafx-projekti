import java.time.LocalDateTime;

public class Task {
	private int id;
	private LocalDateTime vrijeme;
	private String naziv;

	public enum PRIORITET {
		VISOK, SREDNJI, NIZAK;
	}

	private PRIORITET prioritet;
	private String kategorija;
	private boolean cekirano;
	public Task(LocalDateTime vrijeme, String naziv, String kategorija, PRIORITET prioritet,boolean cekirano) {
		super();
		this.id=0;
		this.vrijeme = vrijeme;
		this.naziv = naziv;
		this.kategorija = kategorija;
		this.prioritet = prioritet;
		this.cekirano=cekirano;
	}
	public int getId() {
		return id;
	}

	public LocalDateTime getVrijeme() {
		return vrijeme;
	}

	public String getNaziv() {
		return naziv;
	}

	public String getKategorija() {
		return kategorija;
	}

	public PRIORITET getPrioritet() {
		return prioritet;
	}
	public boolean getCekirano() {
		return cekirano;
	}
	public void setCekirano(boolean cekirano) {
		this.cekirano=cekirano;
	}

}
