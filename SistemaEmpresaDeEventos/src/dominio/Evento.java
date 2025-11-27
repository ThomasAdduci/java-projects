package dominio;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.TreeSet;

import enums.TipoDeSala;
import excepciones.CantidadMaximaDeParticipanteException;
import excepciones.ParticipanteDuplicadoException;

public abstract class Evento {

	private String id;
	private LocalDateTime fecha;
	private String nombre;
	private TipoDeSala tipo;
	private String expositor;
	private TreeSet<Cliente> listaDeParticipantes = new TreeSet<>();
	
	public Evento(String id, LocalDateTime fecha, String nombre, TipoDeSala tipo, String expositor) {
		this.id = id;
		this.fecha = fecha;
		this.nombre = nombre;
		this.tipo = tipo;
		this.expositor = expositor;
	}

	public void agregarParticipante(Cliente cliente) throws ParticipanteDuplicadoException, CantidadMaximaDeParticipanteException {
		
		if(listaDeParticipantes.contains(cliente))
			throw new ParticipanteDuplicadoException("El participante ya se encuentra en el evento");
		
		this.listaDeParticipantes.add(cliente);
	}
	
	public abstract Double calcularRecaudacionTotal();

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Evento other = (Evento) obj;
		return Objects.equals(id, other.id);
	}

	public String getId() {
		return id;
	}

	public TreeSet<Cliente> getListaDeParticipantes() {
		return listaDeParticipantes;
	}

	public Boolean tieneParticipante(Integer dni) {
		for (Cliente cliente : listaDeParticipantes) {
			if(dni.equals(cliente.getDni()))
				return true;
		}

		return false;
		
	}
	
	
	
}
