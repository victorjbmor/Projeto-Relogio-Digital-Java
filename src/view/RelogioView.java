package view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class RelogioView {
	private final Label rotuloTempo;
	private final Scene cena;
	
	public RelogioView() {
		this.rotuloTempo = new Label();
		this.rotuloTempo.setStyle("-fx-font-size: 24px; -fx-text-fill: yellow;");
		
		VBox layout = new VBox(rotuloTempo);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: black;");

        this.cena = new Scene(layout, 210, 100);
	}
	
	public Scene getCena() {
		return cena;
	}
	
	public void atualizarHora(String horario) {
		this.rotuloTempo.setText(horario);
	}
}
