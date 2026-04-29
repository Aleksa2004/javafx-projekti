import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MiniBazaPodataka extends Application {
	private TableView<Ucenik> tabela = new TableView<>();
	private ObservableList<Ucenik> ucenici = FXCollections.observableArrayList();

	private TextField txtIme = new TextField();
	private TextField txtPrezime = new TextField();
	private TextField txtRazred = new TextField();
	private TextField txtProsjek = new TextField();

	private Button btnDodaj = new Button("Dodaj");
	private Button btnObrisi = new Button("Obrisi sve");
	private Button btnObrisiSelectovanog = new Button("Obrisi selektovanog");

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		BorderPane bp = new BorderPane();

		bp.setCenter(tabela());
		bp.setTop(forma());

		bp.setPadding(new Insets(10));

		Scene s = new Scene(bp, 600, 400);
		stage.setScene(s);
		stage.setTitle("MINI BAZA PODATAKA");
		stage.show();
	}

	private VBox forma() {
		// TODO Auto-generated method stub
		VBox vbox = new VBox(10);

		GridPane gp = new GridPane();
		gp.setVgap(10);
		gp.setHgap(10);

		gp.add(new Label("Ime"), 0, 0);
		gp.add(txtIme, 1, 0);

		gp.add(new Label("Prezime"), 0, 1);
		gp.add(txtPrezime, 1, 1);

		gp.add(new Label("Razred"), 0, 2);
		gp.add(txtRazred, 1, 2);

		gp.add(new Label("Prosjek"), 0, 3);
		gp.add(txtProsjek, 1, 3);

		HBox hbox = new HBox(10);
		hbox.getChildren().addAll(btnDodaj, btnObrisi, btnObrisiSelectovanog);
		btnDodaj.setOnAction(this::dodaj);
		btnObrisi.setOnAction(this::obrisi);
		btnObrisiSelectovanog.setOnAction(this::obrisiSelectovanog);

		vbox.getChildren().addAll(gp, hbox);

		return vbox;
	}

	private TableView<Ucenik> tabela() {
		// TODO Auto-generated method stub
		TableColumn<Ucenik, String> kolIme = new TableColumn<>("Ime");
		kolIme.setCellValueFactory(new PropertyValueFactory<>("ime"));

		TableColumn<Ucenik, String> kolPrezime = new TableColumn<>("Prezime");
		kolPrezime.setCellValueFactory(new PropertyValueFactory<>("prezime"));

		TableColumn<Ucenik, Integer> kolRazred = new TableColumn<>("Razred");
		kolRazred.setCellValueFactory(new PropertyValueFactory<>("razred"));

		TableColumn<Ucenik, Double> kolProsjek = new TableColumn<>("Prosjek");
		kolProsjek.setCellValueFactory(new PropertyValueFactory<>("prosjek"));

		tabela.getColumns().addAll(kolIme, kolPrezime, kolRazred, kolProsjek);

		tabela.setItems(ucenici);

		return tabela;
	}

	private void dodaj(ActionEvent event) {
		if (txtIme.getText().isEmpty() || txtPrezime.getText().isEmpty() || txtRazred.getText().isEmpty()
				|| txtProsjek.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR, "Popunite sva polja!").showAndWait();
			return;
		}
		try {
			String ime = txtIme.getText();
			String prezime = txtPrezime.getText();
			int razred = Integer.parseInt(txtRazred.getText());
			double prosjek = Double.parseDouble(txtProsjek.getText());

			Ucenik ucenik = new Ucenik(ime, prezime, razred, prosjek);

			ucenici.add(ucenik);

			txtIme.clear();
			txtPrezime.clear();
			txtRazred.clear();
			txtProsjek.clear();

		} catch (NumberFormatException e) {
			new Alert(Alert.AlertType.ERROR, "Razred i prosjek moraju biti brojevi").showAndWait();
		}

	}

	private void obrisi(ActionEvent actionevent1) {
		txtIme.clear();
		txtPrezime.clear();
		txtRazred.clear();
		txtProsjek.clear();
		ucenici.clear();
	}

	public static void main(String[] args) {
		launch();
	}

	private void obrisiSelectovanog(ActionEvent actionevent1) {
		Ucenik selektovani = tabela.getSelectionModel().getSelectedItem();
		if (selektovani == null) {
			new Alert(Alert.AlertType.ERROR, "Selektujte jedan red").showAndWait();
			return;
		}
		ucenici.remove(selektovani);
	}

}
