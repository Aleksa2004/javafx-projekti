import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import java.net.*;
import java.io.*;

public class IksOksClient extends Application {
	private Button[][] tabla = new Button[3][3];
	private Label status = new Label("Status");
	private PrintWriter out;
	private String mojSimbol = "";

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		BorderPane bp = new BorderPane();
		bp.setPadding(new Insets(10));

		bp.setCenter(center());
		bp.setTop(top());

		poveziSe();
		Scene s = new Scene(bp);
		stage.setScene(s);
		stage.setTitle("IKS OKS SERVER");
		stage.show();

	}

	private void poveziSe() {
		// TODO Auto-generated method stub
		try {
			Socket socket = new Socket("localhost", 12345);
			out = new PrintWriter(socket.getOutputStream(), true);

			// nit za primanje poruka
			Thread primi = new Thread(() -> {
				try {
					BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
					String poruka;
					while ((poruka = in.readLine()) != null) {
						final String a = poruka;
						Platform.runLater(() -> {
							if (a.startsWith("TI SI:")) {
								mojSimbol = a.split(" ")[2];
								status.setText("Ti si: " + mojSimbol);
							} else if (a.startsWith("POBJEDINIK")) {
								status.setText(a);
							} else {
								String[] polja = a.split(",", -1);
								for (int i = 0; i < 3; i++) {
									for (int j = 0; j < 3; j++) {
										String vrijednost = polja[i * 3 + j];
										tabla[i][j].setText(vrijednost);
									}
								}
							}
						});
					}
				} catch (IOException e) {
					Platform.runLater(() -> {
						status.setText("Veza prekinuta");
					});
				}
			});
			primi.setDaemon(true);
			primi.start();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private Node top() {
		// TODO Auto-generated method stub
		return status;
	}

	private GridPane center() {
		// TODO Auto-generated method stub
		GridPane gp = new GridPane();

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				tabla[i][j] = new Button(String.valueOf(""));
				int index = i * 3 + j;
				int red = i;
				int col = j;
				tabla[i][j].setOnAction(e -> {
					if (out != null && tabla[red][col].getText().isEmpty()) {
						out.println(index);
					}
				});
				tabla[i][j].setPrefSize(100, 100);
				gp.add(tabla[i][j], j, i);
			}
		}
		return gp;
	}

	public static void main(String[] args) {
		launch();
	}

}
