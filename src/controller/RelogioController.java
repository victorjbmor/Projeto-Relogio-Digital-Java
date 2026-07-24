package controller;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import model.RelogioModel;
import view.RelogioView;

public class RelogioController {
	private final RelogioModel model;
	private final RelogioView view;
	private Timeline relogio;
	
	public RelogioController(RelogioModel model, RelogioView view, Timeline relogio) {
		this.model = model;
		this.view = view;
		configurarRelogio();
	}
	
	public void configurarRelogio() {
		KeyFrame atualizar = new KeyFrame(Duration.ZERO, _ -> {
			String horaAtual = model.getHoraFormatada();
			view.atualizarHora(horaAtual);
		});
		
		KeyFrame intervalo = new KeyFrame(Duration.seconds(1));
		
		relogio = new Timeline(atualizar,intervalo);
		relogio.setCycleCount(Animation.INDEFINITE);
		
	}
	
	public void iniciar() {
		relogio.play();
	}
}
