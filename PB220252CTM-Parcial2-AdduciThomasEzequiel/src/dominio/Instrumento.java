package dominio;

import java.util.Objects;

import enums.TipoDeMarca;

public abstract class Instrumento implements Comparable<Instrumento> {

	private TipoDeMarca tipo;
	private String modelo;
	private Integer numeroDeSerie;
	private Double precioBase;
	
	
	public Instrumento(TipoDeMarca tipo, String modelo, Integer numeroDeSerie, Double precioBase) {
		this.tipo = tipo;
		this.modelo = modelo;
		this.numeroDeSerie = numeroDeSerie;
		this.precioBase = precioBase;
	}
	
	public abstract Double calcularPrecioFinal();

	public Double getPrecioBase() {
		return precioBase;
	}


	public Integer getNumeroDeSerie() {
		return numeroDeSerie;
	}


	@Override
	public int hashCode() {
		return Objects.hash(numeroDeSerie);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Instrumento other = (Instrumento) obj;
		return Objects.equals(numeroDeSerie, other.numeroDeSerie);
	}
	
    @Override
    public int compareTo(Instrumento otro) {
        return this.numeroDeSerie.compareTo(otro.numeroDeSerie);
    }
	
}
