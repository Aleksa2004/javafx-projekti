import java.io.*;

public class Korisnik {
	String username;
	PrintWriter out;
	boolean isAdmin;
	
	public Korisnik(String username,PrintWriter out,boolean isAdmin) {
		this.username = username;
		this.out = out;
		this.isAdmin = isAdmin;
	}
}
