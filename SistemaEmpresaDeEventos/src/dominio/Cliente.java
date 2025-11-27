package dominio;

public class Cliente implements Comparable<Cliente> {

	private Integer dni;
	private String nombre;
	private String apellido;
	
	
	public Cliente(Integer dni, String nombre, String apellido) {
		this.dni = dni;
		this.nombre = nombre;
		this.apellido = apellido;
	}


	@Override
	public int compareTo(Cliente c) {
		return this.dni.compareTo(c.dni);
	}


	public Integer getDni() {
		return dni;
	}


	public String getApellido() {
		return apellido;
	}

}
