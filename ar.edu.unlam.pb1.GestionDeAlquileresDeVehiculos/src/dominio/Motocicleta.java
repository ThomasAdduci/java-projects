package dominio;

import enums.TipoBicicleta;
import interfaces.Calculable;

public class Motocicleta extends Vehiculo implements Comparable<Motocicleta>, Calculable {

	private String patente;
	private Integer litrosCombustible;
	private Integer cilindrada;
	
	public Motocicleta(String nombre, String patente, Integer litrosCombustible, Integer cilindrada) {
		super(nombre);
		this.patente = patente;
		this.litrosCombustible = litrosCombustible;
		this.cilindrada = cilindrada;
	}

	@Override
	public int compareTo(Motocicleta o) {
		return this.patente.compareTo(o.patente);
	}

	public String getPatente() {
		return patente;
	}

	public Integer getLitrosCombustible() {
		return litrosCombustible;
	}

	public Integer getCilindrada() {
		return cilindrada;
	}
	
	@Override
	public Double calcularAlquiler(Integer horasAAlquilar) {
		Double valorHora = 10000.00;
		
		return valorHora * horasAAlquilar;
	}

}
