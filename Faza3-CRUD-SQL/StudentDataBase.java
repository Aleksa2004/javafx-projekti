
import java.io.File;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class StudentDataBase extends Application {
	// center
	TableView<Student> tabela = new TableView<>();
	ObservableList<Student> studenti = FXCollections.observableArrayList();
	// top
	private TextField txtID = new TextField();
	private TextField txtIme = new TextField();
	private TextField txtPrezime = new TextField();
	private TextField txtEmail = new TextField();
	private TextField txtGodine = new TextField();
	private TextField txtStudij = new TextField();
	private TextField txtProsjek = new TextField();
	private ComboBox<Student.STATUS> comboStatus = new ComboBox<>();
	private TextField txtDatum = new TextField();
	private Button dodajBtn = new Button("Dodaj");
	private Button izmijeniBtn = new Button("Izmijeni");
	// bottom
	private Button obrisiSelectovanogBtn = new Button("Obrisi selektovanog");
	private Button obrisiSveBtn = new Button("Obrisi sve");
	private Button ucitajBtn = new Button("Ucitaj");
	private Button sacuvajBtn = new Button("Sacuvaj");
	// right
	Label labelUkupno = new Label();
	Label labelAktivnih = new Label();
	Label labelDiplomiralo = new Label();
	Label labelProsjecnaOcjena = new Label();
	// left
	private TextField txtPretraga = new TextField();
	private ComboBox<String> cmbFilterStatus = new ComboBox<>();
	private ComboBox<String> cmbFilterStudij = new ComboBox<>();
	private TextField txtMinProsjek = new TextField();
	private TextField txtMaxProsjek = new TextField();
	private Button primijeniFilterBtn = new Button("Primjeni filter");
	private Button resetujFilterBtn = new Button("Resetuj filter");
	// za cuvanje originalne liste prije filtriranja
	private ObservableList<Student> sviStudenti = FXCollections.observableArrayList();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		BorderPane bp = new BorderPane();
		bp.setPadding(new Insets(10));
		bp.setTop(top());
		bp.setCenter(center());
		bp.setBottom(bottom());
		bp.setRight(right());
		bp.setLeft(left());

		dodajBtn.setOnAction(this::dodaj);
		izmijeniBtn.setOnAction(this::izmijeniListu);
		obrisiSelectovanogBtn.setOnAction(this::obrisiSelektovanog);
		obrisiSveBtn.setOnAction(this::obrisiSve);
		ucitajBtn.setOnAction(this::ucitajIzFajla);
		sacuvajBtn.setOnAction(this::sacuvajIzFajla);
		primijeniFilterBtn.setOnAction(this::primjeniFilter);
		resetujFilterBtn.setOnAction(this::resetujFilter);

		txtPretraga.textProperty().addListener((obs, oldVal, newVal) -> {
			primjeniFilter(null);
		});

		txtID.setPromptText("ID");
		txtIme.setPromptText("Ime");
		txtPrezime.setPromptText("Prezime");
		txtEmail.setPromptText("Email");
		txtGodine.setPromptText("Godine");
		txtStudij.setPromptText("Studij");
		txtProsjek.setPromptText("Prosjek");
		txtDatum.setPromptText("Datum(YYYY-MM-DD)");

		comboStatus.setValue(Student.STATUS.AKTIVAN);
		comboStatus.getItems().addAll(Student.STATUS.values());

		Scene s = new Scene(bp, 1200, 780);
		stage.setScene(s);
		stage.setTitle("STUDENT DATA BASE");
		stage.show();
	}

	private VBox left() {
		// TODO Auto-generated method stub
		VBox vbox = new VBox(15);
		vbox.setPadding(new Insets(10));
		vbox.setPrefWidth(200);

		// pretraga
		Label lblPretraga = new Label("Pretraga: ");
		txtPretraga.setPromptText("Pretrazi...");

		// filter po statusu
		Label lblStatus = new Label("Status:");
		cmbFilterStatus.getItems().addAll("SVI", "AKTIVAN", "NEAKTIVAN", "DIPLOMIRAO");
		cmbFilterStatus.setValue("SVI");

		// FILTER PO STUDIJU
		Label lblStudij = new Label("Studij:");
		cmbFilterStudij.getItems().add("SVI");
		cmbFilterStudij.setValue("SVI");

		// FILTER PO PROSJEKU
		Label lblProsjek = new Label("Prosjek:");
		txtMinProsjek.setPromptText("Min (6.0)");
		txtMaxProsjek.setPromptText("Max (10.0)");

		vbox.getChildren().addAll(lblPretraga, txtPretraga, lblStatus, cmbFilterStatus, lblStudij, cmbFilterStudij,
				lblProsjek, new Label("Min: "), txtMinProsjek, new Label("Max: "), txtMaxProsjek, primijeniFilterBtn,
				resetujFilterBtn);

		return vbox;
	}

	private void updateStatistika() {
		ObservableList<Student> prikazani = tabela.getItems();
		int ukupno = prikazani.size();
		labelUkupno.setText("Ukupno studenata " + ukupno);
		int aktivnih = 0;
		int diplomiranih = 0;
		double sumaProsjeka = 0;
		for (Student s : prikazani) {
			sumaProsjeka += s.getProsjek();
			if (s.getStatus() == Student.STATUS.AKTIVAN) {
				aktivnih++;
			} else if (s.getStatus() == Student.STATUS.DIPLOMIRAO) {
				diplomiranih++;
			}
		}
		double prosjecnaOcjena = 0;
		if (ukupno > 0) {
			prosjecnaOcjena = sumaProsjeka / ukupno;
		}
		labelAktivnih.setText("Aktivnih " + aktivnih);
		labelDiplomiralo.setText("Diplomiralo " + diplomiranih);
		labelProsjecnaOcjena.setText("Prosjecna ocjena : " + String.format("%.2f", prosjecnaOcjena));
	}

	private VBox right() {
		// TODO Auto-generated method stub
		VBox vbox = new VBox(20);
		vbox.setPadding(new Insets(10));
		labelUkupno.setText("Ukupno studenata: 0");
		labelAktivnih.setText("Aktivnih: 0");
		labelDiplomiralo.setText("Diplomiralo: 0");
		labelProsjecnaOcjena.setText("Prosječna ocjena: 0.00");
		vbox.getChildren().addAll(labelUkupno, labelAktivnih, labelDiplomiralo, labelProsjecnaOcjena);
		return vbox;
	}

	private HBox bottom() {
		// TODO Auto-generated method stub
		HBox hbox = new HBox(10);
		hbox.getChildren().addAll(obrisiSelectovanogBtn, obrisiSveBtn, sacuvajBtn, ucitajBtn);

		return hbox;
	}

	private Node center() {
		// TODO Auto-generated method stub
		TableColumn<Student, Integer> idCol = new TableColumn<>("ID");
		idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
		idCol.setPrefWidth(40);

		TableColumn<Student, String> imeCol = new TableColumn<>("IME");
		imeCol.setCellValueFactory(new PropertyValueFactory<>("ime"));
		imeCol.setPrefWidth(120);

		TableColumn<Student, String> prezimeCol = new TableColumn<>("PREZIME");
		prezimeCol.setCellValueFactory(new PropertyValueFactory<>("prezime"));
		prezimeCol.setPrefWidth(120);

		TableColumn<Student, String> emailCol = new TableColumn<>("EMAIL");
		emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
		emailCol.setPrefWidth(140);

		TableColumn<Student, Integer> godineCol = new TableColumn<>("GODINE");
		godineCol.setCellValueFactory(new PropertyValueFactory<>("godine"));

		TableColumn<Student, String> studijCol = new TableColumn<>("STUDIJ");
		studijCol.setCellValueFactory(new PropertyValueFactory<>("studij"));
		studijCol.setPrefWidth(120);

		TableColumn<Student, Double> prosjekCol = new TableColumn<>("PROSJEK");
		prosjekCol.setCellValueFactory(new PropertyValueFactory<>("prosjek"));
		prosjekCol.setPrefWidth(40);

		TableColumn<Student, Student.STATUS> statusCol = new TableColumn<>("STATUS");
		statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
		statusCol.setPrefWidth(100);

		TableColumn<Student, LocalDate> datumCol = new TableColumn<>("DATUM");
		datumCol.setCellValueFactory(new PropertyValueFactory<>("datum"));

		tabela.getColumns().addAll(idCol, imeCol, prezimeCol, emailCol, godineCol, studijCol, prosjekCol, statusCol,
				datumCol);

		tabela.setItems(studenti);

		return tabela;
	}

	private VBox top() {
		// TODO Auto-generated method stub
		HBox red1 = new HBox(10);
		red1.getChildren().addAll(txtID, txtIme, txtPrezime, txtEmail);

		HBox red2 = new HBox(10);
		red2.getChildren().addAll(txtGodine, txtStudij, txtProsjek, txtDatum, comboStatus);

		HBox red3 = new HBox(10);
		red3.getChildren().addAll(dodajBtn, izmijeniBtn);

		VBox vbox = new VBox(10);
		vbox.getChildren().addAll(red1, red2, red3);

		return vbox;
	}

	private void dodaj(ActionEvent actionevent1) {
		if (txtID.getText().isEmpty() || txtIme.getText().isEmpty() || txtPrezime.getText().isEmpty()
				|| txtEmail.getText().isEmpty() || txtGodine.getText().isEmpty() || txtStudij.getText().isEmpty()
				|| txtProsjek.getText().isEmpty() || txtDatum.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR, "Unesite podatke").showAndWait();
			return;
		}
		int id, godine;
		try {
			id = Integer.parseInt(txtID.getText());
			godine = Integer.parseInt(txtGodine.getText());
		} catch (NumberFormatException nfe) {
			new Alert(Alert.AlertType.ERROR, "id i godine moraju biti broj").showAndWait();
			return;
		}
		String ime = txtIme.getText();
		String prezime = txtPrezime.getText();
		String email = txtEmail.getText();
		String studij = txtStudij.getText();
		double prosjek;
		try {
			prosjek = Double.parseDouble(txtProsjek.getText());
		} catch (NumberFormatException a) {
			new Alert(Alert.AlertType.ERROR, "prosjek mora biti broj").showAndWait();
			return;
		}
		Student.STATUS status = comboStatus.getValue();
		LocalDate datum;
		try {
			datum = LocalDate.parse(txtDatum.getText());
		} catch (Exception e) {
			new Alert(Alert.AlertType.ERROR, "Datum mora biti u formatu YYYY-MM-DD").showAndWait();
			return;
		}

		Student student = new Student(id, ime, prezime, email, godine, studij, prosjek, status, datum);
		sviStudenti.add(student);
		azurirajStudijFilter();
		tabela.setItems(sviStudenti);
		updateStatistika();

		txtID.clear();
		txtIme.clear();
		txtPrezime.clear();
		txtEmail.clear();
		txtGodine.clear();
		txtStudij.clear();
		txtProsjek.clear();
		txtDatum.clear();

	}

	private void izmijeniListu(ActionEvent actionevent1) {
		Student select = tabela.getSelectionModel().getSelectedItem();
		if (select == null) {
			new Alert(Alert.AlertType.ERROR, "Izaberite jednog").showAndWait();
			return;
		}
		if (txtID.getText().isEmpty() || txtIme.getText().isEmpty() || txtPrezime.getText().isEmpty()
				|| txtEmail.getText().isEmpty() || txtGodine.getText().isEmpty() || txtStudij.getText().isEmpty()
				|| txtProsjek.getText().isEmpty() || txtDatum.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR, "Unesite podatke").showAndWait();
			return;
		}
		LocalDate datum;
		try {
			datum = LocalDate.parse(txtDatum.getText());
		} catch (Exception e) {
			new Alert(Alert.AlertType.ERROR, "Datum mora biti u formatu YYYY-MM-DD").showAndWait();
			return;
		}
		Student.STATUS status = comboStatus.getValue();
		// select id -ne mijenja se
		Student novi = new Student(select.getId(), txtIme.getText(), txtPrezime.getText(), txtEmail.getText(),
				Integer.parseInt(txtGodine.getText()), txtStudij.getText(), Double.parseDouble(txtProsjek.getText()),
				status, datum);

		int index = studenti.indexOf(select);
		studenti.set(index, novi);

		updateStatistika();

		txtID.clear();
		txtIme.clear();
		txtPrezime.clear();
		txtEmail.clear();
		txtGodine.clear();
		txtStudij.clear();
		txtProsjek.clear();
		txtDatum.clear();

		tabela.refresh();

	}

	private void obrisiSelektovanog(ActionEvent actionevent1) {
		Student selektovani = tabela.getSelectionModel().getSelectedItem();
		if (selektovani == null) {
			new Alert(Alert.AlertType.ERROR, "Izaberi jednog").showAndWait();
			return;
		}
		sviStudenti.remove(selektovani);
		tabela.setItems(sviStudenti);

		updateStatistika();
	}

	private void obrisiSve(ActionEvent actionevent1) {
		sviStudenti.clear();
		tabela.setItems(sviStudenti);
		updateStatistika();

		txtID.clear();
		txtIme.clear();
		txtPrezime.clear();
		txtEmail.clear();
		txtGodine.clear();
		txtStudij.clear();
		txtProsjek.clear();
		txtDatum.clear();
	}

	private void ucitajIzFajla(ActionEvent actionevent1) {
		File file = new File("StudentDB.txt");
		if (!file.exists()) {
			return;
		}
		try (Scanner sc = new Scanner(file)) {
			sviStudenti.clear();
			while (sc.hasNextLine()) {
				String linija = sc.nextLine();
				String[] dijelovi = linija.split(";");
				int id = Integer.parseInt(dijelovi[0]);
				String ime = dijelovi[1];
				String prezime = dijelovi[2];
				String email = dijelovi[3];
				int godine = Integer.parseInt(dijelovi[4]);
				String studij = dijelovi[5];
				double prosjek = Double.parseDouble(dijelovi[6]);
				LocalDate datum = LocalDate.parse(dijelovi[7]);
				Student.STATUS status = Student.STATUS.valueOf(dijelovi[8]);

				sviStudenti.add(new Student(id, ime, prezime, email, godine, studij, prosjek, status, datum));
				azurirajStudijFilter();
				tabela.setItems(sviStudenti);
			}
			updateStatistika();
		} catch (Exception a) {
			a.printStackTrace();
		}
	}

	private void sacuvajIzFajla(ActionEvent actionevent1) {
		try (PrintWriter pw = new PrintWriter("StudentDB.txt")) {
			for (Student s : sviStudenti) {
				pw.println(s.getId() + ";" + s.getIme() + ";" + s.getPrezime() + ";" + s.getEmail() + ";"
						+ s.getGodine() + ";" + s.getStudij() + ";" + s.getProsjek() + ";" + s.getDatum() + ";"
						+ s.getStatus());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void primjeniFilter(ActionEvent actionevent1) {
		String pretraga = txtPretraga.getText().toLowerCase();
		String filterStatus = cmbFilterStatus.getValue();
		String filterStudij = cmbFilterStudij.getValue();

		double minProsjek = 0;
		double maxProsjek = 10;

		try {
			if (!txtMinProsjek.getText().isEmpty()) {
				minProsjek = Double.parseDouble(txtMinProsjek.getText());
			}
			if (!txtMaxProsjek.getText().isEmpty()) {
				maxProsjek = Double.parseDouble(txtMaxProsjek.getText());
			}
		} catch (NumberFormatException ex) {
			new Alert(Alert.AlertType.ERROR, "Min/Max prosjek mora biti broj!").showAndWait();
			return;
		}

		ArrayList<Student> filtrirajLista = StudentDAO.filtrirajStudente(pretraga, filterStatus, filterStudij, minProsjek, maxProsjek);
		for (Student s : sviStudenti) {

			boolean matchPretraga = pretraga.isEmpty() || s.getIme().toLowerCase().contains(pretraga)
					|| s.getPrezime().toLowerCase().contains(pretraga) || s.getEmail().toLowerCase().contains(pretraga);

			boolean matchStatus = filterStatus.equals("SVI") || s.getStatus().toString().equals(filterStatus);

			boolean matchStudij = filterStudij.equals("SVI") || s.getStudij().equals(filterStudij);

			boolean matchProsjek = s.getProsjek() >= minProsjek && s.getProsjek() <= maxProsjek;

			if (matchPretraga && matchStatus && matchStudij && matchProsjek) {
				filtrirajLista.add(s);
			}
		}
		
		ObservableList<Student> fil = FXCollections.observableArrayList(filtrirajLista);
		tabela.setItems(fil);
	}

	private void resetujFilter(ActionEvent actionevent1) {
		txtPretraga.clear();
		cmbFilterStatus.setValue("SVI");
		cmbFilterStudij.setValue("SVI");
		txtMinProsjek.clear();
		txtMaxProsjek.clear();

		tabela.setItems(sviStudenti);
	}

	private void azurirajStudijFilter() {
		cmbFilterStudij.getItems().clear();
		cmbFilterStudij.getItems().add("SVI");

		for (Student s : sviStudenti) {
			if (!cmbFilterStudij.getItems().contains(s.getStudij())) {
				cmbFilterStudij.getItems().add(s.getStudij());
			}
		}
		cmbFilterStudij.setValue("SVI");
	}

}
