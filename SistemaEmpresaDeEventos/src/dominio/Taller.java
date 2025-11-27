package dominio;

import java.time.LocalDateTime;

import enums.TipoDeSala;
import excepciones.CantidadMaximaDeParticipanteException;
import excepciones.ParticipanteDuplicadoException;

public class Taller extends Evento {

	private Integer cantidadParticipantesMax;
	private Integer duracion;
	
	public Taller(String id, LocalDateTime fecha, String nombre, TipoDeSala tipo, String expositor, Integer cantidadParticipantesMax, Integer duracion) {
		super(id, fecha, nombre, tipo, expositor);
		this.cantidadParticipantesMax = cantidadParticipantesMax;
		this.duracion = duracion;
	}

	@Override
	public void agregarParticipante(Cliente cliente) throws ParticipanteDuplicadoException, CantidadMaximaDeParticipanteException {
		
		if(getListaDeParticipantes().size() >= this.cantidadParticipantesMax) {
			throw new CantidadMaximaDeParticipanteException("Cantidad maxima de participantes superada.");
		}
		
		super.agregarParticipante(cliente);
	}

	@Override
	public Double calcularRecaudacionTotal() {
		Double recaudacionTotal = (double) (super.getListaDeParticipantes().size() * 25000);
		return recaudacionTotal;
	}
	
}
