package dominio;

import java.time.LocalDateTime;

import enums.TipoDeSala;

public class Conferencia extends Evento {

	private String tema;

	public Conferencia(String id, LocalDateTime fecha, String nombre, TipoDeSala tipo, String expositor, String tema) {
		super(id, fecha, nombre, tipo, expositor);
		this.tema = tema;
	}

	@Override
	public Double calcularRecaudacionTotal() {
		Double recaudacionTotal = (double) (super.getListaDeParticipantes().size() * 25000);
		return recaudacionTotal;
	}

}
