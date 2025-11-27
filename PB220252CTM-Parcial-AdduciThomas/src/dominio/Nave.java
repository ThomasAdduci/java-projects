package dominio;

import java.util.Objects;

public abstract class Nave implements Comparable<Nave> {

	private String id;
	private String nombre;
	protected Double consumoBase;
	protected Double capacidadMaximaDeCombustible;
	
	
	public Nave(String id, String nombre, Double consumoBase,Double capacidadMaximaDeCombustible) {
		this.id = id;
		this.nombre = nombre;
		this.consumoBase = consumoBase;
		this.capacidadMaximaDeCombustible = capacidadMaximaDeCombustible;
	}
	
	public abstract Double calcularConsumoPorHora();
	
	public String getId() {
		return id;
	}
	
	public String getNombre() {
		return nombre;
	}

	@Override
	public int compareTo(Nave otra) {
		return this.id.compareTo(otra.id);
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
		Nave other = (Nave) obj;
		return Objects.equals(id, other.id);
	}
	
	
	
}
