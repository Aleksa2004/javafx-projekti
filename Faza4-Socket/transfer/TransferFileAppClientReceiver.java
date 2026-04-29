import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.*;

public class TransferFileAppClientReceiver extends Application{
	private Label status = new Label("Status");
	
	public static void main(String[] args) {
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		Thread nit = new Thread(() -> {
			try {
				Socket socket = new Socket("localhost",12345);
				DataInputStream dis = new DataInputStream(socket.getInputStream());
				String imeFajla = dis.readUTF();
				long velicina = dis.readLong();
				FileOutputStream fos = new FileOutputStream(imeFajla);
				byte[] buffer = new byte[4096];
				int procitano;
				while((procitano = dis.read(buffer)) !=-1) {
					fos.write(buffer,0,procitano);
					Platform.runLater(() -> status.setText("Fajl primljen: " + imeFajla));
				}
				fos.close();
			}catch(IOException e) {
				e.printStackTrace();
			}
		});
		nit.setDaemon(true);
		nit.start();
		
		Scene s = new Scene(new VBox(status),300,100);
		stage.setScene(s);
		stage.setTitle("Reciever");
		stage.show();
	}
}
