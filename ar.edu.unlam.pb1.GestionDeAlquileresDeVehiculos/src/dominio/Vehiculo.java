package dominio;

public class Vehiculo {

	private Integer id;
	private static Integer proximoId = 1;
	private String nombre;
	private boolean isDisponible;
	
	
	public Vehiculo(String nombre) {
		this.id = proximoId++;
		this.nombre = nombre;
		this.isDisponible = true;
	}


	public Integer getId() {
		return id;
	}


	public static Integer getProximoId() {
		return proximoId;
	}


	public String getNombre() {
		return nombre;
	}


	public boolean isDisponible() {
		return isDisponible;
	}


	public void setDisponible(boolean isDisponible) {
		this.isDisponible = isDisponible;
	}
	
}
