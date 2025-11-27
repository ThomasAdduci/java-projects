package dominio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import excepciones.InstrumentoDuplicadoException;
import excepciones.PrecioBaseIncorrectoException;
import excepciones.VentaDuplicadaException;

public class GestorDeVentas {

	Set<Instrumento> listadoDeInstrumentos = new TreeSet<>();
	List<Venta> listadoDeVentas = new ArrayList<>();
	
	
	public Boolean registrarInstrumento(Instrumento instrumento) throws PrecioBaseIncorrectoException, InstrumentoDuplicadoException {
		if(instrumento.getPrecioBase() <= 0)
			throw new PrecioBaseIncorrectoException("El precio base debe ser mayor a 0");
		
		for (Instrumento nuevoInstrumento : listadoDeInstrumentos) {
			if(instrumento.getNumeroDeSerie().equals(nuevoInstrumento.getNumeroDeSerie()))
				throw new InstrumentoDuplicadoException("El instrumento ya se encuentra registrado bajo ese numero de serie");
		}
		
		this.listadoDeInstrumentos.add(instrumento);
		return true;
	}


	public void registrarVenta(Venta venta) throws VentaDuplicadaException {
		
		for (Venta ventaRegistrada : listadoDeVentas) {
			if(venta.getId().equals(ventaRegistrada.getId()))
				throw new VentaDuplicadaException("La venta ya se encuentra registrada");
		}
		this.listadoDeVentas.add(venta);
	}


	public List<Venta> getListadoDeVentas() {
		return listadoDeVentas;
	}


	public TreeSet<Instrumento> obtenerInstrumentosOrdenadosPorPrecioFinalDescendente() {
		
		TreeSet<Instrumento> intrumentosOrdenadosDesc = new TreeSet<>(
				(i1, i2) -> i2.calcularPrecioFinal().compareTo(i1.calcularPrecioFinal())
				);
		
		for (Instrumento instrumento : listadoDeInstrumentos) {
			intrumentosOrdenadosDesc.add(instrumento);
		}
		
		return intrumentosOrdenadosDesc;
		
	}


	public TreeSet<Bateria> obtenerBateriasOrdenadasPorPrecioFinalAscendente() {
		TreeSet<Bateria> bateriasOrdenadasAsc = new TreeSet<>(
				(i1, i2) -> i1.calcularPrecioFinal().compareTo(i2.calcularPrecioFinal())
				);
		
		for (Instrumento instrumento : listadoDeInstrumentos) {
			if(instrumento instanceof Bateria)
				bateriasOrdenadasAsc.add((Bateria) instrumento);
		}
		
		return bateriasOrdenadasAsc;
		
	}
	
	public Map<Venta, Double> obtenerReporteDeVentasConBajos() {
	    Map<Venta, Double> reporte = new HashMap<>();

	    for (Venta venta : listadoDeVentas) {
	        if (venta.tieneBajos()) {
	            reporte.put(venta, venta.calcularMontoFinal());
	        }
	    }

	    return reporte;
	}

}
