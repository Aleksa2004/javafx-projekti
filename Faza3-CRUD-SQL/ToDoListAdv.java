import java.io.File;
import java.io.PrintWriter;
import java.time.LocalDateTime;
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
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class ToDoListAdv extends Application {
	// buttoni
	private Button obrisiSelektovan = new Button("Obrisi selektovan");
	private Button obrisiSve = new Button("Obrisi sve");
	private Button dodaj = new Button("Dodaj");
	private Button izmijeni = new Button("Izmijeni");
	private Button sacuvaj = new Button("Sacuvaj");
	// checkbox
	// private CheckBox cb = new CheckBox();
	// tabela
	private TableView<Task> tabela = new TableView<>();
	private ObservableList<Task> taskovi = FXCollections.observableArrayList();
	// text
	private TextField txtNaziv = new TextField();
	private TextField txtPrioritet = new TextField();
	private TextField txtKategorija = new TextField();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		ucitajIzFajla();
		BorderPane bp = new BorderPane();
		bp.setPadding(new Insets(20));
		bp.setTop(top());
		bp.setCenter(center());

		obrisiSelektovan.setOnAction(this::orbisiSelect);
		obrisiSve.setOnAction(this::delateAll);
		dodaj.setOnAction(this::dodajUListu);
		izmijeni.setOnAction(this::izmijeniListu);
		sacuvaj.setOnAction(this::sacuvajUFolder);

		Scene s = new Scene(bp, 1200, 600);
		stage.setScene(s);
		stage.setTitle("TO DO LISTA ADV");
		stage.show();
	}

	private Node center() {
		// TODO Auto-generated method stub
		TableColumn<Task, LocalDateTime> vrijemeCol = new TableColumn<>("Datum");
		vrijemeCol.setCellValueFactory(new PropertyValueFactory<>("vrijeme"));
		vrijemeCol.setPrefWidth(200);

		TableColumn<Task, String> nazivCol = new TableColumn<>("Naziv");
		nazivCol.setCellValueFactory(new PropertyValueFactory<>("naziv"));
		nazivCol.setPrefWidth(350);

		TableColumn<Task, String> kategorijaCol = new TableColumn<>("Kategorija");
		kategorijaCol.setCellValueFactory(new PropertyValueFactory<>("kategorija"));
		kategorijaCol.setPrefWidth(200);

		TableColumn<Task, Task.PRIORITET> prioritetCol = new TableColumn<>("Prioritet");
		prioritetCol.setCellValueFactory(new PropertyValueFactory<>("prioritet"));
		prioritetCol.setPrefWidth(200);

		TableColumn<Task, Boolean> cekiranoCol = new TableColumn<>("Cekirano");
		cekiranoCol.setCellValueFactory(new PropertyValueFactory<>("cekirano"));
		cekiranoCol.setPrefWidth(200);
		cekiranoCol.setCellFactory(col -> new TableCell<Task, Boolean>() {
			private final CheckBox checkBox = new CheckBox();

			protected void updateItem(Boolean item, boolean empty) {
				super.updateItem(item, empty);

				if (empty) {
					// ako nema taska u redu,nemoj prikazati checkbox
					setGraphic(null);
				} else {
					checkBox.setSelected(item != null && item);
					checkBox.setOnAction(e -> {
						Task task = getTableView().getItems().get(getIndex());
						task.setCekirano(checkBox.isSelected());
						
						//sql
						TaskDAO.izmijeniTaskove(task);
					});
					setGraphic(checkBox);
				}
			}
		});

		tabela.getColumns().addAll(vrijemeCol, nazivCol, kategorijaCol, prioritetCol, cekiranoCol);

		tabela.setItems(taskovi);

		return tabela;
	}

	private Node top() {
		// TODO Auto-generated method stub
		HBox hbox = new HBox(10);
		hbox.setPadding(new Insets(10));

		txtNaziv.setPromptText("Naziv zadatka");
		txtKategorija.setPromptText("Kategorija");
		txtPrioritet.setPromptText("VISOK/SREDNJI/NIZAK");

		hbox.getChildren().addAll(new Label("Naziv"), txtNaziv, new Label("Kategorija:"), txtKategorija,
				new Label("Prioritet:"), txtPrioritet, dodaj, izmijeni, obrisiSelektovan, obrisiSve, sacuvaj);

		return hbox;
	}

	private void orbisiSelect(ActionEvent actionevent1) {
		Task odredjeni = tabela.getSelectionModel().getSelectedItem();
		if (odredjeni == null) {
			new Alert(Alert.AlertType.ERROR, "Selektujte jedan").showAndWait();
			return;
		}
		tabela.getItems().remove(odredjeni);
	}

	private void delateAll(ActionEvent actionevent1) {
		taskovi.clear();
		txtNaziv.clear();
		txtKategorija.clear();
		txtPrioritet.clear();
	}

	private void dodajUListu(ActionEvent actionevent1) {
		if (txtNaziv.getText().isEmpty() || txtPrioritet.getText().isEmpty() || txtKategorija.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR, "Unesite prvo text").showAndWait();
			return;
		}
		String naziv = txtNaziv.getText();
		String kategorija = txtKategorija.getText();
		String prioritetText = txtPrioritet.getText().toUpperCase();

		Task.PRIORITET prioritet;
		try {
			prioritet = Task.PRIORITET.valueOf(prioritetText);
		} catch (IllegalArgumentException e) {
			new Alert(Alert.AlertType.ERROR, "Prioritet mora biti:VISOK,SREDNJI ili NIZAK").showAndWait();
			return;
		}
		Task task = new Task(LocalDateTime.now(), naziv, kategorija, prioritet, false);

		taskovi.add(task);
		TaskDAO.dodajTask(task);
		
		ucitajIzFajla();
		txtNaziv.clear();
		txtKategorija.clear();
		txtPrioritet.clear();
	}

	private void izmijeniListu(ActionEvent actionevent1) {
		Task selektovan = tabela.getSelectionModel().getSelectedItem();
		if (selektovan == null) {
			new Alert(Alert.AlertType.ERROR, "Selektujte task za izmjenu").showAndWait();
			return;
		}
		
		if (txtNaziv.getText().isEmpty() || txtPrioritet.getText().isEmpty() || txtKategorija.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR, "Popunite polja za izmjenu").showAndWait();
			return;
		}
		String prioritetText = txtPrioritet.getText().toUpperCase();
		Task.PRIORITET prioritet;
		try {
			prioritet = Task.PRIORITET.valueOf(prioritetText);
		} catch (IllegalArgumentException e) {
			new Alert(Alert.AlertType.ERROR, "Prioritet mora biti: VISOK, SREDNJI ili NIZAK").showAndWait();
			return;
		}
		// novi task za izmjenjenim podacima
		Task novi = new Task(selektovan.getVrijeme(), txtNaziv.getText(), txtKategorija.getText(), prioritet,
				selektovan.getCekirano());
		// zamjena starog i novog
		int index = taskovi.indexOf(selektovan);
		taskovi.set(index, novi);
		
		//sql
		TaskDAO.izmijeniTaskove(novi);

		txtNaziv.clear();
		txtKategorija.clear();
		txtPrioritet.clear();

		tabela.refresh();
	}

	private void sacuvajUFolder(ActionEvent actionevent1) {
		try (PrintWriter pw = new PrintWriter("ToDo.txt")) {
			for (Task t : taskovi) {
				pw.println(t.getVrijeme() + ";" + t.getNaziv() + ";" + t.getKategorija() + ";" + t.getPrioritet() + ";"
						+ t.getCekirano());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void ucitajIzFajla() {
		/*File file = new File("ToDo.txt");
		if (!file.exists()) {
			return;
		}
		try (Scanner sc = new Scanner(file)) {
			while (sc.hasNextLine()) {
				String linija = sc.nextLine();
				String[] dijelovi = linija.split(";");
				LocalDateTime l = LocalDateTime.parse(dijelovi[0]);
				String naziv = dijelovi[1];
				String kategorija = dijelovi[2];
				Task.PRIORITET prioritet = Task.PRIORITET.valueOf(dijelovi[3]);
				boolean cekirano = Boolean.parseBoolean(dijelovi[4]);

				taskovi.add(new Task(l, naziv, kategorija, prioritet, cekirano));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}*/
		//sql
		taskovi.clear();
		taskovi.addAll(TaskDAO.ucitajTaskove());
		tabela.setItems(taskovi);
	}

}
