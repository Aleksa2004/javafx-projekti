import java.io.File;
import java.io.FileWriter;
import java.util.Optional;
import java.util.Scanner;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class Notepad extends Application {
	private MenuBar menuBar = new MenuBar();
	private TextArea textArea = new TextArea();
	private Label statusBar = new Label("Rijeci: 0 Karakteri 0");

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		BorderPane bp = new BorderPane();
		bp.setTop(menuBar);
		bp.setCenter(textArea);
		bp.setBottom(statusBar);
		// ne treba horiznostalni skrol
		textArea.setWrapText(true);

		Menu fileMenu = new Menu("File");
		MenuItem newItem = new MenuItem("New");
		MenuItem openItem = new MenuItem("Open");
		MenuItem saveItem = new MenuItem("Save");
		MenuItem exitItem = new MenuItem("Exit");

		newItem.setOnAction(e -> {
			Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
			alert.setTitle("Notepad");
			alert.setHeaderText("Zelite li sacuvati izmjenje?");
			alert.setContentText("Ako ne sacuvate,izmjene ce biti izgubljene.");
			ButtonType save = new ButtonType("Sacuvaj");
			ButtonType nemoj = new ButtonType("Ne cuvaj");
			ButtonType cancel = new ButtonType("Otkazi");
			alert.getButtonTypes().setAll(save, nemoj, cancel);

			Optional<ButtonType> rez = alert.showAndWait();

			if (rez.get() == save) {
				FileChooser fileChooser = new FileChooser();
				fileChooser.setTitle("Save File");
				fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
				File file = fileChooser.showSaveDialog(stage);

				if (file != null) {
					try {
						FileWriter writer = new FileWriter(file);
						writer.write(textArea.getText());
						writer.close();
					} catch (Exception ex) {
						ex.printStackTrace();
					}

				}
			} else if (rez.get() == nemoj) {
				textArea.clear();
			}
		});
		newItem.setAccelerator(new KeyCodeCombination(KeyCode.N, KeyCombination.CONTROL_DOWN));

		fileMenu.getItems().addAll(newItem, openItem, saveItem, exitItem);
		menuBar.getMenus().add(fileMenu);
		
		exitItem.setAccelerator(new KeyCodeCombination(KeyCode.F4, KeyCombination.ALT_DOWN));
		//exitItem.setOnAction(e -> stage.close());
		stage.setOnCloseRequest(e->{
			Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
			alert.setTitle("Notepad");
			alert.setHeaderText("Da li zelite da sacuvate fajl?");
			alert.setContentText("Ako ne sacuvate,izmjene ce biti izgubljene.");
			ButtonType da = new ButtonType("Sacuvaj");
			ButtonType ne = new ButtonType("Ne,izadji");
			alert.getButtonTypes().setAll(da,ne);
			Optional<ButtonType> r = alert.showAndWait();
			
			if(r.get()==da) {
				FileChooser fileChooser = new FileChooser();
				fileChooser.setTitle("Save File");
				// dobija listu filtera za tipove fajlova i sa add dodaje novi filter
				fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
				File file = fileChooser.showSaveDialog(stage);

				if (file != null) {
					try {
						FileWriter writer = new FileWriter(file);
						writer.write(textArea.getText());
						writer.close();
					} catch (Exception ex) {
						ex.printStackTrace();
					}

				}
			}else {
				stage.close();
			}
		});
		
		openItem.setOnAction(e -> {
			FileChooser fileChooser = new FileChooser();
			fileChooser.setTitle("Open File");
			fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
			File file = fileChooser.showOpenDialog(stage);
			if (file != null) {
				try {
					Scanner scanner = new Scanner(file);
					String s = "";
					while (scanner.hasNextLine()) {
						s += scanner.nextLine() + "\n";
					}
					scanner.close();
					textArea.setText(s);
				} catch (Exception ex) {
					ex.printStackTrace();
				}

			}

		});
		openItem.setAccelerator(new KeyCodeCombination(KeyCode.O, KeyCombination.CONTROL_DOWN));
		Menu fontMenu = new Menu("Font");
		MenuItem s12 = new MenuItem("12px");
		MenuItem s14 = new MenuItem("14px");
		MenuItem s16 = new MenuItem("16px");
		MenuItem s18 = new MenuItem("18px");
		MenuItem s20 = new MenuItem("20px");

		s12.setOnAction(e -> textArea.setStyle("-fx-font-size: 12px;"));
		s14.setOnAction(e -> textArea.setStyle("-fx-font-size: 14px;"));
		s16.setOnAction(e -> textArea.setStyle("-fx-font-size: 16px;"));
		s18.setOnAction(e -> textArea.setStyle("-fx-font-size: 18px;"));
		s20.setOnAction(e -> textArea.setStyle("-fx-font-size: 20px;"));

		fontMenu.getItems().addAll(s12, s14, s16, s18, s20);
		menuBar.getMenus().addAll(fontMenu);

		saveItem.setOnAction(e -> {
			FileChooser fileChooser = new FileChooser();
			fileChooser.setTitle("Save File");
			// dobija listu filtera za tipove fajlova i sa add dodaje novi filter
			fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
			File file = fileChooser.showSaveDialog(stage);

			if (file != null) {
				try {
					FileWriter writer = new FileWriter(file);
					writer.write(textArea.getText());
					writer.close();
				} catch (Exception ex) {
					ex.printStackTrace();
				}

			}
		});
		saveItem.setAccelerator(new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN));
		Menu editMenu = new Menu("Edit");
		MenuItem copyItem = new MenuItem("Copy");
		MenuItem cutItem = new MenuItem("Cut");
		MenuItem pasteItem = new MenuItem("Paste");
		MenuItem selectAll = new MenuItem("SelectAll");

		copyItem.setOnAction(e -> textArea.copy());
		cutItem.setOnAction(e -> textArea.cut());
		pasteItem.setOnAction(e -> textArea.paste());
		selectAll.setOnAction(e -> textArea.selectAll());

		editMenu.getItems().addAll(copyItem, cutItem, pasteItem, selectAll);
		menuBar.getMenus().add(editMenu);

		Menu helpMenu = new Menu("Help");
		MenuItem aboutItem = new MenuItem("About");

		helpMenu.getItems().add(aboutItem);
		menuBar.getMenus().add(helpMenu);

		aboutItem.setOnAction(e -> {
			Alert alert = new Alert(Alert.AlertType.INFORMATION);
			alert.setTitle("About Notepad");
			alert.setHeaderText("Obicna Notepad aplikacija");
			alert.setContentText("Verzija 1.0\nNapravio: Aleksa\nJavaFX Notepad projekat");
			alert.showAndWait();
		});
		// addListener gleda ima li promjena u radnji
		textArea.textProperty().addListener((obs, oldText, newText) -> {
			int znakovi = newText.length();
			int rijeci = newText.trim().isEmpty() ? 0 : newText.trim().split("\\s+").length;// razdvaja teskst preko
																							// jedan ili vise
																							// white-space karaktera //
																							// (\\s+)
			statusBar.setText("Rijeci: " + rijeci + " Karakteri: " + znakovi);
		});

		Scene s = new Scene(bp);
		stage.setScene(s);
		stage.setTitle("NOTEPAD");
		stage.show();
	}

}
