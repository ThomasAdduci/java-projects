package dominio;

import java.util.Objects;

public class Cliente implements Comparable<Cliente> {

	private Integer dni;
	private String nombre;
	private String apellido;
	private Integer edad;
	
	public Cliente(Integer dni, String nombre, String apellido, Integer edad) {
		
		this.dni = dni;
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		
	}
	
    public Integer getDni() {
		return dni;
	}

	@Override
    public int compareTo(Cliente otro) {
        return this.dni.compareTo(otro.dni); // orden natural por DNI
    }

    @Override
    public int hashCode() {
        return Objects.hash(dni);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Cliente other = (Cliente) obj;
        return Objects.equals(dni, other.dni);
    }

}
