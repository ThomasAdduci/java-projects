package dominio;

import java.util.Objects;

import enums.ClasificacionDeCanal;
import enums.TipoDeCanal;

public class Canal {

	private Integer numero;
	private String nombre;
	private TipoDeCanal tipo;
	private ClasificacionDeCanal clasificacion;
	
	public Canal(Integer numero, String nombre, TipoDeCanal tipo, ClasificacionDeCanal clasificacion) {
		this.numero = numero;
		this.nombre = nombre;
		this.tipo = tipo;
		this.clasificacion = clasificacion;
	}

	public Integer getNumero() {
		return numero;
	}

	@Override
	public int hashCode() {
		return Objects.hash(numero);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Canal other = (Canal) obj;
		return Objects.equals(numero, other.numero);
	}
	
	
	
}
