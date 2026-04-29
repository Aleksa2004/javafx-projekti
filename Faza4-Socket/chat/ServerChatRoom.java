import java.io.*;
import java.net.*;
import java.util.*;

public class ServerChatRoom {
	static List<PrintWriter> klijenti = new ArrayList<>();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			ServerSocket server = new ServerSocket(12345);
			System.out.println("Server pokrenut...");

			while (true) {
				Socket socket = server.accept();

				// nova nit za klijenta
				Thread nit = new Thread(() -> {
					PrintWriter out = null;
					try {
						BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
						out = new PrintWriter(socket.getOutputStream(), true);
						klijenti.add(out);
						// username
						String username = in.readLine();
						System.out.println(username + " se povezao");
						broadcast(username + " se pridruzio chati!", out);

						String poruka;
						while ((poruka = in.readLine()) != null) {
							System.out.println("Primljeno: " + poruka);
							broadcast(username + ": " + poruka, out);

						}
					} catch (IOException e) {
						e.printStackTrace();
					} finally {
						klijenti.remove(out);
					}
				});
				nit.start();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	// salje poruku svim klijentima osim posiljaoca
	static void broadcast(String poruka, PrintWriter posiljalac) {
		for (PrintWriter klijent : klijenti) {
			if (klijent != posiljalac) {
				klijent.println(poruka);
			}
		}
	}

}
