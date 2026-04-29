
import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;

public class ClientGUI extends Application {
	private AudioClip zvuk;
	private AudioClip exceptionZvuk;
	
	private TextFlow chatFlow = new TextFlow();
	private ScrollPane scrollPane = new ScrollPane(chatFlow);
	// private TextArea txtArea = new TextArea();
	private ListView<String> korisniciLista = new ListView<>();
	
	private TextField txtUsername = new TextField();
	private TextField txtPoruka = new TextField();
	
	private Button btnPoveziSe = new Button("Povezi se");
	private Button btnPosalji = new Button("Posalji");

	private Label onlineLabel = new Label("Online: 0");
	private Label tipkaLabel = new Label("");

	private String username;
	private PrintWriter out;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		zvuk = new AudioClip(getClass().getResource("fahhh_KcgAXfs.mp3").toExternalForm());
		exceptionZvuk = new AudioClip(getClass().getResource("i-got-this-fahhhhhh.mp3").toExternalForm());
		
		BorderPane bp = new BorderPane();
		bp.setCenter(center());
		bp.setBottom(bottom());

		txtPoruka.setDisable(true);
		btnPosalji.setDisable(true);

		// enter
		txtPoruka.setOnAction(e -> posalji(null));
		//korisnik isTyping
		txtPoruka.textProperty().addListener((obs, staro, novo) -> {
			if (!novo.isEmpty()) {
				out.println("TYPING:" + username);
			} else {
				out.println("STOPTYPING:" + username);
			}
		});

		btnPoveziSe.setOnAction(this::poveziSe);
		btnPosalji.setOnAction(this::posalji);

		Scene s = new Scene(bp);
		stage.setScene(s);
		stage.setTitle("CHAT APP");
		stage.show();

	}

	private VBox bottom() {
		// TODO Auto-generated method stub
		// username red
		HBox usernameRed = new HBox(10, txtUsername, btnPoveziSe);
		txtUsername.setPromptText("Unesite username");
		txtUsername.setMaxWidth(Double.MAX_VALUE);
		HBox.setHgrow(txtUsername, Priority.ALWAYS);

		// poruka red
		HBox porukaRed = new HBox(10, txtPoruka, btnPosalji);
		txtPoruka.setPromptText("Unesite poruku");
		txtPoruka.setMaxWidth(Double.MAX_VALUE);
		HBox.setHgrow(txtPoruka, Priority.ALWAYS);

		// izgled
		VBox vbox = new VBox(10, tipkaLabel, usernameRed, porukaRed);

		return vbox;
	}

	private HBox center() {
		// TODO Auto-generated method stub
		scrollPane.setPrefSize(400, 400);
		scrollPane.setFitToWidth(true);
		korisniciLista.setPrefSize(150, 400);
		VBox vbox = new VBox(5, onlineLabel, korisniciLista);
		HBox hbox = new HBox(10, scrollPane, vbox);
		hbox.setPadding(new Insets(10));

		return hbox;
	}

	private void posalji(ActionEvent actionevent1) {
		String poruka = txtPoruka.getText().trim();
		if (poruka.isEmpty() || out == null) {
			return;
		}
		out.println(poruka);
		dodajPoruku("Ja: " + poruka, Color.BLUE);
		txtPoruka.clear();
	}

	private void poveziSe(ActionEvent actionevent1) {
		username = txtUsername.getText().trim();
		if (username.isEmpty()) {
			return;
		}
		try {
			Socket socket = new Socket("localhost", 12345);
			out = new PrintWriter(socket.getOutputStream(), true);
			out.println(username);

			// nit za primanje poruka
			Thread nit = new Thread(() -> {
				try {
					BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
					String poruka;
					while ((poruka = in.readLine()) != null) {
						final String p = poruka;
						Platform.runLater(() -> {
							if (p.equals("KICKED")) {
								dodajPoruku("Kickan si sa servera!", Color.RED);
								out = null;
								txtPoruka.setDisable(true);
								btnPosalji.setDisable(true);
								return;
							} else if (p.startsWith("LISTA:")) {
								String[] imena = p.replace("LISTA:", "").split(",");
								korisniciLista.getItems().setAll(imena);
								onlineLabel.setText("Online: " + imena.length);
							} else if (p.startsWith("SYSTEM:")) {
								dodajPoruku(p, Color.GRAY);
							} else if (p.contains("(PRIVATE)")) {
								dodajPoruku(p, Color.GREEN);
								zvuk.play();
							} else if (p.startsWith("TYPING")) {
								String koIma = p.replace("TYPING:", "");
								tipkaLabel.setText(koIma + " tipka");
							} else if (p.startsWith("STOPTYPING:")) {
								tipkaLabel.setText("");
							} else {
								dodajPoruku(p, Color.BLACK);
								zvuk.play();
							}
						});
					}
				} catch (IOException e) {
					Platform.runLater(() -> {
						exceptionZvuk.play();

					});
				}

			});
			nit.setDaemon(true);
			nit.start();

			btnPosalji.setDisable(false);
			btnPoveziSe.setDisable(true);
			txtPoruka.setDisable(false);
			txtUsername.setDisable(true);

		} catch (IOException e) {
			exceptionZvuk.play();
		}

	}

	private void dodajPoruku(String tekst, Color boja) {
		Text t = new Text(tekst + "\n");
		t.setFill(boja);
		Platform.runLater(() -> {
			chatFlow.getChildren().add(t);
			scrollPane.setVvalue(1.0);// auto scroll na dno
			zvuk.play();
		});
	}

}
