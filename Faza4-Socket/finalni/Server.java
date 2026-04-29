import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Server {
	static List<Korisnik> korisnici = new ArrayList<>();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			ServerSocket server = new ServerSocket(12345);
			System.out.println("Server se pokrenuo...");

			while (true) {
				Socket socket = server.accept();

				Thread nit = new Thread(() -> {
					Korisnik korisnik = null;
					String username = null;
					try {
						BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
						PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
						username = in.readLine();
						System.out.println(username + " se povezao");
						// korisnici.isEmpty vraca true ako je lista prazna,znaci prvi korisnik dobija
						// true ostali false
						boolean isAdmin = korisnici.isEmpty();
						korisnik = new Korisnik(username, out, isAdmin);
						korisnici.add(korisnik);
						broadcastLista();
						broadcast("SYSTEM:" + username + " se pridruzio chatu!");

						String poruka;
						while ((poruka = in.readLine()) != null) {
							System.out.println("Primljeno " + poruka);
							if (poruka.startsWith("@")) {

								String[] dijelovi = poruka.split(" ", 2);
								String primalac = dijelovi[0].substring(1);// ulonimo @
								String privatnaPoruka = dijelovi[1];
								boolean pronadjen = false;
								for (Korisnik k : korisnici) {
									if (k.username.equals(primalac)) {
										String timestamp = LocalTime.now()
												.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
										k.out.println("[" + timestamp + "] (PRIVATE) " + korisnik.username + ": "
												+ privatnaPoruka);

										pronadjen = true;
										break;
									}
								}
								if (!pronadjen) {
									for (Korisnik k : korisnici) {
										if (k.username.equals(username)) {
											k.out.println("Korisnik " + primalac + " ne postoji");
										}
									}
								}
							} else if (poruka.startsWith("!kick") && korisnik.isAdmin) {
								String primalac = poruka.split(" ")[1];
								for (Korisnik k : korisnici) {
									if (k.username.equals(primalac)) {
										k.out.println("KICKED");
										korisnici.remove(k);
										broadcastLista();
										break;
									}
								}
								broadcast("SYSTEM:" + primalac + " je kickan");
							} else if (poruka.startsWith("!rename") && korisnik.isAdmin) {
								String[] dijelovi = poruka.split(" ");
								String stariUsername = dijelovi[1];
								String noviUsername = dijelovi[2];

								boolean pronadjen = false;

								for (Korisnik k : korisnici) {
									if (k.username.equals(stariUsername)) {
										k.username = noviUsername;
										broadcastLista();
										broadcast("SYSTEM:" + stariUsername + " je preimenovan u " + noviUsername);
										pronadjen = true;
										break;
									}
								}
								if (!pronadjen) {
									korisnik.out.println("Korisnik " + stariUsername + " ne postoji");
								}

							} else if (poruka.startsWith("!kick") && !korisnik.isAdmin) {
								korisnik.out.println("Nemate admin privilegije");
							} else if (poruka.startsWith("TYPING:")) {
								posaljiSvima(poruka);
							} else if (poruka.startsWith("STOPTYPING:")) {
								posaljiSvima(poruka);
							} else {
								broadcast(korisnik.username + ": " + poruka);
							}
						}
					} catch (IOException e) {
						e.printStackTrace();
					} finally {
						try {
							socket.close();
						} catch (IOException e) {
							e.printStackTrace();
						}
						korisnici.remove(korisnik);
						broadcastLista();
						if (username != null) {
							broadcast("SYSTEM:" + korisnik.username + " je napustio chat");
						}

					}
				});
				nit.start();
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	static void broadcast(String poruka) {
		String timestamp = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
		for (Korisnik k : korisnici) {
			k.out.println("[" + timestamp + "]" + poruka);
		}
	}

	static void broadcastLista() {
		String lista = korisnici.stream().map(k -> k.username).collect(Collectors.joining(","));
		posaljiSvima("LISTA:" + lista);
	}

	static void posaljiSvima(String poruka) {
		for (Korisnik k : korisnici) {
			k.out.println(poruka);
		}
	}

}
