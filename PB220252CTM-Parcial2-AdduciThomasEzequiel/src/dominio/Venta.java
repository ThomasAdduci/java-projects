package dominio;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import excepciones.InstrumentoDuplicadoException;

public class Venta implements Comparable<Venta> {

	private Integer id;
	private static Integer proximoId = 1;
	private Set<Instrumento> instrumentos = new HashSet<>();
	
	public Venta() {
		this.id = proximoId++;
	}


	public void agregarInstrumento(Instrumento instrumento) throws InstrumentoDuplicadoException {
		for (Instrumento nuevoInstrumento : instrumentos) {
			if(instrumento.getNumeroDeSerie().equals(nuevoInstrumento.getNumeroDeSerie()))
				throw new InstrumentoDuplicadoException("El instrumento ya se encuentra agregado a la venta");
		}
		this.instrumentos.add(instrumento);
	}


	public Integer getId() {
		return id;
	}


	public Set<Instrumento> getInstrumentos() {
		return instrumentos;
	}
	
	public Double calcularMontoFinal() {

	    double total = 0.0;

	    for (Instrumento instrumento : instrumentos) {
	        total += instrumento.calcularPrecioFinal();
	    }

	    return total;
	}
	
	public boolean tieneBajos() {
	    for (Instrumento i : instrumentos) {
	        if (i instanceof Bajo) {
	            return true;
	        }
	    }
	    return false;
	}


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
		Venta other = (Venta) obj;
		return Objects.equals(id, other.id);
	}


	@Override
	public int compareTo(Venta o) {
		return this.id.compareTo(o.id);
	}
	
	
}
