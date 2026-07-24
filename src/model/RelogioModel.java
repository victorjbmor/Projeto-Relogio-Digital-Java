package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RelogioModel {
	
	private static final DateTimeFormatter FORMATADOR = DateTimeFormatter.ofPattern("HH:mm:ss");
	
	public String getHoraFormatada() {
		return LocalDateTime.now().format(FORMATADOR);
	}
}
