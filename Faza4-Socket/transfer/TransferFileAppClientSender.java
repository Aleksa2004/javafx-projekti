import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.net.*;
public class TransferFileAppClientSender extends Application{
	private Button fileBtn = new Button("Izaberi fajl");
	private Button posaljiBtn = new Button("Posalji");
	private Label status = new Label("Status");
	private File odabraniFajl = null;
	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		
		HBox hbox = new HBox(10,fileBtn,posaljiBtn);
		VBox vbox = new VBox(10,status,hbox);
		vbox.setPadding(new Insets(10));
		
		fileBtn.setOnAction(e -> {
			FileChooser fileChooser = new FileChooser();
			fileChooser.setTitle("Odaberi fajl");
			odabraniFajl = fileChooser.showOpenDialog(stage);
			status.setText(odabraniFajl.getName());
		});
		posaljiBtn.setOnAction(e ->{
			try {
				Socket socket = new Socket("localhost",12345);
				DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
				dos.writeUTF(odabraniFajl.getName());
				dos.writeLong(odabraniFajl.length());
				FileInputStream fis = new FileInputStream(odabraniFajl);
				byte[] buffer = new byte[4096];
				int procitano;
				while((procitano = fis.read(buffer)) != -1) {
					dos.write(buffer,0,procitano);
				}
				fis.close();
			}catch(IOException a) {
				a.printStackTrace();
			}

		});
		Scene s = new Scene(vbox);
		stage.setScene(s);
		stage.setTitle("TRANSFER FILE APP");
		stage.show();
	}
}
