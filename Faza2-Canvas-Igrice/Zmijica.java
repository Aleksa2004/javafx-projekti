
import java.util.ArrayList;
import java.util.List;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
//import javafx.scene.effect.Light.Point;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.awt.Point;

public class Zmijica extends Application {
	private Canvas canvas;
	private GraphicsContext gc;
	private AnimationTimer brojalica;

	// zmija - lista koordinata
	private List<Point> zmija = new ArrayList<>();

	// jabuka
	private Point jabuka = new Point(15, 7);// (300px,140px)

	// pravac kretanja
	private String pravac = "DESNO";

	private final int velicinaPolja = 20;
	private final int sirina = 20;
	private final int visina = 20;

	public static void main(String[] args) {
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		canvas = new Canvas(sirina * velicinaPolja, visina * velicinaPolja);
		gc = canvas.getGraphicsContext2D();

		zmija.add(new Point(10, 10));// glava
		zmija.add(new Point(9, 10));// tijelo
		zmija.add(new Point(8, 10));// rep

		// game loop
		startGame();
		// samo crtez zmije i jabuke,nista drugo
		// nacrtajIgru(gc);

		BorderPane bp = new BorderPane();
		bp.setCenter(canvas);

		Scene s = new Scene(bp);
		// KONTROLE TASTATURE
		s.setOnKeyPressed(e -> {
			switch (e.getCode()) {
			case UP:
			case W:
				if (!pravac.equals("DOLJE")) {
					pravac = "GORE";
				}
				break;
			case DOWN:
			case S:
				if (!pravac.equals("GORE")) {
					pravac = "DOLJE";
				}
				break;
			case LEFT:
			case A:
				if (!pravac.equals("DESNO")) {
					pravac = "LIJEVO";
				}
				break;
			case RIGHT:
			case D:
				if (!pravac.equals("LIJEVO")) {
					pravac = "DESNO";
				}
				break;
			case R:
				resetGame();
				break;
			default:
				break;
			}
		});
		stage.setScene(s);
		stage.setTitle("ZMIJICA");
		stage.show();

	}

	private void startGame() {
		// TODO Auto-generated method stub
		brojalica = new AnimationTimer() {
			private long poslednjiUpdate = 0;

			@Override
			public void handle(long now) {
				// da ne ide prebrzo
				if (now - poslednjiUpdate >= 100_000_000) {// 0.1 sekunde
					poslednjiUpdate = now;

					pomjeriZmiju();

					nacrtajIgru();
				}

			}

		};
		brojalica.start();

	}


	private void pomjeriZmiju() {
		// trenutna glava zmije
		Point glava = zmija.get(0);

		// nova glava u zavisnosti od pravca
		Point novaGlava = new Point(glava.x, glava.y);

		if (pravac.equals("DESNO")) {
			novaGlava.x++;
		} else if (pravac.equals("LIJEVO")) {
			novaGlava.x--;
		} else if (pravac.equals("GORE")) {
			novaGlava.y--;
		} else if (pravac.equals("DOLJE")) {
			novaGlava.y++;
		}
		// sudar sa tijelom
		for (Point dio : zmija) {
			if (novaGlava.equals(dio)) {
				gameOver();
				return;
			}
		}
		// nova glava ide na odredjeno mjesto
		zmija.add(0, novaGlava);

		if (novaGlava.equals(jabuka)) {
			generisiJabuku();
		} else {
			// obrise se rep
			zmija.remove(zmija.size() - 1);
		}

		if (novaGlava.x < 0 || novaGlava.x >= sirina || novaGlava.y < 0 || novaGlava.y >= visina) {
			gameOver();
			return;
		}
		if (zmija.size() == sirina * visina) {
			gameWin();
		}

	}
	private void gameWin() {
		brojalica.stop();
		new Alert(Alert.AlertType.INFORMATION, "DOKTOREEEEE,PRESAO SI IGRICU").showAndWait();
		return;
	}

	private void gameOver() {
		// TODO Auto-generated method stub
		brojalica.stop();
		resetGame();
	}

	private void resetGame() {
		// TODO Auto-generated method stub
		zmija.clear();

		zmija.add(new Point(10, 10));// glava
		zmija.add(new Point(9, 10));// tijelo
		zmija.add(new Point(8, 10));// rep

		pravac = "DESNO";

		generisiJabuku();

		brojalica.start();

	}

	private void generisiJabuku() {
		int x, y;
		do {
			x = (int) (Math.random() * sirina);
			y = (int) (Math.random() * visina);
			jabuka = new Point(x, y);
		} while (zmija.contains(jabuka));

	}

	private void nacrtajIgru() {
		// TODO Auto-generated method stub
		gc.setFill(Color.BLACK);
		gc.fillRect(0, 0, sirina * velicinaPolja, visina * velicinaPolja);

		// zmija
		gc.setFill(Color.WHITE);
		for (Point dio : zmija) {
			gc.fillRect(dio.x * velicinaPolja, dio.y * velicinaPolja, velicinaPolja, velicinaPolja);
		}
		// jabuka
		gc.setFill(Color.RED);
		gc.fillOval(jabuka.x * velicinaPolja, jabuka.y * velicinaPolja, velicinaPolja, velicinaPolja);

	}
	/*
	 * private void nacrtajIgru(GraphicsContext gc2) { // TODO Auto-generated method
	 * stub gc.setFill(Color.BLACK); gc.fillRect(0, 0, 400, 400); //zmija
	 * gc.setFill(Color.WHITE); //glava zmije gc.fillRect(200, 200, 20, 20);
	 * //tijelo gc.fillRect(180, 200, 20 , 20); //rep gc.fillRect(160, 200, 20, 20);
	 * 
	 * //jabuka gc.setFill(Color.RED); gc.fillOval(300, 150, 20, 20);
	 * 
	 * }
	 */

}
