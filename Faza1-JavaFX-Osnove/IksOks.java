import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

import javafx.stage.Stage;

public class IksOks extends Application {
	private Button[][] tabla = new Button[3][3];
	private Label status = new Label("Red igraca X");
	private Button reset = new Button("Nova igra");
	private boolean xNaRedu = true;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		BorderPane bp = new BorderPane();
		bp.setPadding(new Insets(10));
		bp.setCenter(center());
		bp.setBottom(bottom());

		reset.setOnAction(this::resetuj);

		Scene s = new Scene(bp);
		stage.setScene(s);
		stage.setTitle("IKS-OKS");
		stage.show();
	}

	private HBox bottom() {
		// TODO Auto-generated method stub
		HBox hbox = new HBox(10);

		status.setText("Red igraca X");
		hbox.getChildren().addAll(status, reset);
		return hbox;
	}

	private GridPane center() {
		// TODO Auto-generated method stub
		GridPane gp = new GridPane();

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				tabla[i][j] = new Button(String.valueOf(""));
				tabla[i][j].setOnAction(this::klik);
				tabla[i][j].setPrefSize(100, 100);
				gp.add(tabla[i][j], i, j);

			}
		}
		return gp;
	}

	private void resetuj(ActionEvent reset) {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				tabla[i][j].setText("");
				tabla[i][j].setDisable(false);
			}
		}
		xNaRedu = true;
		status.setText("Red igraca X");
	}

	private boolean provjeriPobjednika() {
		for (int i = 0; i < 3; i++) {
			if (!tabla[i][0].getText().isEmpty() && tabla[i][0].getText().equals(tabla[i][1].getText())
					&& tabla[i][1].getText().equals(tabla[i][2].getText())) {
				return true;
			}
		}
		for (int j = 0; j < 3; j++) {
			if (!tabla[0][j].getText().isEmpty() && tabla[0][j].getText().equals(tabla[1][j].getText())
					&& tabla[1][j].getText().equals(tabla[2][j].getText())) {
				return true;
			}
		}
		if (!tabla[0][0].getText().isEmpty() && tabla[0][0].getText().equals(tabla[1][1].getText())
				&& tabla[1][1].getText().equals(tabla[2][2].getText())) {
			return true;
		}
		if (!tabla[0][2].getText().isEmpty() && tabla[0][2].getText().equals(tabla[1][1].getText())
				&& tabla[1][1].getText().equals(tabla[2][0].getText())) {
			return true;
		}
		return false;
	}

	private void klik(ActionEvent klik) {
		Button btn = (Button) klik.getSource();

		if (!btn.getText().isEmpty()) {
			return;
		}
		if (xNaRedu) {
			btn.setText("X");
			xNaRedu = false;
			status.setText("Red Igraca O");
		} else {
			btn.setText("O");
			xNaRedu = true;
			status.setText("Red Igraca X");
		}
		if (provjeriPobjednika()) {
			String pobjednik = xNaRedu ? "O" : "X";
			status.setText("Pobjednik je " + pobjednik);
			blokirajTablu();
			return;
		}
		if (nerijeseno()) {
			status.setText("Nerijeseno!");
			blokirajTablu();
		}
	}

	private boolean nerijeseno() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (tabla[i][j].getText().isEmpty()) {
					return false;
				}
			}
		}
		return true;
	}

	private void blokirajTablu() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				tabla[i][j].setDisable(true);
			}

		}
	}

}
