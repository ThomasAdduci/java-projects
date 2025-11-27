package dominio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

import excepciones.ClienteDuplicadoException;
import excepciones.SuscripcionDuplicadaException;

public class Gestor {
	
	TreeSet<Cliente> listaDeClientes = new TreeSet<>();
	List<Suscripcion> listadoDeSuscripciones = new ArrayList<>();

	public boolean agregarCliente(Cliente cliente) throws ClienteDuplicadoException {
		if(this.listaDeClientes.contains(cliente))
			throw new ClienteDuplicadoException("El cliente ya se encuentra en el listado");
		
		this.listaDeClientes.add(cliente);
		
		return true;
	}

	public TreeSet<Cliente> getListaDeClientes() {
		return listaDeClientes;
	}

	public void generarSuscripcion(Suscripcion suscripcion) throws SuscripcionDuplicadaException {
		
	for (Suscripcion s : listadoDeSuscripciones) {
		if(s.getCliente().equals(suscripcion.getCliente()))
			throw new SuscripcionDuplicadaException("El cliente ya tiene una suscripcion activa.");
	}
		
	this.listadoDeSuscripciones.add(suscripcion);
		
	}

	public List<Suscripcion> obtenerSuscripcionesPremium() {
		
		List<Suscripcion> susPremium = new ArrayList<>();
		
		for (Suscripcion suscripcion : listadoDeSuscripciones) {
			if(suscripcion.getPlan() instanceof PlanPremium) {
				susPremium.add(suscripcion);
			}
		}
		
		return susPremium;
	}

	public List<Suscripcion> obtenerSuscripcionesBasicas() {
		
		List<Suscripcion> susBasica = new ArrayList<>();
		
		for (Suscripcion suscripcion : listadoDeSuscripciones) {
			if(suscripcion.getPlan() instanceof PlanBasico) {
				susBasica.add(suscripcion);
			}
		}
		
		return susBasica;
	}

	public Double obtenerPrecioTotalPlanBasico() {
		
		Double totalPlanBasico = 0.0;
		for (Suscripcion suscripcion : listadoDeSuscripciones) {
			if(suscripcion.getPlan() instanceof PlanBasico)
				totalPlanBasico += suscripcion.getPlan().obtenerCosto();
		}
		
		return totalPlanBasico;
	}

	public Double obtenerPrecioTotalPlanPremium() {
		
		Double totalPlanPremium = 0.0;
		for (Suscripcion suscripcion : listadoDeSuscripciones) {
			if(suscripcion.getPlan() instanceof PlanPremium)
				totalPlanPremium += suscripcion.getPlan().obtenerCosto();
		}
		
		return totalPlanPremium;
	}
	
	private List<Cliente> ordenarClientesPorDniDesc(List<Cliente> listaOriginal) {

	    TreeSet<Cliente> ordenados = new TreeSet<>(
	        (c1, c2) -> c2.getDni().compareTo(c1.getDni()) // DNI descendente
	    );

	    // Cargar uno por uno (sin addAll)
	    for (Cliente c : listaOriginal) {
	        ordenados.add(c);
	    }

	    // Convertir a lista
	    List<Cliente> resultado = new ArrayList<>();
	    for (Cliente c : ordenados) {
	        resultado.add(c);
	    }

	    return resultado;
	}


	public Map<Plan, List<Cliente>> obtenerReporteDeClientes() {
		
		Map<Plan, List<Cliente>> reporte = new HashMap<>();
		
		for (Suscripcion suscripcion : listadoDeSuscripciones) {
			
			Plan plan = suscripcion.getPlan();
			Cliente cliente = suscripcion.getCliente();
			
			TreeSet<Cliente> clientesOrdenados = new TreeSet<>(
				    (c1, c2) -> c2.getDni().compareTo(c1.getDni())
				);
			
			if(reporte.containsKey(plan)) {
				List<Cliente> valorMapa = reporte.get(plan);
				valorMapa.add(cliente);
				List<Cliente> ordenada = ordenarClientesPorDniDesc(valorMapa);
			    reporte.put(plan, ordenada);
			} else {
				List<Cliente> lista = new ArrayList<>();
				lista.add(cliente);
				
				List<Cliente> listaOrdenada = ordenarClientesPorDniDesc(lista);
				
				reporte.put(plan, listaOrdenada);
			}
			
		}
		
		return reporte;
		
	}

	
	
	
	
	
	
	
	
}
