
public class Knjiga {
	private int id;
	private String naslov;
	private String autor;
	private String zanr;
	private int godina;
	private boolean dostupna;

	public Knjiga(int id, String naslov, String autor, String zanr, int godina, boolean dostupna) {
		super();
		this.id = id;
		this.naslov = naslov;
		this.autor = autor;
		this.zanr = zanr;
		this.godina = godina;
		this.dostupna = dostupna;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNaslov() {
		return naslov;
	}

	public void setNaslov(String naslov) {
		this.naslov = naslov;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public String getZanr() {
		return zanr;
	}

	public void setZanr(String zanr) {
		this.zanr = zanr;
	}

	public int getGodina() {
		return godina;
	}

	public void setGodina(int godina) {
		this.godina = godina;
	}

	public boolean isDostupna() {
		return dostupna;
	}

	public void setDostupna(boolean dostupna) {
		this.dostupna = dostupna;
	}

	public String toString() {
		return naslov + " - " + autor;
	}
}
