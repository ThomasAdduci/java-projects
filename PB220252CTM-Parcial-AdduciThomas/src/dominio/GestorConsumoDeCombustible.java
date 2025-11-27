package dominio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import excepciones.ExcedeElTonelajeDeCargaPermitidoException;
import excepciones.IdentificadorDuplicadoException;

public class GestorConsumoDeCombustible {

	
	Set<Nave> listaDeNaves = new TreeSet<>();
	List<Mision> listaDeMisiones = new ArrayList<>();
	
	public boolean registrarNave(Nave nave) throws ExcedeElTonelajeDeCargaPermitidoException, IdentificadorDuplicadoException {
		
		if(nave instanceof Carguero) {
			Carguero carguero = (Carguero) nave;
			if(carguero.getTonelajeDeCarga() > 30) {
				throw new ExcedeElTonelajeDeCargaPermitidoException("Excede el maximo permitido de tonelaje de carga");
			}
		}
		
		for (Nave naveDeLaColeccion : listaDeNaves) {
			if(nave.getId().equals(naveDeLaColeccion.getId())) {
				throw new IdentificadorDuplicadoException("Ya existe una nave con ese identificador");
			}
		}
		
		this.listaDeNaves.add(nave);
		
		return true;
	}

	public void registrarMision(Mision mision) {
		this.listaDeMisiones.add(mision);
		
	}

	public List<Mision> getListaDeMisiones() {
		return listaDeMisiones;
	}

	public Set<Nave> getListaDeNaves() {
		return listaDeNaves;
	}

	public TreeSet<Nave> obtenerNavesSondaOrdenadasPorNombreDescendente() {
		TreeSet<Nave> navesOrdenadasDesc = new TreeSet<>(
			    (n1, n2) -> n2.getNombre().compareTo(n1.getNombre())
			);
		
		for (Nave nave : listaDeNaves) {
			if(nave instanceof Sonda) {
				navesOrdenadasDesc.add(nave);
			}
		}
		
		return navesOrdenadasDesc;
	}

	public Map<Nave, List<Mision>> obtenerReporteDeMisiones() {
		
		Map<Nave, List<Mision>> reporte = new HashMap<>();
		
		for (Mision mision : listaDeMisiones) {
			
			Nave nave = mision.getNave();
			
			if(reporte.containsKey(nave)) {
				List<Mision> valorMapa = reporte.get(nave);
				valorMapa.add(mision);
			} else {
				List<Mision> lista = new ArrayList<>();
				lista.add(mision);
				reporte.put(nave, lista);
			}
			
			
		}
		
		
		
		return reporte;
	}

}
