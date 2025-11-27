package dominio;

public class Carguero extends Nave {
 
	private Double tonelajeDeCarga;
	private Integer cilindrada;
	
	public Carguero(String id, String nombre, Double consumoBase, Double capacidadMaximaDeCombustible, Double tonelajeDeCarga, Integer cilindrada) {
		super(id, nombre, consumoBase, capacidadMaximaDeCombustible);
		this.tonelajeDeCarga = tonelajeDeCarga;
		this.cilindrada = cilindrada;
	}

	public Double getTonelajeDeCarga() {
		return tonelajeDeCarga;
	}
	
	@Override
    public Double calcularConsumoPorHora() {
        return consumoBase + (consumoBase * 0.05 * tonelajeDeCarga);
    }
	
}
