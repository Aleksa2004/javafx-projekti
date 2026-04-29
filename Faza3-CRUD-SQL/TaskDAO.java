import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class TaskDAO {
	
	//sql info
	private static final String URL="jdbc:mysql://localhost:3306/todo_db";
	private static final String USER="root";
	private static final String PASSWORD="Aleksa0645213544";
	
	//konekcija
	private static Connection getConnection() throws SQLException{
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}
	//ucitaj iz taskova
	public static ArrayList<Task> ucitajTaskove(){
		ArrayList<Task> taskovi = new ArrayList<>();
		String sql="select * from tasks";
		
		try(Connection conn = getConnection();
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(sql)){
			
			while(rs.next()) {
				Timestamp timestamp = rs.getTimestamp("vrijeme");
				String naziv = rs.getString("naziv");
				String kategorija = rs.getString("kategorija");
				Task.PRIORITET prioritet = Task.PRIORITET.valueOf(rs.getString("prioritet"));
				boolean cekirano = rs.getBoolean("cekirano");
				
				LocalDateTime vrijeme = timestamp.toLocalDateTime();
				
				Task t = new Task(vrijeme,naziv,kategorija,prioritet,cekirano);
				taskovi.add(t);
				
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return taskovi;
	}
	
	//dodaj novu
	public static void dodajTask(Task t) {
		String sql="insert into tasks (vrijeme,naziv,kategorija,prioritet,cekirano) values (?,?,?,?,?)";
		
		try(Connection conn = getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql)){
			
			pstmt.setTimestamp(1, Timestamp.valueOf(t.getVrijeme()));
			pstmt.setString(2, t.getNaziv());
			pstmt.setString(3, t.getKategorija());
			pstmt.setString(4, t.getPrioritet().name());
			pstmt.setBoolean(5, t.getCekirano());
			
			pstmt.executeUpdate();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	//izmijeni task
	public static void izmijeniTaskove(Task t) {
		String sql="update tasks set vrijeme=?,naziv=?,kategorija=?,prioritet=?,cekirano=? where id=?";
		
		try(Connection conn = getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql)){
			
			pstmt.setTimestamp(1, Timestamp.valueOf(t.getVrijeme()));
			pstmt.setString(2, t.getNaziv());
			pstmt.setString(3, t.getKategorija());
			pstmt.setString(4, t.getPrioritet().name());
			pstmt.setBoolean(5, t.getCekirano());
			pstmt.setInt(6, t.getId());
			pstmt.executeUpdate();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	//obrisi prema prioritetu
	public static void obrisiPrioritet(Task.PRIORITET p) {
		String sql="delete from tasks where prioritet=?";
		
		try(Connection conn = getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql)){
			
			pstmt.setString(1, p.name());
			
			pstmt.executeUpdate();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
				
	}
	//obrisi sve taskove
	public static void obrisiSve() {
		String sql="delete from tasks";
		
		try(Connection conn = getConnection();
			Statement stmt = conn.createStatement()){
			
			stmt.executeUpdate(sql);
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
