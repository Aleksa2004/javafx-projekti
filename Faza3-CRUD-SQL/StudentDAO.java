import java.sql.*;
import java.util.ArrayList;

public class StudentDAO {

	private static final String URL = "jdbc:mysql://localhost:3306/todo_db";
	private static final String USER = "root";
	private static final String PASSWORD = "Aleksa0645213544";

	private static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}

	public static ArrayList<Student> filtrirajStudente(String pretraga, String status, String studij, double minProsjek,
			double maxProsjek) {
		ArrayList<Student> lista = new ArrayList<>();

		String sql = "select * from studnet where "
				+ "(lower(ime) like ? or lower(prezime) like ? or lower(email) like ?)"
				+ "and (? = 'SVI' or status = ?)" + "and (? = 'SVI' or studij = ?) " + "and prosjek between ? and ?";
		try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
			String like = "%" + pretraga.toLowerCase() + "%";

			pstmt.setString(1, like);
			pstmt.setString(2, like);
			pstmt.setString(3, like);

			pstmt.setString(4, status);
			pstmt.setString(5, status);

			pstmt.setString(6, studij);
			pstmt.setString(7, studij);

			pstmt.setDouble(8, minProsjek);
			pstmt.setDouble(9, maxProsjek);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				int id = rs.getInt("id");
				String ime = rs.getString("ime");
				String prezime = rs.getString("prezime");
				String email = rs.getString("email");
				int godine = rs.getInt("godine");
				String studijDB = rs.getString("studij");
				double prosjek = rs.getDouble("prosjek");
				
				Student.STATUS st = Student.STATUS .valueOf(rs.getString("status"));
				java.time.LocalDate datum = rs.getDate("datum").toLocalDate();
				
	            Student s = new Student(id, ime, prezime, email, godine, studijDB, prosjek, st, datum);
	            lista.add(s);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lista;
	}

	private static void obrisiSve() {
		String sql = "delete from student";

		try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {

			stmt.executeUpdate(sql);

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	//itd iste metode su svakako
}
