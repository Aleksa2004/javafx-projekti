import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ChatRoom_ClientApp extends Application {
	private TextArea chatArea;
	private TextField porukaField;
	private TextField usernameField;
	private Button poveziBtn;
	private Button posaljiBtn;

	private PrintWriter out;
	private String username;

	public static void main(String[] args) {
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		chatArea = new TextArea();
		chatArea.setEditable(false);
		chatArea.setPrefHeight(400);

		// username red
		usernameField = new TextField();
		usernameField.setPromptText("Upisi username");
		poveziBtn = new Button("Povezi se");

		HBox usernameRed = new HBox(10, usernameField, poveziBtn);
		usernameField.setMaxWidth(Double.MAX_VALUE);
		HBox.setHgrow(usernameField, Priority.ALWAYS);

		// poruka red
		porukaField = new TextField();
		porukaField.setPromptText("Upisi poruku");
		porukaField.setDisable(true);
		posaljiBtn = new Button("Posalji");
		posaljiBtn.setDisable(true);

		HBox porukaRed = new HBox(10, porukaField, posaljiBtn);
		porukaField.setMaxWidth(Double.MAX_VALUE);
		HBox.setHgrow(porukaField, Priority.ALWAYS);

		VBox root = new VBox(10, chatArea, usernameRed, porukaRed);
		root.setPadding(new Insets(10));

		poveziBtn.setOnAction(e -> poveziSe());
		posaljiBtn.setOnAction(e -> posaljiPoruku());
		porukaField.setOnAction(e -> posaljiPoruku());

		Scene s = new Scene(root, 500, 550);
		stage.setTitle("Simple Chat Room");
		stage.setScene(s);
		stage.show();
	}

	private void posaljiPoruku() {
		// TODO Auto-generated method stub
		String poruka = porukaField.getText().trim();
		if (poruka.isEmpty() || out == null) {
			return;
		}
		out.println(poruka);
		chatArea.appendText("Ti: " + poruka + "\n");
		porukaField.clear();
	}

	private void poveziSe() {
		// TODO Auto-generated method stub
		username = usernameField.getText().trim();
		if (username.isEmpty()) {
			return;
		}
		try {
			Socket socket = new Socket("localhost", 12345);
			out = new PrintWriter(socket.getOutputStream(), true);
			out.println(username);

			// nit za primanje poruka
			Thread primanje = new Thread(() -> {
				try {
					BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
					String poruka;
					while ((poruka = in.readLine()) != null) {
						//lambda ne moze koristiti varijablu koja se mijenja u petlji pa zato final
						final String p = poruka;
						Platform.runLater(() -> {
							chatArea.appendText(p + "\n");
						});
					}
				} catch (IOException e) {
					Platform.runLater(() -> {
						chatArea.appendText("Veza prekinuta.\n");
					});
				}
			});
			primanje.setDaemon(true);
			primanje.start();

			usernameField.setDisable(true);
			poveziBtn.setDisable(true);
			porukaField.setDisable(false);
			posaljiBtn.setDisable(false);
			chatArea.appendText("Povezan kao: " + username + "\n");
			porukaField.requestFocus();

		} catch (IOException e) {
			chatArea.appendText("Greska - nije moguce povezati se na server.");
		}
	}
}
