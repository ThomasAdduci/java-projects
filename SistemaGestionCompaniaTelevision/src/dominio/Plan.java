package dominio;

import excepciones.NumeroDeCanalRepetidoException;

public abstract class Plan {

	private Integer id;
	private Integer proximoId = 1;
	private String nombre;
	
	public Plan(String nombre) {
		this.id = proximoId++;
		this.nombre = nombre;
	}
	
	public abstract Double obtenerCosto();
	public abstract void agregarCanal(Canal c) throws NumeroDeCanalRepetidoException;
	
}
