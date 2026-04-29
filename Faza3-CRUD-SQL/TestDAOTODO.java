import java.util.ArrayList;

public class TestDAOTODO {
	public static void main(String[] args) {
		
		System.out.println("Ucitavanje...");
		//ucitaj
		ArrayList<Task> taskovi = TaskDAO.ucitajTaskove();
		
		//ispisi
		System.out.println("Ucitano " + taskovi.size() + "taskova");
		
		//svaka
		for(Task t : taskovi) {
			System.out.println("- " + t.getVrijeme() + "|" + t.getNaziv() + "|" + t.getKategorija() + "|" + t.getPrioritet() + "|" +t.getCekirano() +" -");
		}
		
	}
}
