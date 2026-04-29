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

public class FlappyBird extends Application {
	//grafika
	private Canvas canvas;
	private GraphicsContext gc;
	
	private final int sirina = 400;
	private final int visina = 600;
	
	//ptica - fiksna pozicija
	private int pticaX = 100;
	private int pticaY = 300;
	private int brzinaPadanja = 0;
	private final int GRAVITACIJA = 1;
	private final int SKOK = -10;
	private final int PTICA_SIZE = 30;
	
	//cijevi
	private List<Rectangle> cijevi = new ArrayList<>();
	private int razmakCijevi = 250;
	private int rupaCijevi=150;
	private int sirinaCijevi = 60;
	private int brzinaCijevi = 3;
	
	private int skor=0;
	private boolean gameOver = false;
	private AnimationTimer gameLoop;
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch();
	}



	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		canvas = new Canvas(sirina,visina);
		gc = canvas.getGraphicsContext2D();
		
		BorderPane bp = new BorderPane();
		bp.setCenter(canvas);
		
		
		Scene s = new Scene(bp);
		
		s.setOnKeyPressed(e ->{
			switch(e.getCode()) {
			case W:
			case UP:
				brzinaPadanja =SKOK;
				break;
			case R:
				restartuj();
			default:
				break;
			}
		});
		
		startajIgricu();
		stage.setScene(s);
		stage.setTitle("FLAPPY BIRD");
		stage.show();
	}
	public void restartuj() {
		pticaY = 300;
		brzinaPadanja = 0;
		cijevi.clear();
		skor = 0;
		gameOver = false;
		gameLoop.start();
	}


	private void startajIgricu() {
		// TODO Auto-generated method stub
		gameLoop = new AnimationTimer() {

			@Override
			public void handle(long now) {
				// TODO Auto-generated method stub
				pokreni();
				nacrtaj();
			}
			
		};
		gameLoop.start();
	}
	private void nacrtaj() {
		// TODO Auto-generated method stub
		gc.setFill(Color.SKYBLUE);
		gc.fillRect(0, 0, sirina, visina);
		
		//cijevi
		gc.setFill(Color.GREEN);
		for(Rectangle cijev : cijevi) {
			gc.fillRect(cijev.getX(), cijev.getY(), cijev.getWidth(), cijev.getHeight());
		}
		
		gc.setFill(Color.YELLOW);
		gc.fillOval(pticaX, pticaY, PTICA_SIZE, PTICA_SIZE);
		
		gc.setFill(Color.BLACK);
		gc.setFont(new javafx.scene.text.Font(30));
		gc.fillText("Score " + skor,10, 40);
		
		if(gameOver) {
			gc.setFill(Color.RED);
			gc.setFont(new javafx.scene.text.Font(50));
			gc.fillText("GAME OVER", 70, visina/2);
		}
	}

	private void pokreni() {
		// TODO Auto-generated method stub
		if(gameOver) {
			return;
		}
		//gravitacija
		brzinaPadanja +=GRAVITACIJA;
		pticaY +=brzinaPadanja;
		//pomjeri cijevi ulijevo
		for(Rectangle cijev:cijevi) {
			cijev.setX(cijev.getX() - brzinaCijevi);
		}
		//dodaj nove cijevi
		if(cijevi.isEmpty() || cijevi.get(cijevi.size() - 1).getX()<sirina - razmakCijevi) {
			dodajCijevi();
		}
		//obrisi stare cijevi
		if(!cijevi.isEmpty() && cijevi.get(0).getX() + sirinaCijevi <0) {
			cijevi.remove(0);
			cijevi.remove(0);
			skor++;
		}
		//provjeri sudare
		provjeriSudare();
	}



	private void provjeriSudare() {
		// TODO Auto-generated method stub
		if(pticaY <= 0 || pticaY>= visina - PTICA_SIZE) {
			gameOver = true;
			gameLoop.stop();
		}
		
		for(Rectangle cijev : cijevi) {
			if(pticaX + PTICA_SIZE >cijev.getX() &&
				pticaX < cijev.getX() + cijev.getWidth() &&
				pticaY + PTICA_SIZE >cijev.getY() &&
				pticaY < cijev.getY() + cijev.getHeight()) {
				
				gameOver = true;
				gameLoop.stop();
			}
		}
	}



	private void dodajCijevi() {
		// TODO Auto-generated method stub
		int rupaY = (int) (Math.random() * (visina - rupaCijevi - 100)) + 50;
		
		Rectangle gornja = new Rectangle(sirina,0,sirinaCijevi,rupaY);
		
		Rectangle donja = new Rectangle(sirina,rupaY + rupaCijevi,sirinaCijevi,visina);
		
		cijevi.add(gornja);
		cijevi.add(donja);
	}


}
