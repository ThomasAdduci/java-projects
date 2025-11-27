package dominio;

import enums.TipoDeExploradora;

public class Exploradora extends Nave {

	private TipoDeExploradora tipo;
	
	public Exploradora(String id, String nombre, Double consumoBase, Double capacidadMaximaDeCombustible, TipoDeExploradora tipo) {
		super(id, nombre, consumoBase, capacidadMaximaDeCombustible);
		this.tipo = tipo;
	}
	
	@Override
    public Double calcularConsumoPorHora() {
		if (tipo == TipoDeExploradora.CORTO_ALCANCE) {
			return consumoBase * 0.9;
		} else {
			return consumoBase * 0.8;
		}
	        
    }
	
}
