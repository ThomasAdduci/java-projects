package dominio;

import java.util.List;

import enums.TipoBicicleta;
import interfaces.Calculable;

public class Bicicleta extends Vehiculo implements Calculable {

	private TipoBicicleta tipo;
	private boolean tieneFrenoADisco;
	
	public Bicicleta(String nombre, TipoBicicleta tipo, boolean tieneFrenoADisco) {
		super(nombre);
		this.tipo = tipo;
		this.tieneFrenoADisco = tieneFrenoADisco;
	}

	public TipoBicicleta getTipo() {
		return tipo;
	}

	public void setTipo(TipoBicicleta tipo) {
		this.tipo = tipo;
	}

	public boolean isTieneFrenoADisco() {
		return tieneFrenoADisco;
	}

	public void setTieneFrenoADisco(boolean tieneFrenoADisco) {
		this.tieneFrenoADisco = tieneFrenoADisco;
	}
	
	@Override
	public Double calcularAlquiler(Integer horasAAlquilar) {
		Double valorHora = 5000.00;
		
		if(tipo == TipoBicicleta.MONTANIA) {
			valorHora *= 1.2;
		}
		
		return valorHora * horasAAlquilar;
	}
	
}
