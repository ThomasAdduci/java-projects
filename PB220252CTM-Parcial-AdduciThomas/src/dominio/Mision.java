package dominio;

public class Mision {

	private Nave nave;
	private Double horasDeViaje;
	private Double combustibleNecesario;
	
	public Mision(Nave nave, Double horasDeViaje, Double combustibleNecesario) {
		this.nave = nave;
		this.horasDeViaje = horasDeViaje;
		this.combustibleNecesario = combustibleNecesario;
	}

	public Double getHorasDeViaje() {
		return horasDeViaje;
	}

	public Double calcularConsumoDeCombustibleParaMision(Double consumoPorHora, Double horasDeViaje) {
		
		return consumoPorHora * horasDeViaje;
		
	}

	public Nave getNave() {
		return nave;
	}
	
}
