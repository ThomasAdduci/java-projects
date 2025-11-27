package dominio;

public class Sonda extends Nave {

	public Sonda(String id, String nombre, Double consumoBase, Double capacidadMaximaDeCombustible) {
		super(id, nombre, consumoBase, capacidadMaximaDeCombustible);
	}

	@Override
    public Double calcularConsumoPorHora() {
        return consumoBase;
    }
	
}
