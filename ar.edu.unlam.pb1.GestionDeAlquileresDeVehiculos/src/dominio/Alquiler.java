package dominio;

public class Alquiler {

	private Cliente cliente;
    private Vehiculo vehiculo;
    private Integer horas;
    private Double costoTotal;

    public Alquiler(Cliente cliente, Vehiculo vehiculo, Integer horas, Double costoTotal) {
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.horas = horas;
        this.costoTotal = costoTotal;
    }

	public Cliente getCliente() {
		return cliente;
	}
	
	public Vehiculo getVehiculo() {
		return vehiculo;
	}
	
}
