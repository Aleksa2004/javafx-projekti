import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Tajmer extends Application {
	private Label l1 = new Label("00:00:00");
	private Button btnStart = new Button("START");
	private Button btnStop = new Button("STOP");
	private Button btnReset = new Button("RESET");
	private AnimationTimer timer;
	private long startTime = 0;
	private long elapsedTime = 0;
	private boolean running = false;
	
	public static void main(String[] args) {
		launch();
	}
	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		BorderPane bp = new BorderPane();
		
		bp.setPadding(new Insets(10));
		bp.setCenter(center());
		
		btnStart.setOnAction(this::startaj);
		btnStop.setOnAction(this::stop);
		btnReset.setOnAction(this::reset);
		
		timer = new AnimationTimer() {

			@Override
			public void handle(long sada) {
				// TODO Auto-generated method stub
				if(running) {
					//konvertovanje nanosekunda u milisekunde
					long trenutnoVrijeme = (sada - startTime) / 1_000_000 + elapsedTime;
					//konvertovanje u sekunde,minute,sate
					long sekunde = (trenutnoVrijeme/1000)%60;
					long minute = (trenutnoVrijeme /60000)%60;
					long sate = (trenutnoVrijeme/3600000);
					
					l1.setText(String.format("%02d:%02d:%02d", sate,minute,sekunde));
				}
				
			}
			
		};
		
		Scene s = new Scene(bp);
		stage.setScene(s);
		stage.setTitle("TAJMER");
		stage.show();
		
	}
	private Node center() {
		// TODO Auto-generated method stub
		VBox vbox = new VBox(10);
		HBox hbox = new HBox(10);
		
		hbox.getChildren().addAll(btnStart,btnStop,btnReset);
		vbox.getChildren().addAll(l1,hbox);
		
		return vbox;
	}
	private void startaj(ActionEvent actionevent1) {
		if(!running) {
			startTime = System.nanoTime();
			running = true;
			timer.start();
		}
	}
	private void stop(ActionEvent actionevent1) {
		if(running) {
			elapsedTime +=(System.nanoTime() - startTime) / 1_000_000;
			running = false;
			timer.stop();
		}
	}
	private void reset(ActionEvent actionevent1) {
		timer.stop();
		running = false;
		elapsedTime=0;
		startTime = 0;
		l1.setText("00:00:00");
	}

}
