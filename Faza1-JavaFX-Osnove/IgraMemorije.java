import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.Duration;

public class IgraMemorije extends Application {
	private Button[][] tabla = new Button[4][4];
	private List<String> simboli = new ArrayList<>();
	private Button prviKliknuto = null;
	private Button drugiKliknuto = null;
	private int parovaPronadjeno = 0;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		BorderPane bp = new BorderPane();

		bp.setPadding(new Insets(10));

		for (int i = 1; i <= 8; i++) {
			simboli.add(String.valueOf(i));
			simboli.add(String.valueOf(i));
		}
		Collections.shuffle(simboli);
		bp.setCenter(center());

		Scene s = new Scene(bp);
		stage.setScene(s);
		stage.setTitle("IGRA MEMEORIJE");
		stage.show();
	}

	private GridPane center() {
		// TODO Auto-generated method stub
		GridPane gp = new GridPane();
		gp.setVgap(5);
		gp.setHgap(5);

		int index = 0;

		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				tabla[i][j] = new Button("?");
				tabla[i][j].setPrefSize(80, 80);
				// cuva pravi simbol u dugmetu ,srkiven od korisnika
				tabla[i][j].setUserData(simboli.get(index));
				index++;

				tabla[i][j].setOnAction(this::klik);
				gp.add(tabla[i][j], i, j);

			}
		}
		return gp;
	}

	private void klik(ActionEvent event) {
		Button btn = (Button) event.getSource();

		if (!btn.getText().equals("?") || btn.isDisabled()) {
			return;
		}

		btn.setText((String) btn.getUserData());

		if (prviKliknuto == null) {
			prviKliknuto = btn;
		} else if (drugiKliknuto == null) {
			drugiKliknuto = btn;

			if (prviKliknuto.getUserData().equals(drugiKliknuto.getUserData())) {
				prviKliknuto.setDisable(true);
				drugiKliknuto.setDisable(true);
				parovaPronadjeno++;

				prviKliknuto = null;
				drugiKliknuto = null;

				if (parovaPronadjeno == 8) {

					new Alert(Alert.AlertType.INFORMATION, "Pobjedili ste,pronasli ste svih 8 parova").showAndWait();
				}
			} else {
				PauseTransition pause = new PauseTransition(Duration.seconds(1));
				pause.setOnFinished(e -> {
					prviKliknuto.setText("?");
					drugiKliknuto.setText("?");
					prviKliknuto = null;
					drugiKliknuto = null;
				});
				pause.play();
			}
		}

	}

}
