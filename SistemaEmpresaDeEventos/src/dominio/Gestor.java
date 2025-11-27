package dominio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import excepciones.ClienteDuplicadoException;
import excepciones.EventoDuplicadoException;

public class Gestor {

	TreeSet<Cliente> listadoDeClientes = new TreeSet<>();
	Set<Evento> listadoDeEventos = new HashSet<>();

	public Boolean registrarCliente(Cliente cliente) throws ClienteDuplicadoException {
		if (this.listadoDeClientes.contains(cliente))
			throw new ClienteDuplicadoException("El cliente ya se encuentra registrado.");

		this.listadoDeClientes.add(cliente);

		return true;
	}

	public void agregarEvento(Evento evento) throws EventoDuplicadoException {
		if (listadoDeEventos.contains(evento))
			throw new EventoDuplicadoException("El evento ya se encuentra registrado");

		this.listadoDeEventos.add(evento);
	}

	public Evento buscarEventoPorCodigo(String id) {
		for (Evento evento : listadoDeEventos) {
			if (evento.getId().equals(id)) {
				return evento;
			}
		}
		return null;
	}

	public List<Evento> obtenerListadoDeConferencias() {

		List<Evento> conferencias = new ArrayList<>();
		for (Evento evento : listadoDeEventos) {
			if (evento instanceof Conferencia) {
				conferencias.add(evento);
			}
		}
		return conferencias;

	}

	public List<Cliente> ordenarClientesPorApellido(List<Cliente> listaOriginal) {

		TreeSet<Cliente> ordenados = new TreeSet<>((c1, c2) -> c1.getApellido().compareTo(c2.getApellido()));

		for (Cliente cliente : listaOriginal) {
			ordenados.add(cliente);
		}

		List<Cliente> resultado = new ArrayList<>();
		for (Cliente c : ordenados) {
			resultado.add(c);
		}

		return resultado;
	}

	public Map<Evento, List<Cliente>> obtenerReporteDeParticipantesPorEvento() {

		Map<Evento, List<Cliente>> reporte = new HashMap<>();

		for (Evento evento : listadoDeEventos) {
			
			if(evento instanceof Conferencia) {
				
				List<Cliente> participantes = new ArrayList<>(evento.getListaDeParticipantes());
				
				participantes = ordenarClientesPorApellido(participantes);
				
				reporte.put(evento, participantes);
				
			}			
			
		}
		
		return reporte;
		
	}

	
	
	
	
	
	
}
