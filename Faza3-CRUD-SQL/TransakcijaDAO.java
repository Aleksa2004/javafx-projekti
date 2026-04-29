import java.sql.*;
import java.time.LocalDateTime;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.ArrayList;


public class TransakcijaDAO {
	
	//sql info
	private static final String URL ="jdbc:mysql://localhost:3306/atm_db";
	private static final String USER = "root";
	private static final String PASSWORD = "Aleksa0645213544";
	
	//konekcija
	private static Connection getConnection() throws SQLException{
		return DriverManager.getConnection(URL,USER,PASSWORD);
	}
	// NOVA METODA - vraća ArrayList umjesto ObservableList
	public static ArrayList<Transakcija> ucitajTransakcijeList() {
	    ArrayList<Transakcija> transakcije = new ArrayList<>();
	    String sql = "SELECT * FROM transakcije";
	    
	    try (Connection conn = getConnection();
	         Statement stmt = conn.createStatement();
	         ResultSet rs = stmt.executeQuery(sql)) {
	        
	        while (rs.next()) {
	            String tip = rs.getString("tip");
	            double iznos = rs.getDouble("iznos");
	            Timestamp timestamp = rs.getTimestamp("vrijeme");
	            
	            LocalDateTime vrijeme = timestamp.toLocalDateTime();
	            
	            Transakcija t = new Transakcija(vrijeme, tip, iznos);
	            transakcije.add(t);
	        }
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    
	    return transakcije;
	}
	//ucitaj sve transakcije
	public static ObservableList<Transakcija> ucitajTransakcije(){
		ObservableList<Transakcija> transakcije = FXCollections.observableArrayList();
		String sql = "SELECT * FROM transakcije";
		
		try(Connection conn = getConnection();
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(sql)){
				
			while(rs.next()) {
				String tip = rs.getString("tip");
				double iznos = rs.getDouble("iznos");
				Timestamp timestamp = rs.getTimestamp("vrijeme");
		
				
				//konvertovanje timestamp u localdatetime
				LocalDateTime vrijeme = timestamp.toLocalDateTime();
				
				Transakcija t = new Transakcija(vrijeme,tip,iznos);
				transakcije.add(t);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return transakcije;
	}
	//dodaj novu transakciju
	public static void dodajTransakciju(Transakcija t) {
		String sql = "INSERT INTO transakcije (tip,vrijeme,iznos) values (?,?,?)";
		
		
		try(Connection conn = getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql)){
			
			pstmt.setString(1,t.getTip());
			pstmt.setTimestamp(2, Timestamp.valueOf(t.getVrijeme()));
			
			pstmt.setDouble(3, t.getIznos());
			
			pstmt.executeUpdate();
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}
	//  OBRIŠI SVE TRANSAKCIJE
    public static void obrisiSve() {
        String sql = "DELETE FROM transakcije";
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.executeUpdate(sql);
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

