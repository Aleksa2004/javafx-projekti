import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Kalkulator2 extends Application {
	private TextField unos = new TextField();
	private Button[][] tabela = new Button[4][4];
	private Button sabiranje = new Button("+");
	private Button oduzimanje = new Button("-");
	private Button podijeli = new Button("/");
	private Button pomnozi = new Button("*");
	private Button obrisi = new Button("C");
	private Button jednako = new Button("=");
	private Button nula = new Button("0");
	private double prviBroj;
	private String operacija;
	private double rezultat;
	private int prefSize = 50;

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		BorderPane br = new BorderPane();
		br.setPadding(new Insets(20));
		br.setTop(top());
		br.setCenter(centar());
		br.setBottom(dole());

		sabiranje.setOnAction(this::saberi);
		oduzimanje.setOnAction(this::oduzmi);
		podijeli.setOnAction(this::podeli);
		pomnozi.setOnAction(this::pomnozi2);
		obrisi.setOnAction(this::brisi);
		jednako.setOnAction(this::izracunaj);
		nula.setOnAction(this::vratiNulu);

		sabiranje.setPrefSize(prefSize, prefSize);
		oduzimanje.setPrefSize(prefSize, prefSize);
		podijeli.setPrefSize(prefSize, prefSize);
		pomnozi.setPrefSize(prefSize, prefSize);
		obrisi.setPrefSize(prefSize, prefSize);
		jednako.setPrefSize(prefSize, prefSize);
		nula.setPrefSize(prefSize, prefSize);

		Scene s = new Scene(br);
		stage.setScene(s);
		stage.setTitle("KALKULATOR");
		stage.show();
	}

	private Node dole() {
		// TODO Auto-generated method stub
		Label label = new Label("Made by Roki18");
		return label;
	}

	private Node top() {
		// TODO Auto-generated method stub
		return unos;
	}

	private GridPane centar() {
		// TODO Auto-generated method stub
		GridPane gp = new GridPane();

		gp.add(sabiranje, 3, 3);
		gp.add(oduzimanje, 3, 2);
		gp.add(podijeli, 3, 1);
		gp.add(pomnozi, 3, 0);
		gp.add(obrisi, 0, 3);
		gp.add(jednako, 2, 3);
		gp.add(nula, 1, 3);
		int broj = 1;
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				if (i == 3 && j == 3)
					continue;
				if (i == 3 && j == 2)
					continue;
				if (i == 3 && j == 1)
					continue;
				if (i == 3 && j == 0)
					continue;
				if (i == 0 && j == 3)
					continue;
				if (i == 2 && j == 3)
					continue;
				if (i == 1 && j == 3)
					continue;

				tabela[i][j] = new Button(String.valueOf(broj));
				tabela[i][j].setOnAction(this::unesiBroj);
				gp.add(tabela[i][j], i, j);
				tabela[i][j].setPrefSize(prefSize, prefSize);
				broj++;

			}
		}

		return gp;
	}

	private void unesiBroj(ActionEvent event) {
		Button btn = (Button) event.getSource();
		int broj = Integer.parseInt(btn.getText());
		unos.setText(unos.getText() + broj);
	}

	private void saberi(ActionEvent event) {
		if(unos.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR,"Molimo unesite broj!").showAndWait();
			return;
		}
		prviBroj = Double.parseDouble(unos.getText());
		operacija = "+";
		unos.setText("");
	}

	private void oduzmi(ActionEvent actionevent1) {
		if(unos.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR,"Molimo unesite broj!").showAndWait();
			return;
		}
		prviBroj = Double.parseDouble(unos.getText());
		operacija = "-";
		unos.setText("");
	}

	private void brisi(ActionEvent actionevent1) {
		if(unos.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR,"Molimo unesite broj!").showAndWait();
			return;
		}
		prviBroj=0;
		operacija=null;
		rezultat=0;
		unos.setText("");
	}

	private void pomnozi2(ActionEvent actionevent1) {
		if(unos.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR,"Molimo unesite broj!").showAndWait();
			return;
		}
		prviBroj = Double.parseDouble(unos.getText());
		operacija = "*";
		unos.setText("");
	}

	private void podeli(ActionEvent actionevent1) {
		if(unos.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR,"Molimo unesite broj!").showAndWait();
			return;
		}
		prviBroj = Double.parseDouble(unos.getText());
		operacija = "/";
		unos.setText("");
	}

	private void izracunaj(ActionEvent actionevent1) {
		if(unos.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR,"Molimo unesite broj!").showAndWait();
			return;
		}
		double drugiBroj = Double.parseDouble(unos.getText());
		if (operacija.equals("+")) {
			rezultat = prviBroj + drugiBroj;
			unos.setText(String.valueOf(rezultat));
		} else if (operacija.equals("-")) {
			rezultat = prviBroj - drugiBroj;
			unos.setText(String.valueOf(rezultat));
		} else if (operacija.equals("*")) {
			rezultat = prviBroj * drugiBroj;
			unos.setText(String.valueOf(rezultat));
		} else if (operacija.equals("/")) {
			if (drugiBroj == 0.0) {
				new Alert(Alert.AlertType.WARNING, "Ne moze se deliti nulom aloooo").showAndWait();
			} else {
				rezultat = prviBroj / drugiBroj;
				unos.setText(String.valueOf(rezultat));
			}
		}

	}

	public static void main(String[] args) {
		launch();
	}

	private void vratiNulu(ActionEvent actionevent1) {
		int broj2 = 0;
		unos.setText(String.valueOf(broj2));
	}

}
