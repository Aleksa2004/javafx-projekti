import java.io.File;
import java.io.PrintWriter;
import java.time.LocalDate;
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
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LibraryDB extends Application {
	// tab 1:knjige
	// top
	private TextField txtIDKnjige = new TextField();
	private TextField txtNaslov = new TextField();
	private TextField txtAutor = new TextField();
	private TextField txtZanr = new TextField();
	private TextField txtGodina = new TextField();
	// center
	private TableView<Knjiga> tabelaKnjiga = new TableView<>();
	private ObservableList<Knjiga> knjige = FXCollections.observableArrayList();
	// right
	private Label labelUkupno = new Label();
	private Label labelDostupno = new Label();
	private Label labelIznajmljeno = new Label();
	// left
	private TextField txtFilter = new TextField();
	private ComboBox<String> cmbFilterZanr = new ComboBox<>();
	private ComboBox<String> cmbFilterAutor = new ComboBox<>();
	private ComboBox<Boolean> cmbFilterStatus = new ComboBox<>();
	private Button btnPrimjeniFilter = new Button("Filtriraj");
	private Button btnResetujFilter = new Button("Resetuj");
	// bottom
	private Button btnDodaj = new Button("Dodaj");
	private Button btnIzmijeni = new Button("Izmijeni");
	private Button btnObrisiKnjiga = new Button("Obrisi");
	private Button btnSacuvajKnjiga = new Button("Sacuvaj");
	private Button btnUcitajKnjiga = new Button("Ucitaj");
	// sve knjige da se zapamte zbog filtera
	private ObservableList<Knjiga> sveKnjige = FXCollections.observableArrayList();
	// tab 2:clanovi
	// top
	private TextField txtID = new TextField();
	private TextField txtIme = new TextField();
	private TextField txtPrezime = new TextField();
	private TextField txtEmail = new TextField();
	private DatePicker datumUclanjenjaDatePicker = new DatePicker();

	private Button btnDodajClan = new Button("Dodaj clana");
	private Button btnIzmijeniClana = new Button("Izmijeni clana");
	// center
	private TableView<Clan> tabelaClan = new TableView<>();
	private ObservableList<Clan> clanovi = FXCollections.observableArrayList();
	// bottom
	private Button btnObrisiSelektovanog = new Button("Obrisi selektovanog");
	private Button btnObrisiSve = new Button("Obrisi sve");
	private Button btnSacuvajClan = new Button("Sacuvaj");
	private Button btnUcitajClan = new Button("Ucitaj");
	// tab 3:Iznajmljivanja
	// top
	private ComboBox<Knjiga> cmbKnjiga = new ComboBox<>();
	private ComboBox<Clan> cmbClan = new ComboBox<>();
	private DatePicker vrijemeRok = new DatePicker();
	private Button btnIznajmi = new Button("Iznajmi");
	private Button btnVratiKnjigu = new Button("Vrati knjigu");
	// center
	private TableView<Iznajmljivanje> tabelaIznajmljivanja = new TableView<>();
	private ObservableList<Iznajmljivanje> iznajmljivanje = FXCollections.observableArrayList();
	// id generator
	private int sledeciIDKnjige = 1;

	private int generateID() {
		return sledeciIDKnjige++;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		ucitajKnjige(null);
		ucitajClanove(null);
		TabPane tabPane = new TabPane();

		// tab 1:knjige
		Tab tabKnjige = new Tab("Knjige");
		BorderPane layoutKnjige = new BorderPane();
		layoutKnjige.setTop(topKniga());
		layoutKnjige.setCenter(centerKnjiga());
		layoutKnjige.setRight(rigthKnjiga());
		layoutKnjige.setLeft(leftKnjiga());
		layoutKnjige.setBottom(bottomKnjiga());
		tabKnjige.setContent(layoutKnjige);

		// tab 2:clanovi
		Tab tabClanovi = new Tab("Clan");
		BorderPane layoutClanovi = new BorderPane();
		layoutClanovi.setTop(topClan());
		layoutClanovi.setCenter(centerClan());
		layoutClanovi.setBottom(bottomClan());
		tabClanovi.setContent(layoutClanovi);

		// tab 3:Iznajmljivanje
		Tab tabIznajmljivanja = new Tab("Iznajmljivanja");
		BorderPane layoutIznajmljivanja = new BorderPane();
		layoutIznajmljivanja.setTop(topIznajmi());
		layoutIznajmljivanja.setCenter(centerIznajmi());
		tabIznajmljivanja.setContent(layoutIznajmljivanja);

		txtFilter.textProperty().addListener((obs, oldText, newText) -> {
			primjeniFilter(null);
		});

		tabPane.getTabs().addAll(tabKnjige, tabClanovi, tabIznajmljivanja);

		Scene s = new Scene(tabPane, 1200, 800);
		stage.setScene(s);
		stage.setTitle("LIBRARY DATE BASE");
		stage.show();
	}

	private Node centerIznajmi() {
		// TODO Auto-generated method stub
		TableColumn<Iznajmljivanje, Integer> idCol = new TableColumn<>("ID");
		idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
		idCol.setPrefWidth(100);

		TableColumn<Iznajmljivanje, Knjiga> knjigaCol = new TableColumn<>("Knjiga");
		knjigaCol.setCellValueFactory(new PropertyValueFactory<>("knjiga"));
		knjigaCol.setPrefWidth(200);

		TableColumn<Iznajmljivanje, Integer> clanCol = new TableColumn<>("Clan");
		clanCol.setCellValueFactory(new PropertyValueFactory<>("clan"));
		clanCol.setPrefWidth(200);

		TableColumn<Iznajmljivanje, Integer> iznajmljenoCol = new TableColumn<>("Iznajmljeno");
		iznajmljenoCol.setCellValueFactory(new PropertyValueFactory<>("datumIznajmljivanja"));
		iznajmljenoCol.setPrefWidth(200);

		TableColumn<Iznajmljivanje, Integer> rokCol = new TableColumn<>("Rok");
		rokCol.setCellValueFactory(new PropertyValueFactory<>("rokVracanja"));
		rokCol.setPrefWidth(200);

		TableColumn<Iznajmljivanje, Integer> statusCol = new TableColumn<>("Status");
		statusCol.setCellValueFactory(new PropertyValueFactory<>("vraceno"));
		statusCol.setPrefWidth(200);

		tabelaIznajmljivanja.getColumns().addAll(idCol, knjigaCol, clanCol, iznajmljenoCol, rokCol, statusCol);

		tabelaIznajmljivanja.setItems(iznajmljivanje);

		return tabelaIznajmljivanja;

	}

	private VBox topIznajmi() {
		// TODO Auto-generated method stub
		VBox vbox = new VBox(10);
		vbox.setPadding(new Insets(10));

		HBox red1 = new HBox(10);

		red1.getChildren().addAll(new Label("Izaberi knjigu: "), cmbKnjiga, new Label("Clan: "), cmbClan);

		HBox red2 = new HBox(10);

		btnIznajmi.setOnAction(this::iznajmi);
		btnVratiKnjigu.setOnAction(this::vratiKnjigu);

		red2.getChildren().addAll(new Label("Rok vracanja"), vrijemeRok, btnIznajmi, btnVratiKnjigu);

		vbox.getChildren().addAll(red1, red2);
		return vbox;
	}

	private HBox topClan() {
		// TODO Auto-generated method stub
		HBox hbox = new HBox(10);
		hbox.setPadding(new Insets(10));
		txtID.setPromptText("ID");
		txtIme.setPromptText("Ime");
		txtPrezime.setPromptText("Prezime");
		txtEmail.setPromptText("Email");
		datumUclanjenjaDatePicker.setPromptText("Datum ucljanjivanja");

		HBox red1 = new HBox(10);

		red1.getChildren().addAll(txtID, txtIme, txtPrezime);

		HBox red2 = new HBox(10);

		red2.getChildren().addAll(txtEmail, datumUclanjenjaDatePicker);

		HBox red3 = new HBox(10);

		btnDodajClan.setOnAction(this::dodajClana);
		btnIzmijeniClana.setOnAction(this::izmijeniClana);

		red3.getChildren().addAll(btnDodajClan, btnIzmijeniClana);

		hbox.getChildren().addAll(red1, red2, red3);
		return hbox;
	}

	private Node centerClan() {
		// TODO Auto-generated method stub
		TableColumn<Clan, Integer> idCol = new TableColumn<>("ID");
		idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

		TableColumn<Clan, String> imeCol = new TableColumn<>("Ime");
		imeCol.setCellValueFactory(new PropertyValueFactory<>("ime"));
		imeCol.setPrefWidth(200);

		TableColumn<Clan, String> prezimeCol = new TableColumn<>("Prezime");
		prezimeCol.setCellValueFactory(new PropertyValueFactory<>("prezime"));
		prezimeCol.setPrefWidth(200);

		TableColumn<Clan, String> emailCol = new TableColumn<>("Email");
		emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
		emailCol.setPrefWidth(300);

		TableColumn<Clan, DatePicker> datumCol = new TableColumn<>("Datum");
		datumCol.setCellValueFactory(new PropertyValueFactory<>("datumUclanjenja"));
		datumCol.setPrefWidth(200);

		tabelaClan.getColumns().addAll(idCol, imeCol, prezimeCol, emailCol, datumCol);

		tabelaClan.setItems(clanovi);
		return tabelaClan;
	}

	private Node bottomClan() {
		// TODO Auto-generated method stub
		HBox hbox = new HBox(10);
		hbox.setPadding(new Insets(10));

		btnObrisiSelektovanog.setOnAction(this::obrisiSelektovanogClana);
		btnObrisiSve.setOnAction(this::obrisiSveClanove);
		btnSacuvajClan.setOnAction(this::sacuvajClana);
		btnUcitajClan.setOnAction(this::ucitajClanove);
		hbox.getChildren().addAll(btnObrisiSelektovanog, btnObrisiSve, btnSacuvajClan, btnUcitajClan);
		return hbox;
	}

	private HBox bottomKnjiga() {
		// TODO Auto-generated method stub
		HBox hbox = new HBox(10);
		hbox.setPadding(new Insets(10));
		btnDodaj.setOnAction(this::dodajKnjiga);
		btnIzmijeni.setOnAction(this::izmijeniKnjiga);
		btnObrisiKnjiga.setOnAction(this::orbisiKnjiga);
		btnSacuvajKnjiga.setOnAction(this::sacuvajKnjiga);
		btnUcitajKnjiga.setOnAction(this::ucitajKnjige);

		hbox.getChildren().addAll(btnDodaj, btnIzmijeni, btnObrisiKnjiga, btnSacuvajKnjiga);
		return hbox;
	}

	private VBox leftKnjiga() {
		// TODO Auto-generated method stub
		VBox vbox = new VBox(15);
		vbox.setPadding(new Insets(10));

		txtFilter.setPromptText("Pretrazi: ");

		cmbFilterZanr.setValue("SVE");
		cmbFilterAutor.setValue("SVI");
		boolean dostupno = false;
		boolean nijeDostupno = true;
		cmbFilterStatus.setValue(dostupno);
		cmbFilterStatus.getItems().addAll(dostupno, nijeDostupno);

		btnPrimjeniFilter.setOnAction(this::primjeniFilter);
		btnResetujFilter.setOnAction(this::resetujFilter);

		vbox.getChildren().addAll(new Label("Pretrazi po filteru:"), txtFilter, new Label("Pretrazite po zanru"),
				cmbFilterZanr, new Label("Pretrazite po autoru"), cmbFilterAutor, new Label("pretrazite po statusu"),
				cmbFilterStatus, btnPrimjeniFilter, btnResetujFilter);
		return vbox;
	}

	private VBox rigthKnjiga() {
		// TODO Auto-generated method stub
		VBox vbox = new VBox(20);
		vbox.setPadding(new Insets(10));
		labelUkupno.setText("Ukupno: 0");
		labelDostupno.setText("Dostupno: 0");
		labelIznajmljeno.setText("Iznajmljeno: 0");

		vbox.getChildren().addAll(labelUkupno, labelDostupno, labelIznajmljeno);
		return vbox;
	}

	private Node centerKnjiga() {
		// TODO Auto-generated method stub
		TableColumn<Knjiga, Integer> idCol = new TableColumn<>("ID");
		idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

		TableColumn<Knjiga, String> naslovCol = new TableColumn<>("Naslov");
		naslovCol.setCellValueFactory(new PropertyValueFactory<>("naslov"));
		naslovCol.setPrefWidth(200);

		TableColumn<Knjiga, String> autorCol = new TableColumn<>("Autor");
		autorCol.setCellValueFactory(new PropertyValueFactory<>("autor"));
		autorCol.setPrefWidth(200);

		TableColumn<Knjiga, String> zanrCol = new TableColumn<>("Zanr");
		zanrCol.setCellValueFactory(new PropertyValueFactory<>("zanr"));
		zanrCol.setPrefWidth(150);

		TableColumn<Knjiga, Integer> godineCol = new TableColumn<>("Godine");
		godineCol.setCellValueFactory(new PropertyValueFactory<>("godina"));
		godineCol.setPrefWidth(150);

		TableColumn<Knjiga, Boolean> dostupnaCol = new TableColumn<>("Dostupna");
		dostupnaCol.setCellValueFactory(new PropertyValueFactory<>("dostupna"));
		dostupnaCol.setPrefWidth(150);

		tabelaKnjiga.getColumns().addAll(idCol, naslovCol, autorCol, zanrCol, godineCol, dostupnaCol);

		tabelaKnjiga.setItems(knjige);
		return tabelaKnjiga;
	}

	private HBox topKniga() {
		// TODO Auto-generated method stub
		HBox hbox = new HBox(10);
		hbox.setPadding(new Insets(10));

		txtIDKnjige.setPromptText("ID");
		txtNaslov.setPromptText("Naslov");
		txtAutor.setPromptText("Autor");
		txtZanr.setPromptText("Zanr");
		txtGodina.setPromptText("Godina");

		hbox.getChildren().addAll(txtIDKnjige, txtNaslov, txtAutor, txtZanr, txtGodina);
		return hbox;
	}

	private void dodajKnjiga(ActionEvent actionevent1) {
		if (txtIDKnjige.getText().isEmpty() || txtNaslov.getText().isEmpty() || txtAutor.getText().isEmpty()
				|| txtZanr.getText().isEmpty() || txtGodina.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR, "Unesite sva polja").showAndWait();
			return;
		}
		String naslov = txtNaslov.getText();
		String autor = txtAutor.getText();
		String zanr = txtZanr.getText();
		int godina;
		int id;
		try {
			id = Integer.parseInt(txtIDKnjige.getText());
			godina = Integer.parseInt(txtGodina.getText());
		} catch (NumberFormatException nfe) {
			new Alert(Alert.AlertType.ERROR, "Godine i ID moraju biti broj").showAndWait();
			return;
		}

		Knjiga knjiga = new Knjiga(id, naslov, autor, zanr, godina, true);

		sveKnjige.addAll(knjiga);
		tabelaKnjiga.setItems(sveKnjige);
		azurirajFilterZanrAutor();
		azurirajKnjiguIznajmljivanje();
		statistikaLabel();

		txtIDKnjige.clear();
		txtNaslov.clear();
		txtAutor.clear();
		txtZanr.clear();
		txtGodina.clear();
	}

	private void izmijeniKnjiga(ActionEvent actionevent1) {
		Knjiga selektovana = tabelaKnjiga.getSelectionModel().getSelectedItem();
		if (selektovana == null) {
			new Alert(Alert.AlertType.ERROR, "Selektujte knjigu").showAndWait();
			return;
		}
		if (txtIDKnjige.getText().isEmpty() || txtNaslov.getText().isEmpty() || txtAutor.getText().isEmpty()
				|| txtZanr.getText().isEmpty() || txtGodina.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR, "Unesite sva polja").showAndWait();
			return;
		}
		int id = Integer.parseInt(txtIDKnjige.getText());
		String naslov = txtNaslov.getText();
		String autor = txtAutor.getText();
		String zanr = txtZanr.getText();
		int godina;
		try {
			godina = Integer.parseInt(txtGodina.getText());
		} catch (NumberFormatException nfe) {
			new Alert(Alert.AlertType.ERROR, "Godine moraju biti broj").showAndWait();
			return;
		}

		Knjiga novaKnjiga = new Knjiga(id, naslov, autor, zanr, godina, true);

		int index = sveKnjige.indexOf(selektovana);

		sveKnjige.set(index, novaKnjiga);
		tabelaKnjiga.refresh();
		statistikaLabel();

		txtIDKnjige.clear();
		txtNaslov.clear();
		txtAutor.clear();
		txtZanr.clear();
		txtGodina.clear();

	}

	private void orbisiKnjiga(ActionEvent actionevent1) {
		Knjiga selektovan = tabelaKnjiga.getSelectionModel().getSelectedItem();
		if (selektovan == null) {
			new Alert(Alert.AlertType.ERROR, "Selektujte knjigu").showAndWait();
			return;
		}
		sveKnjige.remove(selektovan);
		statistikaLabel();
	}

	private void ucitajKnjige(ActionEvent actionevent1) {
		File file = new File("Knjige.txt");
		if (!file.exists())
			return;

		try (Scanner sc = new Scanner(file)) {
			sveKnjige.clear();

			while (sc.hasNextLine()) {
				String linija = sc.nextLine();
				String[] dijelovi = linija.split(";");

				int id = Integer.parseInt(dijelovi[0]);
				String naslov = dijelovi[1];
				String autor = dijelovi[2];
				String zanr = dijelovi[3];
				int godina = Integer.parseInt(dijelovi[4]);
				boolean dostupna = Boolean.parseBoolean(dijelovi[5]);

				sveKnjige.add(new Knjiga(id, naslov, autor, zanr, godina, dostupna));

				// Ažuriraj nextID
				if (id >= sledeciIDKnjige) {
					sledeciIDKnjige = id + 1;
				}
			}

			tabelaKnjiga.setItems(sveKnjige);
			azurirajFilterZanrAutor();
			statistikaLabel();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void sacuvajKnjiga(ActionEvent actionevent1) {
		try (PrintWriter pw = new PrintWriter("Knjige.txt")) {
			for (Knjiga k : sveKnjige) {
				pw.println(k.getId() + ";" + k.getNaslov() + ";" + k.getAutor() + ";" + k.getZanr() + ";"
						+ k.getGodina() + ";" + k.isDostupna());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void statistikaLabel() {
		ObservableList<Knjiga> prikazani = tabelaKnjiga.getItems();
		int ukupno = prikazani.size();
		int dostupno = 0;
		int iznajmljeno = 0;
		labelUkupno.setText("Ukupno " + ukupno);
		for (Knjiga k : prikazani) {
			if (k.isDostupna()) {
				dostupno++;
			} else if (!k.isDostupna()) {
				iznajmljeno++;
			}
		}
		labelDostupno.setText("Dostupno " + dostupno);
		labelIznajmljeno.setText("Iznajmljeno " + iznajmljeno);
	}

	private void primjeniFilter(ActionEvent actionevent1) {
		String filter = txtFilter.getText().toLowerCase();
		String cmbZanr = cmbFilterZanr.getValue();
		String cmbAutor = cmbFilterAutor.getValue();
		boolean cmbStatus = cmbFilterStatus.getValue();

		ObservableList<Knjiga> filtrirani = FXCollections.observableArrayList();

		for (Knjiga k : sveKnjige) {

			boolean matchPretraga = k.getNaslov().toLowerCase().contains(filter)
					|| k.getZanr().toLowerCase().contains(filter);

			boolean matchZanr = cmbZanr.equals("SVE") || k.getZanr().equals(cmbZanr);

			boolean matchAutor = cmbAutor.equals("SVI") || k.getAutor().equals(cmbAutor);

			// ispravljena greska
			boolean matchStatus = (cmbStatus == k.isDostupna());

			if (matchPretraga && matchZanr && matchAutor && matchStatus) {
				filtrirani.add(k);
			}

		}
		tabelaKnjiga.setItems(filtrirani);
	}

	private void resetujFilter(ActionEvent actionevent1) {
		txtFilter.clear();
		cmbFilterZanr.setValue("SVE");
		cmbFilterAutor.setValue("SVI");
		cmbFilterStatus.setValue(true);

		tabelaKnjiga.setItems(sveKnjige);
	}

	private void azurirajFilterZanrAutor() {
		cmbFilterZanr.getItems().clear();
		cmbFilterAutor.getItems().clear();
		cmbFilterZanr.getItems().add("SVE");
		cmbFilterAutor.getItems().add("SVI");
		for (Knjiga k : sveKnjige) {
			if (!cmbFilterZanr.getItems().contains(k.getZanr())) {
				cmbFilterZanr.getItems().add(k.getZanr());
			}
			if (!cmbFilterAutor.getItems().contains(k.getAutor())) {
				cmbFilterAutor.getItems().add(k.getAutor());
			}
		}
		cmbFilterAutor.setValue("SVI");
		cmbFilterZanr.setValue("SVE");
	}

	public void azurirajKnjiguIznajmljivanje() {
		cmbKnjiga.getItems().clear();
		for (Knjiga k : sveKnjige) {
			if (k.isDostupna()) {
				cmbKnjiga.getItems().add(k);
			}
		}
	}

	public void azurirajClanaIznajmljivanje() {
		cmbClan.getItems().clear();
		for (Clan c : clanovi) {
			if (!cmbClan.getItems().contains(c)) {
				cmbClan.getItems().add(c);
			}
		}
	}

	private void dodajClana(ActionEvent actionevent1) {
		if (txtID.getText().isEmpty() || txtIme.getText().isEmpty() || txtPrezime.getText().isEmpty()
				|| txtEmail.getText().isEmpty() || datumUclanjenjaDatePicker.getValue() == null) {
			new Alert(Alert.AlertType.ERROR, "Unesite sva polja").showAndWait();
			return;
		}
		int id;
		try {
			id = Integer.parseInt(txtID.getText());
		} catch (NumberFormatException nfe) {
			new Alert(Alert.AlertType.ERROR, "Unesite broj u polje ID").showAndWait();
			return;
		}
		String ime = txtIme.getText();
		String prezime = txtPrezime.getText();
		String email = txtEmail.getText();
		LocalDate datumUclanjivanja = datumUclanjenjaDatePicker.getValue();

		Clan clan = new Clan(id, ime, prezime, email, datumUclanjivanja);

		clanovi.add(clan);
		azurirajClanaIznajmljivanje();

	}

	private void izmijeniClana(ActionEvent actionevent1) {
		Clan selektovan = tabelaClan.getSelectionModel().getSelectedItem();
		if (selektovan == null) {
			new Alert(Alert.AlertType.ERROR, "Izaberite jednog clana");
			return;
		}
		if (txtID.getText().isEmpty() || txtIme.getText().isEmpty() || txtPrezime.getText().isEmpty()
				|| txtEmail.getText().isEmpty() || datumUclanjenjaDatePicker.getValue() == null) {
			new Alert(Alert.AlertType.ERROR, "Unesite sva polja").showAndWait();
			return;
		}
		int id;
		try {
			id = Integer.parseInt(txtID.getText());
		} catch (NumberFormatException nfe) {
			new Alert(Alert.AlertType.ERROR, "Unesite broj u polje ID").showAndWait();
			return;
		}
		String ime = txtIme.getText();
		String prezime = txtPrezime.getText();
		String email = txtEmail.getText();
		LocalDate datumUclanjivanja = datumUclanjenjaDatePicker.getValue();

		Clan novi = new Clan(id, ime, prezime, email, datumUclanjivanja);

		int index = clanovi.indexOf(selektovan);
		clanovi.set(index, novi);
		azurirajClanaIznajmljivanje();
		txtID.clear();
		txtIme.clear();
		txtPrezime.clear();
		txtEmail.clear();
		datumUclanjenjaDatePicker.setValue(null);
	}

	private void obrisiSelektovanogClana(ActionEvent actionevent1) {
		Clan select = tabelaClan.getSelectionModel().getSelectedItem();
		if (select == null) {
			new Alert(Alert.AlertType.ERROR, "Izaberite jednog clana");
			return;
		}
		clanovi.remove(select);
	}

	private void obrisiSveClanove(ActionEvent actionevent1) {
		clanovi.clear();

	}

	private void sacuvajClana(ActionEvent actionevent1) {
		try (PrintWriter pw = new PrintWriter("Clanovi.txt")) {
			for (Clan c : clanovi) {
				pw.println(c.getId() + ";" + c.getIme() + ";" + c.getPrezime() + ";" + c.getEmail() + ";"
						+ c.getDatumUclanjenja());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void ucitajClanove(ActionEvent actionevent1) {
		File file = new File("Clanovi.txt");
		if (!file.exists()) {
			return;
		}
		try (Scanner sc = new Scanner(file)) {
			clanovi.clear();
			while (sc.hasNextLine()) {
				String s = sc.nextLine();
				String[] d = s.split(";");
				int id = Integer.parseInt(d[0]);
				String ime = d[1];
				String prezime = d[2];
				String email = d[3];
				LocalDate datumUclanjivanja = LocalDate.parse(d[4]);

				clanovi.add(new Clan(id, ime, prezime, email, datumUclanjivanja));

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void iznajmi(ActionEvent actionevent1) {
		Knjiga knjiga = cmbKnjiga.getValue();
		Clan clan = cmbClan.getValue();
		LocalDate rok = vrijemeRok.getValue();

		if (knjiga == null || clan == null || rok == null) {
			return;
		}
		if (!knjiga.isDostupna()) {
			new Alert(Alert.AlertType.ERROR, "Knjiga već iznajmljena!").showAndWait();
			return;
		}
		Iznajmljivanje i = new Iznajmljivanje(generateID(), knjiga, clan, LocalDate.now(), LocalDate.now().plusDays(14),
				false);
		iznajmljivanje.add(i);

		knjiga.setDostupna(false);

		tabelaKnjiga.refresh();
		tabelaIznajmljivanja.refresh();
		azurirajKnjiguIznajmljivanje();
	}

	private void vratiKnjigu(ActionEvent actionevent1) {
		Iznajmljivanje selektovan = tabelaIznajmljivanja.getSelectionModel().getSelectedItem();
		if (selektovan == null) {
			new Alert(Alert.AlertType.ERROR, "Izaberite jednog").showAndWait();
			return;
		}
		if (selektovan.isVraceno()) {
			new Alert(Alert.AlertType.ERROR, "Knjiga je vec vracena").showAndWait();
			return;
		}
		selektovan.setVraceno(true);

		selektovan.getKnjiga().setDostupna(true);

		tabelaKnjiga.refresh();
		tabelaIznajmljivanja.refresh();
		azurirajKnjiguIznajmljivanje();

	}
}
