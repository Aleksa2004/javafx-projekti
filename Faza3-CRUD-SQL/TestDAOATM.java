import java.util.ArrayList;

public class TestDAOATM {
    
    public static void main(String[] args) {
        
        System.out.println(" TEST 1: Učitavanje transakcija iz baze...\n");
        
        // Učitaj transakcije
        ArrayList<Transakcija> transakcije = TransakcijaDAO.ucitajTransakcijeList();
        
        // Ispiši koliko ih ima
        System.out.println(" Učitano " + transakcije.size() + " transakcija:\n");
        
        // Ispiši svaku
        for (Transakcija t : transakcije) {
            System.out.println("- " + t.getTip() + " | " + t.getIznos() + " KM | " + t.getVrijeme());
        }
    }
}
