/**
 * 
 */
package dominio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map;

import enums.TipoBicicleta;
import exceptions.DniDuplicadoException;
import exceptions.VehiculoNoDisponibleException;

/**
 * 
 */
public class GestionDeEmpresa {

	private Set<Cliente> listadoDeClientes = new HashSet<>();
	private Set<Vehiculo> listadoDeVehiculos = new HashSet<>();
	private List<Alquiler> listadoDeAlquileres = new ArrayList<>();
	
	public boolean registrarCliente(Cliente cliente) throws DniDuplicadoException {
		
		for (Cliente clienteListado : listadoDeClientes) {
			if (cliente.getDni().equals(clienteListado.getDni()))
				throw new DniDuplicadoException("Ya se encuentra un cliente registrado con este DNI.");
		}
		
		this.listadoDeClientes.add(cliente);
		return true;
	}

	public void agregarVehiculo(Vehiculo vehiculo) {
		this.listadoDeVehiculos.add(vehiculo);
		
	}

	public Set<Vehiculo> obtenerVehiculos() {
		
		return listadoDeVehiculos;
	}

	public List<Bicicleta> buscarBicicletaPorTipo(TipoBicicleta tipo) {
		List<Bicicleta> listadoDeBicicletaFiltrado = new ArrayList<>();
		
		for (Vehiculo vehiculo : listadoDeVehiculos) {
			if(vehiculo instanceof Bicicleta) {
				Bicicleta bici = (Bicicleta) vehiculo;
				if(bici.getTipo().equals(tipo)) {
					listadoDeBicicletaFiltrado.add(bici);
				}
			}
		}
		
		return listadoDeBicicletaFiltrado;
	}

	public List<Motocicleta> getListadoDeMotocicletas() {
		
		Set<Motocicleta> motosOrdenadas = new TreeSet<>();
		
		for (Vehiculo motocicleta : listadoDeVehiculos) {
			if(motocicleta instanceof Motocicleta) {
				motosOrdenadas.add((Motocicleta) motocicleta);
			}
		}
		return new ArrayList<>(motosOrdenadas);
	}

	public Vehiculo buscarVehiculoPorId(Integer idBuscado) {
		
		for (Vehiculo vehiculo : listadoDeVehiculos) {
			
			if(vehiculo.getId().equals(idBuscado)) {
				return vehiculo;
			}
			
		}
		return null;
		
	}

	public boolean alquilarVehiculo(Cliente cliente, Vehiculo vehiculo, Integer horasDeAlquiler, Double valorTotalDeAlquiler) throws VehiculoNoDisponibleException {
		if(vehiculo.isDisponible() == false) {
			throw new VehiculoNoDisponibleException("El vehiculo no esta disponible");
		}
		
		Alquiler alquiler1 = new Alquiler(cliente, vehiculo, horasDeAlquiler, valorTotalDeAlquiler);
		this.listadoDeAlquileres.add(alquiler1);
		vehiculo.setDisponible(false);
		
		return true;
	}

	public Map<Cliente, List<Vehiculo>> obtenerReporteDeVehiculosAlquiladosPorUsuario() {
		Map<Cliente, List<Vehiculo>> reporte = new HashMap<>();
		
		for (Alquiler alquiler : listadoDeAlquileres) {
			
			Cliente cliente = alquiler.getCliente();
			if(!reporte.containsKey(cliente)) {
				reporte.put(cliente, new ArrayList<>());
			}
			reporte.get(cliente).add(alquiler.getVehiculo());
			
		}
		
		return reporte;
	}
	
	
	
	
	
	
	
	
	
	
}
