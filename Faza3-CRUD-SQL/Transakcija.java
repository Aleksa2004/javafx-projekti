import java.time.LocalDateTime;

public class Transakcija {
	private String tip;
	private LocalDateTime vrijeme;
	private double iznos;
	public String getTip() {
		return tip;
	}
	public LocalDateTime getVrijeme() {
		return vrijeme;
	}
	public double getIznos() {
		return iznos;
	}
	public Transakcija(LocalDateTime vrijeme,String tip, double iznos) {
		super();
		this.vrijeme = vrijeme;
		this.tip = tip;
		this.iznos = iznos;
	}
	
}
