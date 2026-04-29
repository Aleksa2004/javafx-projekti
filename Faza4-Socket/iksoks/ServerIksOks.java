import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ServerIksOks {
	static List<PrintWriter> klijenti = new ArrayList<>();
	static String[] tabla = new String[9];
	static boolean xNaRedu = true;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			for (int i = 0; i < 9; i++) {
				tabla[i] = "";
			}
			ServerSocket server = new ServerSocket(12345);
			System.out.println("Server pokrenut");

			while (true) {
				Socket socket = server.accept();
				if (klijenti.size() == 2) {
					PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
					out.println("Server je pun");
					socket.close();
					continue;
				}

				Thread nit = new Thread(() -> {
					PrintWriter out = null;

					try {
						BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
						out = new PrintWriter(socket.getOutputStream(), true);

						// server sam podijeli simbol
						String simbol = klijenti.size() == 0 ? "X" : "O";
						klijenti.add(out);

						out.println("TI SI: " + simbol);

						String poruka;
						while ((poruka = in.readLine()) != null) {

							if ((simbol.equals("X") && xNaRedu) || (simbol.equals("O") && !xNaRedu)) {
								int pozicija = Integer.parseInt(poruka);

								if (tabla[pozicija].isEmpty()) {
									tabla[pozicija] = simbol;
									// promijeni red
									xNaRedu = !xNaRedu;

									String stanje = String.join(",", tabla);
									broadcast(stanje);

									if (provjeriPobjednika(simbol)) {
										break;
									}
								}
							}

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

	static void broadcast(String stanje) {
		for (PrintWriter klijent : klijenti) {
			klijent.println(stanje);
		}
	}

	static boolean provjeriPobjednika(String simbol) {
		int[][] kombinacije = { { 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 }, // redovi
				{ 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 }, // kolone
				{ 0, 4, 8 }, { 2, 4, 6 } // dijagonale
		};

		for (int[] k : kombinacije) {
			if (tabla[k[0]] != null && tabla[k[0]].equals(simbol) && tabla[k[1]].equals(simbol)
					&& tabla[k[2]].equals(simbol)) {
				broadcast("POBJEDNIK:" + simbol);
				return true;
			}
		}
		return false;
	}

}
