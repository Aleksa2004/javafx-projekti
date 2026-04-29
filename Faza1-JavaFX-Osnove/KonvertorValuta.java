import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;

import javafx.stage.Stage;

public class KonvertorValuta extends Application{
	private TextField txt1 = new TextField();
	private TextField txt2 = new TextField();
	private ComboBox<String> combo1 = new ComboBox<>();
	private ComboBox<String> combo2= new ComboBox<>();
	//private CheckBox box1 = new CheckBox();
	//private CheckBox box2 = new CheckBox();
	private Button obrisati = new Button("Brisi");
	private Button konvertuj = new Button("Konvertuj");
	double rezultat;
	
	
	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		BorderPane bp = new BorderPane();
		bp.setPadding(new Insets(20));
		
		bp.setTop(topcina());
		bp.setCenter(centar());
		
		
		txt2.setEditable(false);
		
		obrisati.setOnAction(this::brisi);
		obrisati.setPrefSize(80,50);
		
		konvertuj.setOnAction(this::konvert);
		konvertuj.setPrefSize(80,50);
		
		Scene s = new Scene(bp);
		stage.setScene(s);
		stage.setTitle("KONVERTOR");
		stage.show();
		
	}
	private GridPane centar() {
		// TODO Auto-generated method stub
		GridPane gp = new GridPane();
		gp.setHgap(10);
		gp.setVgap(10);
		gp.setPadding(new Insets(10));
		
		gp.add(obrisati, 0, 2);
		gp.add(konvertuj, 1, 2);
		
		combo1.getItems().addAll("KM","RSD","EUR");
		combo2.getItems().addAll("KM","RSD","EUR");
		
		//default
		combo1.setValue("KM");
		combo2.setValue("EUR");
		
		gp.add(txt1, 0, 0);
		gp.add(combo1, 1, 0);
		gp.add(txt2, 0, 1);
		gp.add(combo2, 1, 1);
		
		
		
		
		return gp;
	}
	private Node topcina() {
		// TODO Auto-generated method stub
		Label label = new Label("Konvertor valuta Slavenko Radovic");
		return label;
	}
	public static void main(String[] args) {
		launch();
	}
	private void brisi(ActionEvent actionevent1) {
		rezultat = 0;
		txt1.setText("");
		txt2.setText("");
		
	}
	private void konvert(ActionEvent event) {
		if(txt1.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR,"Unesite broj").showAndWait();
			return;
		}
		double broj = Double.parseDouble(txt1.getText());
		
		String izValute = combo1.getValue();
		String uValutu = combo2.getValue();
		
		
		if(izValute.equals("KM") && uValutu.equals("RSD")) {
			rezultat = broj * 60;
		}else if(izValute.equals("KM") && uValutu.equals("EUR")) {
			rezultat = broj / 1.92;
		}else if(izValute.equals("KM") && uValutu.equals("KM")) {
			rezultat = broj;
		}else if(izValute.equals("RSD") && uValutu.equals("RSD")) {
			rezultat = broj;
		}else if(izValute.equals("RSD") && uValutu.equals("KM")) {
			rezultat = broj/60;
		}else if(izValute.equals("RSD") && uValutu.equals("EUR")) {
			rezultat=broj /120;
		}else if(izValute.equals("EUR") && uValutu.equals("EUR")) {
			rezultat = broj;
		}else if(izValute.equals("EUR") && uValutu.equals("KM")) {
			rezultat = broj *1.92;
		}else if(izValute.equals("EUR") && uValutu.equals("RSD")) {
			rezultat = broj *120;
		}
		txt2.setText(String.valueOf(rezultat));
	}

}
