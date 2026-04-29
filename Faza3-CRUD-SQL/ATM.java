import java.io.File;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.Scanner;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
//import javafx.event.ActionEvent;
import javafx.geometry.Insets;
//import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
//import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ATM  extends Application {
	//LOGIN
	//private Label labelPIN = new Label();
	private Button unesi = new Button("UNESI");
	private TextField unesiPin = new TextField();
	//MENU
	private Button stanjeBtn = new Button("Pregled stanja");
	private Button dodajBtn = new Button("Dodaj pare");
	private Button isplataBtn = new Button("Podigni pare");
	private Button logoutMenuBtn = new Button("Nazad");
	//DODAJ 
	private Button KM20 = new Button("20KM");
	private Button KM50 = new Button("50KM");
	private Button KM100 = new Button("100KM");
	private Button KM200 = new Button("200KM");
	private TextField dodajPare = new TextField();
	private Button dodajPareBtn = new Button("DODAJ PARE");
	private Button logoutDodaj = new Button("Nazad");
	//PODIGNI
	private Button KM20_1 = new Button("20KM");
	private Button KM50_1 = new Button("50KM");
	private Button KM100_1 = new Button("100KM");
	private Button KM200_1 = new Button("200KM");
	private TextField podigniPare = new TextField();
	private Button podigniPareBtn = new Button("Podigni pare");
	private Button logoutPodigni = new Button("Nazad");
	//STANJE RACUNA
	private Label stanjeLabel = new Label();
	private double stanjeRacuna = 1000;
	private TableView<Transakcija> tabela = new TableView<>();
	private ObservableList<Transakcija> transakcije = FXCollections.observableArrayList();
	private Button logoutStanje = new Button("Nazad");
	//PIN KOD
	private final int pin=2319;
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub
		ucitajIzBaze();
		BorderPane bp = new BorderPane();
		bp.setPadding(new Insets(10));
		bp.setCenter(napraviEkrane());
		
		
	
		Scene s = new Scene(bp,800,600);
		stage.setScene(s);
		stage.setTitle("ATM");
	
		stage.show();
		
		stage.setOnCloseRequest(e->{
			sacuvajUFajl();
		});
	}

	private StackPane napraviEkrane() {
		// TODO Auto-generated method stub
		//LOGIN EKRAN
		VBox loginPane = new VBox(15);
		loginPane.setAlignment(javafx.geometry.Pos.CENTER);
		Label label = new Label();
		label.setText("Unesite pin Kod");
		unesiPin.setMaxWidth(200);
		unesi.setPrefWidth(200);
		
		loginPane.getChildren().addAll(label,unesiPin,unesi);
		
		
		
		//MENI EKRAN
		VBox menuPane = new VBox(15);
		menuPane.setAlignment(javafx.geometry.Pos.CENTER);
		stanjeBtn.setPrefWidth(200);
		dodajBtn.setPrefWidth(200);
		isplataBtn.setPrefWidth(200);
		logoutMenuBtn.setPrefWidth(200);
				
		menuPane.getChildren().addAll(stanjeBtn,dodajBtn,isplataBtn,logoutMenuBtn);
		
		menuPane.setVisible(false);
		menuPane.setManaged(false);
		
		
		
		unesi.setOnAction(e ->{
			if(unesiPin.getText().isEmpty()) {
				new Alert(Alert.AlertType.ERROR,"Unesite pin kod").showAndWait();
				return;
			}
			try {
				int pinKod = Integer.parseInt(unesiPin.getText());
				if(pinKod==pin) {
					unesiPin.clear();
					loginPane.setVisible(false);
					loginPane.setManaged(false);
					
					menuPane.setVisible(true);
					menuPane.setManaged(true);
					
				}else {
					new Alert(Alert.AlertType.ERROR,"Neispravan pin kod").showAndWait();
					unesiPin.clear();
					loginPane.setVisible(true);
					loginPane.setManaged(true);
				}
			}catch(NumberFormatException ex) {
				new Alert(Alert.AlertType.ERROR,"PIN mora biti broj").showAndWait();
			}
		});
		logoutMenuBtn.setOnAction(e->{
			menuPane.setVisible(false);
			menuPane.setManaged(false);
			
			loginPane.setVisible(true);
			loginPane.setManaged(true);
		});
		//DODAJ EKRAN
		VBox dodajPane = new VBox(15);
		
		dodajPane.setAlignment(javafx.geometry.Pos.CENTER);
		KM20.setPrefWidth(200);
		KM50.setPrefWidth(200);
		KM100.setPrefWidth(200);
		KM200.setPrefWidth(200);
		dodajPare.setMaxWidth(200);
		dodajPareBtn.setPrefWidth(200);
		logoutDodaj.setPrefWidth(200);
		
		dodajPane.getChildren().addAll(new Label("Dodaj sredstva"),KM20,KM50,KM100,KM200,dodajPare,dodajPareBtn,logoutDodaj);
		
		dodajPane.setVisible(false);
		dodajPane.setManaged(false);
		
		dodajBtn.setOnAction(e ->{
			menuPane.setVisible(false);
			menuPane.setManaged(false);
			
			dodajPane.setVisible(true);
			dodajPane.setManaged(true);
		});
		KM20.setUserData(20.0);
		KM20.setOnAction(e->{
			double iznos = (double) KM20.getUserData();
			stanjeRacuna +=iznos;
			stanjeLabel.setText("Stanje racuna " + stanjeRacuna);
			transakcije.add(new Transakcija(LocalDateTime.now(),"UPLATA",iznos));
			new Alert(Alert.AlertType.INFORMATION,"Uplatili ste 20KM").showAndWait();
		});
		KM50.setUserData(50.0);
		KM50.setOnAction(e->{
			double iznos = (double) KM50.getUserData();
			stanjeRacuna +=iznos;
			stanjeLabel.setText("Stanje racuna " + stanjeRacuna);
			transakcije.add(new Transakcija(LocalDateTime.now(),"UPLATA",iznos));
			new Alert(Alert.AlertType.INFORMATION,"Uplatili ste 50KM").showAndWait();
		});
		KM100.setUserData(100.0);
		KM100.setOnAction(e->{
			double iznos = (double) KM100.getUserData();
			stanjeRacuna +=iznos;
			stanjeLabel.setText("Stanje racuna " + stanjeRacuna);
			transakcije.add(new Transakcija(LocalDateTime.now(),"UPLATA",iznos));
			new Alert(Alert.AlertType.INFORMATION,"Uplatili ste 100KM").showAndWait();
		});
		KM200.setUserData(200.0);
		KM200.setOnAction(e->{
			double iznos = (double) KM200.getUserData();
			stanjeRacuna +=iznos;
			stanjeLabel.setText("Stanje racuna " + stanjeRacuna);
			transakcije.add(new Transakcija(LocalDateTime.now(),"UPLATA",iznos));
			new Alert(Alert.AlertType.INFORMATION,"Uplatili ste 200KM").showAndWait();
		});
		dodajPareBtn.setOnAction(e->{
			if(dodajPare.getText().isEmpty()) {
				new Alert(Alert.AlertType.INFORMATION,"Unesite iznos ").showAndWait();
			}
			try {
				double iznos = Double.parseDouble(dodajPare.getText());
				stanjeRacuna +=iznos;
				new Alert(Alert.AlertType.INFORMATION,"Uplatili ste " + iznos).showAndWait();
				transakcije.add(new Transakcija(LocalDateTime.now(),"UPLATA",iznos));
				stanjeLabel.setText("Stanje racuna " + stanjeRacuna);
				dodajPare.clear();
			}catch(NumberFormatException a) {
				new Alert(Alert.AlertType.INFORMATION,"Morate unijeti iznos ").showAndWait();
			}
		});

		logoutDodaj.setOnAction(e->{
			dodajPane.setVisible(false);
			dodajPane.setManaged(false);
			
			menuPane.setVisible(true);
			menuPane.setManaged(true);
		});
		//PODIGNI PARE EKRAN
		VBox podigniPane = new VBox(15);
		podigniPane.setAlignment(javafx.geometry.Pos.CENTER);
		
		KM20_1.setPrefWidth(200);
		KM50_1.setPrefWidth(200);
		KM100_1.setPrefWidth(200);
		KM200_1.setPrefWidth(200);
		podigniPareBtn.setPrefWidth(200);
		logoutPodigni.setPrefWidth(200);
		podigniPare.setMaxWidth(200);
		
		podigniPane.getChildren().addAll(new Label("Podigni stedstva"),KM20_1,KM50_1,KM100_1,KM200_1,podigniPare,podigniPareBtn,logoutPodigni);
		
		podigniPane.setVisible(false);
		podigniPane.setManaged(false);
		
		KM20_1.setUserData(20.0);
		KM20_1.setOnAction(e->{
			double iznos = (double) KM20_1.getUserData();
			if(iznos>stanjeRacuna) {
				new Alert(Alert.AlertType.INFORMATION,"Nemate sredstava").showAndWait();
				return;
			}
			stanjeRacuna -=iznos;
			stanjeLabel.setText("Stanje racuna " + stanjeRacuna);
			transakcije.add(new Transakcija(LocalDateTime.now(),"ISPLATA",iznos));
			new Alert(Alert.AlertType.INFORMATION,"Podigli ste 20KM").showAndWait();
		});
		KM50_1.setUserData(50.0);
		KM50_1.setOnAction(e->{
			double iznos = (double) KM50_1.getUserData();
			if(iznos>stanjeRacuna) {
				new Alert(Alert.AlertType.INFORMATION,"Nemate sredstava").showAndWait();
				return;
			}
			stanjeRacuna -=iznos;
			stanjeLabel.setText("Stanje racuna " + stanjeRacuna);
			transakcije.add(new Transakcija(LocalDateTime.now(),"ISPLATA",iznos));
			new Alert(Alert.AlertType.INFORMATION,"Podigli ste 50KM").showAndWait();
		});
		KM100_1.setUserData(100.0);
		KM100_1.setOnAction(e->{
			double iznos = (double) KM100_1.getUserData();
			if(iznos>stanjeRacuna) {
				new Alert(Alert.AlertType.INFORMATION,"Nemate sredstava").showAndWait();
				return;
			}
			stanjeRacuna -=iznos;
			stanjeLabel.setText("Stanje racuna " + stanjeRacuna);
			transakcije.add(new Transakcija(LocalDateTime.now(),"ISPLATA",iznos));
			new Alert(Alert.AlertType.INFORMATION,"Podigli ste 100KM").showAndWait();
		});
		KM200_1.setUserData(200.0);
		KM200_1.setOnAction(e->{
			double iznos = (double) KM200_1.getUserData();
			if(iznos>stanjeRacuna) {
				new Alert(Alert.AlertType.INFORMATION,"Nemate sredstava").showAndWait();
				return;
			}
			stanjeRacuna -=iznos;
			stanjeLabel.setText("Stanje racuna " + stanjeRacuna);
			transakcije.add(new Transakcija(LocalDateTime.now(),"ISPLATA",iznos));
			new Alert(Alert.AlertType.INFORMATION,"Podigli ste 200KM").showAndWait();
		});
		podigniPareBtn.setOnAction(e->{
			if(podigniPare.getText().isEmpty()) {
				new Alert(Alert.AlertType.INFORMATION,"Unesite iznos ").showAndWait();
			}
			try {
				double iznos = Double.parseDouble(podigniPare.getText());
				if(stanjeRacuna<iznos) {
					new Alert(Alert.AlertType.INFORMATION,"Nemate dovoljno sredstava na racunu  ").showAndWait();
				}else {
					stanjeRacuna -=iznos;
					new Alert(Alert.AlertType.INFORMATION,"Isplatili ste " + iznos).showAndWait();
					transakcije.add(new Transakcija(LocalDateTime.now(),"ISPLATA",iznos));
					stanjeLabel.setText("Stanje racuna " + stanjeRacuna);
					podigniPare.clear();
				}
			}catch(NumberFormatException a) {
					new Alert(Alert.AlertType.INFORMATION,"Morate unijeti iznos ili nemate dovoljno sredstava na racunu ").showAndWait();
			}
		});
		isplataBtn.setOnAction(e ->{
			menuPane.setVisible(false);
			menuPane.setManaged(false);
			
			podigniPane.setVisible(true);
			podigniPane.setManaged(true);
		});
		logoutPodigni.setOnAction(e->{
			podigniPane.setVisible(false);
			podigniPane.setManaged(false);
			
			menuPane.setVisible(true);
			menuPane.setManaged(true);
		});
		//STANJE EKRAN
		VBox stanjePane = new VBox(15);
		stanjePane.setAlignment(javafx.geometry.Pos.CENTER);
		
		stanjeLabel.setText("Stanje racuna " + stanjeRacuna);
		TableColumn<Transakcija,LocalDateTime> kolVrijeme = new TableColumn<>("Vrijeme");
		kolVrijeme.setCellValueFactory(new PropertyValueFactory("vrijeme"));
		
		TableColumn<Transakcija,String> kolTip = new TableColumn<>("Tip");
		kolTip.setCellValueFactory(new PropertyValueFactory("tip"));
		
		TableColumn<Transakcija,Double> kolIznos = new TableColumn<>("Iznos");
		kolIznos.setCellValueFactory(new PropertyValueFactory("iznos"));
		
		tabela.getColumns().addAll(kolVrijeme,kolTip,kolIznos);
		
		tabela.setItems(transakcije);
		
		logoutStanje.setPrefWidth(200);
		
		stanjePane.getChildren().addAll(stanjeLabel,tabela,logoutStanje);
		
		stanjePane.setVisible(false);
		stanjePane.setManaged(false);
		
		stanjeBtn.setOnAction(e ->{
			menuPane.setVisible(false);
			menuPane.setManaged(false);
			
			stanjePane.setVisible(true);
			stanjePane.setManaged(true);
		});
		logoutStanje.setOnAction(e->{
			stanjePane.setVisible(false);
			stanjePane.setManaged(false);
			
			menuPane.setVisible(true);
			menuPane.setManaged(true);
		});
		
	
		StackPane sp = new StackPane();
		sp.setAlignment(javafx.geometry.Pos.CENTER);
		sp.getChildren().addAll(loginPane,menuPane,dodajPane,podigniPane,stanjePane);
		return sp;
	}
	private void sacuvajUFajl() {
		try(PrintWriter pw = new PrintWriter("transakcije.txt")){
			//stanje racuna
			pw.println("STANJE:" + stanjeRacuna);
			//transakcije
			for(Transakcija t: transakcije) {
				pw.println(
					t.getVrijeme() +";" +
					t.getTip() + ";" +
					t.getIznos());
				
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	private void ucitajIzBaze() {
		/*File file = new File("transakcije.txt");
		
		if(!file.exists()) {
			return;
		}
		try(Scanner sc = new Scanner(file)){
			
			transakcije.clear();
			
			while(sc.hasNextLine()) {
				String linija = sc.nextLine();
				
				if(linija.startsWith("STANJE:")) {
					stanjeRacuna = Double.parseDouble(linija.replace("STANJE:",""));
				}else {
					String[] dijelovi = linija.split(";");
					LocalDateTime vrijeme = LocalDateTime.parse(dijelovi[0]);
					String tip = dijelovi[1];
					double iznos = Double.parseDouble(dijelovi[2]);
				
					
					transakcije.add(new Transakcija(vrijeme,tip,iznos));
				}
			}
		}catch(Exception e) {
			e.printStackTrace();*/
		
		//sql
		transakcije.clear();
		transakcije.addAll(TransakcijaDAO.ucitajTransakcije());
		tabela.setItems(transakcije);
	}
}
