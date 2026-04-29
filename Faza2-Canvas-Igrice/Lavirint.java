import java.awt.Point;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
//import javafx.scene.effect.Light.Point;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Lavirint extends Application {
	
	
	private Canvas canvas;
	private GraphicsContext gc;

	private final int velicinaPolja = 30;

	private String pravac = "DESNO";

	private Point igrac = new Point(1, 1);
	private Point cilj = new Point(18, 18);

	private int[][] mapa = { 
			{ 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 },
			{ 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
			{ 1, 0, 1, 1, 1, 1, 1, 0, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1 },
			{ 1, 0, 1, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 0, 1 },
			{ 1, 0, 1, 0, 1, 0, 1, 1, 1, 0, 1, 0, 1, 1, 1, 1, 0, 1, 0, 1 },
			{ 1, 0, 1, 0, 1, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 1, 0, 1, 0, 1 },
			{ 1, 0, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 0, 1, 1, 0, 1, 0, 1 },
			{ 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 0, 1 },
			{ 1, 1, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 0, 1, 0, 1 },
			{ 1, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1 },
			{ 1, 0, 1, 0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 0, 1 },
			{ 1, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 0, 1 },
			{ 1, 0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 0, 1, 0, 1 },
			{ 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 1 },
			{ 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1 },
			{ 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 1, 0, 1 },
			{ 1, 0, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 0, 1 },
			{ 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1 },
			{ 1, 0, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 0, 1 },
			{ 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 } };

	private final int sirina = mapa[0].length;
	private final int visina = mapa.length;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		canvas = new Canvas(velicinaPolja * sirina, velicinaPolja * visina);
		gc = canvas.getGraphicsContext2D();

		BorderPane bp = new BorderPane();
		bp.setCenter(canvas);
		
		pokreniSebe();
		nacrtajIgru();
		
		Scene s = new Scene(bp);

		s.setOnKeyPressed(e -> {
			int novaX = igrac.x;
			int novaY = igrac.y;
			switch (e.getCode()) {
			case UP:
			case W:
				novaY--;
				break;
			case DOWN:
			case S:
				novaY++;
				break;
			case RIGHT:
			case D:
				novaX++;
				break;
			case LEFT:
			case A:
				novaX--;
				break;
			case R:
				restart();
				return;
			default:
				break;
			}
			if (novaX < 0 || novaX >= sirina || novaY < 0 || novaY >= visina) {
				return;
			}
			if (mapa[novaY][novaX] == 0) {
				igrac.x = novaX;
				igrac.y = novaY;
				nacrtajIgru();
			}
			if(igrac.equals(cilj)) {
				new Alert(Alert.AlertType.INFORMATION,"DOKTOREEEEEEEE").showAndWait();
				igrac = new Point(1,1);
				return;
			}
			
		});
		stage.setScene(s);
		stage.setTitle("LAVIRINT");
		stage.show();

	}

	private void restart() {
		// TODO Auto-generated method stub
		igrac = new Point(1,1);
		nacrtajIgru();
	}


	private void pokreniSebe() {
		// TODO Auto-generated method stub

		Point novaPozicija = new Point(igrac.x, igrac.y);

		if (pravac.equals("DESNO")) {
			novaPozicija.x++;
		}else if(pravac.equals("GORE")) {
			novaPozicija.y--;
		}else if(pravac.equals("DOLJE")) {
			novaPozicija.y++;
		}else {
			novaPozicija.x--;
		}
		if (mapa[novaPozicija.y][novaPozicija.x] == 0) {
			igrac = novaPozicija;
		}
		

	}

	private void nacrtajIgru() {
		// TODO Auto-generated method stub
		for (int y = 0; y < visina; y++) {
			for (int x = 0; x < sirina; x++) {
				if (mapa[y][x] == 1) {
					gc.setFill(Color.BLACK);
					gc.fillRect(x * velicinaPolja, y * velicinaPolja, velicinaPolja, velicinaPolja);
				} else {
					gc.setFill(Color.WHITE);
					gc.fillRect(x * velicinaPolja, y * velicinaPolja, velicinaPolja, velicinaPolja);
				}
			}
		}
		gc.setFill(Color.BLUE);
		gc.fillRect(igrac.x * velicinaPolja, igrac.y * velicinaPolja, velicinaPolja, velicinaPolja);

		gc.setFill(Color.GREEN);
		gc.fillRect(cilj.x * velicinaPolja, cilj.y * velicinaPolja, velicinaPolja, velicinaPolja);

	}

}
