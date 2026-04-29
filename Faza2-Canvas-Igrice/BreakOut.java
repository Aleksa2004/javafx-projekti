import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class BreakOut extends Application {

	private Canvas canvas;
	private GraphicsContext gc;
	private AnimationTimer gameLoop;

	private final int SIRINA = 800;
	private final int VISINA = 700;

	// palica
	private Point palica = new Point(400, 650);
	private final int PALICA_SIRINA = 100;
	private final int PALICA_VISINA = 20;
	// lopta
	private Point lopta = new Point(400, 550);
	private final int LOPTA_SIZE = 15;
	private int brzX = 3;
	private int brzY = -4;
	// blokovi
	private List<Rectangle> blokovi = new ArrayList<>();
	public int razmakBlokova = 20;
	private final int start_x = 40;
	private final int start_y = 40;
	private final int BLOK_SIZE = 30;
	// most izmedju lopte(Point) i blokova(Rectangle), i lopte i palice
	Rectangle loptaHitBox = new Rectangle(lopta.x, lopta.y, LOPTA_SIZE, LOPTA_SIZE);
	Rectangle palicaHitBox = new Rectangle(palica.x, palica.y, PALICA_SIRINA, PALICA_VISINA);
	// kerefeke
	private boolean gameOver = false;
	private boolean gameWinner = false;
	private int skor = 0;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		canvas = new Canvas(SIRINA, VISINA);
		gc = canvas.getGraphicsContext2D();

		BorderPane bp = new BorderPane();
		bp.setCenter(canvas);

		Scene s = new Scene(bp);
		s.setOnKeyPressed(e -> {
			switch (e.getCode()) {
			case A:
			case LEFT:
				if (palica.x > 0) {
					palica.x -= 15;
				}
				break;
			case D:
			case RIGHT:
				if (palica.x + PALICA_SIRINA < SIRINA) {
					palica.x += 15;
				}
				break;
			case R:
				restartuj();
				break;
			default:
				break;
			}
		});
		startGame();
		stage.setScene(s);
		stage.setTitle("BREAKOUT");
		stage.show();

	}

	private void restartuj() {
		// TODO Auto-generated method stub
		lopta = new Point(400, 550);
		palica = new Point(400, 650);
		blokovi.clear();
		napraviBlokove();
		nacrtajIgru();
		gameOver = false;
		skor = 0;

		brzX = 3;
		brzY = -4;

		loptaHitBox.setX(lopta.x);
		loptaHitBox.setY(lopta.y);
		palicaHitBox.setX(palica.x);
		palicaHitBox.setY(palica.y);
		gameLoop.start();

	}

	private void startGame() {
		// TODO Auto-generated method stub
		gameLoop = new AnimationTimer() {

			@Override
			public void handle(long now) {
				// TODO Auto-generated method stub
				pokreniIgru();
				nacrtajIgru();

			}

		};
		gameLoop.start();
	}

	public void pokreniIgru() {

		lopta.x += brzX;
		lopta.y += brzY;
		
		// update
		loptaHitBox.setX(lopta.x);
		loptaHitBox.setY(lopta.y);

		palicaHitBox.setX(palica.x);
		palicaHitBox.setY(palica.y);

		// sudar sa zidovima
		if (lopta.x <= 0) {
			brzX = Math.abs(brzX);
			lopta.x = 1;
		}
		if (lopta.x + LOPTA_SIZE >= SIRINA) {
			brzX = -Math.abs(brzX);
			lopta.x = SIRINA - LOPTA_SIZE - 1;
		}
		if (lopta.y <= 0) {
			brzY = -brzY;
		}

		// sudar sa blokovima
		for (int i = 0; i < blokovi.size(); i++) {
			Rectangle blok = blokovi.get(i);
			if (loptaHitBox.getBoundsInParent().intersects(blok.getBoundsInParent())) {
				blokovi.remove(i);
				brzY = -brzY;

				lopta.y = (int) blok.getY() + BLOK_SIZE + 1;

				skor++;
				break;
			}
		}
		if (loptaHitBox.getBoundsInParent().intersects(palicaHitBox.getBoundsInParent())) {

			int centarPalice = palica.x + PALICA_SIRINA / 2;
			int centarLopte = lopta.x + LOPTA_SIZE / 2;

			int distanca = centarLopte - centarPalice;

			brzX = distanca / 10;
			brzY = -Math.abs(brzY);

			lopta.y = palica.y - LOPTA_SIZE - 1;
		}
		if (blokovi.isEmpty()) {
			napraviBlokove();
		}
		if (blokovi.size() == 1 && skor > 10) {
			gameWinner = true;
		}
		if (lopta.y >= VISINA - LOPTA_SIZE) {
			gameOver = true;
			gameLoop.stop();
		}

	}

	public void nacrtajIgru() {
		// pozadina
		gc.setFill(Color.BLACK);
		gc.fillRect(0, 0, SIRINA, VISINA);
		// blokovi
		gc.setFill(Color.BLUE);
		for (Rectangle r : blokovi) {
			gc.fillRect(r.getX(), r.getY(), r.getWidth(), r.getHeight());
		}
		// lopta
		gc.setFill(Color.YELLOW);
		gc.fillOval(lopta.x, lopta.y, LOPTA_SIZE, LOPTA_SIZE);
		// palica
		gc.setFill(Color.WHITE);
		gc.fillRect(palica.x, palica.y, PALICA_SIRINA, PALICA_VISINA);

		// skor
		gc.setFill(Color.WHITE);
		gc.setFont(new javafx.scene.text.Font(30));
		gc.fillText("Score " + skor, 20, 30);

		// gameOver
		if (gameOver) {
			gc.setFill(Color.RED);
			gc.setFont(new javafx.scene.text.Font(70));
			gc.fillText(" GAME OVER ", 200, VISINA / 2);
		}
		if (gameWinner) {
			gc.setFill(Color.WHITE);
			gc.setFont(new javafx.scene.text.Font(70));
			gc.fillText(" GAME OVER ", 200, VISINA / 2);
		}
	}

	public void napraviBlokove() {

		for (int red = 0; red < 6; red++) {
			for (int kol = 0; kol < 14; kol++) {

				int x = start_x + kol * (BLOK_SIZE + razmakBlokova);
				int y = start_y + red * (BLOK_SIZE + razmakBlokova);

				Rectangle blok = new Rectangle(x, y, BLOK_SIZE, BLOK_SIZE);

				blokovi.add(blok);
			}
		}

	}

}
