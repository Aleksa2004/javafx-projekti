import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class ToDoList extends Application{
	private TextField txt = new TextField();
	private Button obrisi = new Button("ObrisiSve");
	private Button dodajBtn = new Button("Dodaj");
	//private CheckBox box = new CheckBox();
	private ListView<String> lista = new ListView<>();
	private Button obrisi2 = new Button("Obrisi");
	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		BorderPane bp = new BorderPane();
		bp.setPadding(new Insets(10));
		bp.setTop(top());
		bp.setCenter(center());
		
		obrisi.setOnAction(this::brisi);
		dodajBtn.setOnAction(this::dodaj);
		obrisi2.setOnAction(this::obrisiOdredjeni);
		
		obrisi.setPrefSize(70, 50);
		dodajBtn.setPrefSize(70, 50);
		obrisi2.setPrefSize(70, 50);
		
		
		Scene s = new Scene(bp);
		stage.setScene(s);
		stage.setTitle("TO DO LISTA");
		stage.show();
		
		
	}
	private GridPane center() {
		// TODO Auto-generated method stub
		GridPane gp = new GridPane();
		gp.setVgap(10);
		gp.setHgap(10);
		gp.setPadding(new Insets(10));
		
		lista.setPrefHeight(200);
		lista.setPrefWidth(300);
		
		gp.add(lista, 0, 0);
		gp.add(dodajBtn, 0, 1);
		gp.add(obrisi, 1, 1);
		gp.add(obrisi2, 2, 1);
		
		return gp;
	}
	private Node top() {
		// TODO Auto-generated method stub
		return txt;
	}
	public static void main(String[] args) {
		launch();
	}
	private void brisi(ActionEvent actionevent1) {
	lista.getItems().clear();
		
	}
	private void dodaj(ActionEvent actionevent1) {
		if(txt.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR,"Unesite text").showAndWait();
			return;
		}
		int broj = lista.getItems().size() + 1;
		lista.getItems().add(broj + "."+ txt.getText());
		txt.setText("");
	
	}
	private void obrisiOdredjeni(ActionEvent actionevent1) {
		
		String odredjeni = lista.getSelectionModel().getSelectedItem();
		if(odredjeni == null) {
			new Alert(Alert.AlertType.ERROR,"Selectujte jedan").showAndWait();
			return;
		}
		lista.getItems().remove(odredjeni);
	}

}
