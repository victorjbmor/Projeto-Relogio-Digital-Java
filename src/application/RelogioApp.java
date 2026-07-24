package application;

import controller.RelogioController;
import javafx.application.Application;
import javafx.stage.Stage;
import model.RelogioModel;
import view.RelogioView;

public class RelogioApp extends Application{
	
	@Override
	public void start(Stage palco) {
		RelogioModel model = new RelogioModel();
		RelogioView view = new RelogioView();
		RelogioController controller = new RelogioController(model, view);
		
		controller.iniciar();
		
		palco.setTitle("Relógio Digital");
		palco.setScene(view.getCena());
		palco.show();
		
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
