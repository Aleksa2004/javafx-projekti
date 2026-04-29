import java.awt.Point;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class PingPong extends Application {

	private Canvas canvas;
	private AnimationTimer gameLoop;
	private GraphicsContext gc;
	// dimenzije
	private final int sirina = 800;
	private final int visina = 600;
	// palice
	private Point levaPalica = new Point(20, 250);
	private Point desnaPalica = new Point(760, 250);
	private final int PALICA_SIRINA = 15;
	private final int PALICA_VISINA = 80;
	// lopta
	private Point lopta = new Point(400, 300);
	private final int LOPTA_SIZE = 15;
	private int brzX = 4;
	private int brzY = 3;
	// skor
	private int skorIgrac = 0;
	private int skorAI = 0;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		canvas = new Canvas(sirina, visina);
		gc = canvas.getGraphicsContext2D();

		BorderPane bp = new BorderPane();
		bp.setCenter(canvas);

		Scene s = new Scene(bp);
		s.setOnKeyPressed(e -> {
			switch (e.getCode()) {
			case W:
			case UP:
				if (levaPalica.y > 0) {
					levaPalica.y -= 15;
				}
				break;
			case DOWN:
			case S:
				if (levaPalica.y < visina - PALICA_VISINA) {
					levaPalica.y += 15;
				}
				break;
			case R:
				skorIgrac = 0;
				skorAI = 0;
				resetujLoptu();
			default:
				return;
			}
		});

		startGame();
		stage.setScene(s);
		stage.setTitle("PING PONG");
		stage.show();

	}

	private void startGame() {
		// TODO Auto-generated method stub
		gameLoop = new AnimationTimer() {

			@Override
			public void handle(long now) {
				// TODO Auto-generated method stub
				kreni();
				nacrtaj();
			}

		};
		gameLoop.start();

	}

	private void kreni() {

		lopta.x += brzX;
		lopta.y += brzY;

		if (lopta.x + LOPTA_SIZE >= desnaPalica.x && lopta.y >= desnaPalica.y
				&& lopta.y <= desnaPalica.y + PALICA_VISINA) {
			int relativnaY = lopta.y - desnaPalica.y;
			if (relativnaY < 10) {
				brzY = -6;
			} else if (relativnaY < 30) {
				brzY = -3;
			} else if (relativnaY < 50) {
				brzY = 0;
			} else if (relativnaY < 70) {
				brzY = 3;
			} else {
				brzY = 6;
			}
			brzX = -brzX;
			lopta.x = desnaPalica.x - LOPTA_SIZE - 1;
		}
		if (lopta.y > desnaPalica.y + PALICA_VISINA / 2) {
			desnaPalica.y += 5;
		} else {
			desnaPalica.y -= 5;
		}
		if (lopta.y <= 0 || lopta.y >= visina - LOPTA_SIZE) {
			brzY = -brzY;
		}
		// AI
		if (lopta.x <= levaPalica.x + PALICA_SIRINA && lopta.y >= levaPalica.y
				&& lopta.y <= levaPalica.y + PALICA_VISINA) {
			int relativnaY = lopta.y - levaPalica.y;
			if (relativnaY < 10) {
				brzY = -6;
			} else if (relativnaY < 30) {
				brzY = -3;
			} else if (relativnaY < 50) {
				brzY = 0;
			} else if (relativnaY < 70) {
				brzY = 3;
			} else {
				brzY = 6;
			}
			brzX = -brzX;
			lopta.x = levaPalica.x + PALICA_SIRINA + 1;
		}
		if (lopta.x < 0) {
			skorAI++;
			resetujLoptu();
		} else if (lopta.x > sirina) {
			skorIgrac++;
			resetujLoptu();
		}
		if (skorAI == 10 || skorIgrac == 10) {
			gameLoop.stop();
			String pobjednik = skorAI == 10 ? "AI" : "IGRAC";
			new Alert(Alert.AlertType.INFORMATION, "POBJEDNIK JE: " + pobjednik).showAndWait();
			return;
		}
	}

	private void resetujLoptu() {
		// TODO Auto-generated method stub
		lopta = new Point(400, 300);
		nacrtaj();
	}

	private void nacrtaj() {

		gc.setFill(Color.BLACK);
		gc.fillRect(0, 0, sirina, visina);

		gc.setStroke(Color.WHITE);
		gc.setLineDashes(10, 10);
		gc.strokeLine(sirina / 2, 0, sirina / 2, visina);
		gc.setLineDashes(0);

		nacrtajPalicu(levaPalica.x, levaPalica.y);

		nacrtajPalicu(desnaPalica.x, desnaPalica.y);

		gc.setFill(Color.YELLOW);
		gc.fillOval(lopta.x, lopta.y, LOPTA_SIZE, LOPTA_SIZE);

		gc.setFill(Color.WHITE);
		gc.fillText("Igrac: " + skorIgrac, 100, 30);
		gc.fillText("AI: " + skorAI, sirina - 150, 30);
	}

	private void nacrtajPalicu(int x, int y) {
		// TODO Auto-generated method stub
		gc.setFill(Color.WHITE);
		gc.fillRect(x, y, PALICA_SIRINA, 10);

		gc.setFill(Color.WHITE);
		gc.fillRect(x, y + 10, PALICA_SIRINA, 20);

		gc.setFill(Color.WHITE);
		gc.fillRect(x, y + 30, PALICA_SIRINA, 20);

		gc.setFill(Color.WHITE);
		gc.fillRect(x, y + 50, PALICA_SIRINA, 20);

		gc.setFill(Color.WHITE);
		gc.fillRect(x, y + 70, PALICA_SIRINA, 10);
	}

}
