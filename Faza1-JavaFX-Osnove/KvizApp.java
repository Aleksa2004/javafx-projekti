import java.util.ArrayList;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class KvizApp extends Application{
	private Label pitanje = new Label();
	private Button sledece = new Button("Proveri");
	//private Label bodovi = new Label();
	private RadioButton rb1 = new RadioButton("Odgovor A");
	private RadioButton rb2 = new RadioButton("Odgovor B");
	private RadioButton rb3 = new RadioButton("Odgovor C");
	private ToggleGroup group = new ToggleGroup();
	private ArrayList<PitanjeKvizApp> pitanja = new ArrayList<>();
	int index;
	int tacniOdgovori;

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		BorderPane bp = new BorderPane();
		bp.setPadding(new Insets(10));
		
		pitanja.add(new PitanjeKvizApp("Koji je glavni grad BiH?", "Banja Luka", "Sarajevo", "Mostar", 2));
		pitanja.add(new PitanjeKvizApp("Koja je najveća rijeka u Evropi?", "Dunav", "Volga", "Ren", 2));
		pitanja.add(new PitanjeKvizApp("Koji je najviši vrh na svijetu?", "K2", "Mount Everest", "Mont Blanc", 2));
		pitanja.add(new PitanjeKvizApp("Koliko kontinenata postoji?", "5", "7", "8", 2));
		pitanja.add(new PitanjeKvizApp("Gdje je Eiffelov toranj?", "Italija", "Francuska", "Španija", 2));
		
		index = 0;
		
		
		bp.setTop(top());
		bp.setCenter(center());
		bp.setBottom(bottom());
		
		sledece.setOnAction(this::proveri);
		sledece.setPrefSize(80,50);
		
		rb1.setToggleGroup(group);
		rb2.setToggleGroup(group);
		rb3.setToggleGroup(group);
			
		Scene s = new Scene(bp);
		stage.setScene(s);
		stage.setTitle("KVIZ");
		stage.show();
	}

	private Node bottom() {
		// TODO Auto-generated method stub
		return sledece;
	}

	private Node center() {
		// TODO Auto-generated method stub
		VBox vbox = new VBox(10);
		vbox.getChildren().addAll(rb1,rb2,rb3);
		return vbox;
	}

	private Node top() {
		// TODO Auto-generated method stub
		PitanjeKvizApp prvo = pitanja.get(0);
		pitanje.setText(prvo.tekstPitanja);
		rb1.setText(prvo.odgovorA);
		rb2.setText(prvo.odgovorB);
		rb3.setText(prvo.odgovorC);
		
		return pitanje;
	}

	private void proveri(ActionEvent actionevent1) {
		PitanjeKvizApp trenutno = pitanja.get(index);
		if(rb1.isSelected() && trenutno.tacanOdgovor==1) {
			tacniOdgovori++;
		}else if(rb2.isSelected() && trenutno.tacanOdgovor==2) {
			tacniOdgovori++;
		}else if(rb3.isSelected() && trenutno.tacanOdgovor ==3) {
			tacniOdgovori++;
		}
		index++;
		
		if(index<pitanja.size()) {
			PitanjeKvizApp sledecePitanje = pitanja.get(index);
			
			pitanje.setText(sledecePitanje.tekstPitanja);
			
			rb1.setText(sledecePitanje.odgovorA);
			rb2.setText(sledecePitanje.odgovorB);
			rb3.setText(sledecePitanje.odgovorC);
			group.selectToggle(null);
		}else {
			pitanje.setText("Kraj! Tvoj rezultat " + tacniOdgovori + "/5");
			sledece.setDisable(true);
		}
	}
}
