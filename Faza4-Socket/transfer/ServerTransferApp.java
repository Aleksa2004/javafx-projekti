import java.io.*;
import java.net.*;
public class ServerTransferApp {
	static DataOutputStream reciver = null;
	static DataOutputStream sender = null;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			ServerSocket server = new ServerSocket(12345);
			System.out.println("Server pokrenut");
			
			while(true) {
				Socket socket = server.accept();
				DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
				DataInputStream dis = new DataInputStream(socket.getInputStream());
				
				if(reciver == null) {
					reciver = dos;
					System.out.println("Receiver povezan ,ceka fajl");
				}else {
					sender = dos;
					System.out.println("Sednder povezan");
					Thread nitSender = new Thread(() -> {
						try {
							//treba da salje ime fajla,velicinu i bajtove
							//fajl
							String  imeFajla = dis.readUTF();
							reciver.writeUTF(imeFajla);
							//velicina
							long velicina = dis.readLong();
							reciver.writeLong(velicina);
							//bajtovi
							byte[] buffer = new byte[4096];
							int procitano;
							while((procitano = dis.read(buffer)) !=-1) {
								reciver.write(buffer,0,procitano);
							}
						}catch(Exception e) {
							e.printStackTrace();
						}
					});
					nitSender.start();
				}
				
			}
		}catch(IOException e) {
			e.printStackTrace();
		}
	}

}
