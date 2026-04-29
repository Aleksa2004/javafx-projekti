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

public class PogodiBroj extends Application {
	private TextField txt = new TextField();
	private Label l1 = new Label();
	private Button btn = new Button("Pokusaj");
	private Button btn2 = new Button("Obrisi sve");
	private int brojPokusaja;
	private int randomBroj;

	public static void main(String[] args) {
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		BorderPane bp = new BorderPane();
		bp.setPadding(new Insets(10));
		bp.setTop(top());
		bp.setCenter(center());
		
		randomBroj = (int) (Math.random() * 101);

		btn.setOnAction(this::probaj);
		btn2.setOnAction(this::brisi);

		btn.setPrefSize(100, 50);
		btn2.setPrefSize(100, 50);

		Scene s = new Scene(bp);

		stage.setScene(s);
		stage.setTitle("POGODI BROJ");
		stage.show();

	}

	private GridPane center() {
		// TODO Auto-generated method stub
		GridPane gp = new GridPane();

		gp.add(btn, 0, 0);
		gp.add(btn2, 0, 1);
		gp.add(l1, 1, 1);

		return gp;
	}

	private Node top() {
		// TODO Auto-generated method stub
		return txt;
	}

	private void probaj(ActionEvent actionevent1) {
		if(txt.getText().isEmpty()) {
			new Alert(Alert.AlertType.ERROR,"Unesite broj").showAndWait();
			return;
		}
		try {
			int broj = Integer.parseInt(txt.getText());
	
			if(broj>randomBroj) {
				brojPokusaja++;
				l1.setText("Broj je veci od zamisljenog broja,broj pokusaja " + brojPokusaja);
			}else if(broj<randomBroj) {
				brojPokusaja++;
				l1.setText("Broj je manji od zamisljenog broja,broj pokusaja " + brojPokusaja);
			}else if(randomBroj==broj) {
				l1.setText("DOKTOREEEEEEEE,presli ste igricu,broj pokusaja " + brojPokusaja);
				++brojPokusaja;
			}
		}catch(NumberFormatException e) {
			new Alert(Alert.AlertType.ERROR,"Morate broj unijeti").showAndWait();
			txt.setText("");
		}
	}

	private void brisi(ActionEvent actionevent1) {
		brojPokusaja=0;
		txt.setText("");
		l1.setText("");
		randomBroj = (int) (Math.random() * 101);
	}
}
