package dominio;

import enums.TipoDeMarca;

public class Bajo extends Instrumento {

	public Bajo(TipoDeMarca tipo, String modelo, Integer numeroDeSerie, Double precioBase) {
		super(tipo, modelo, numeroDeSerie, precioBase);
	}
	
	@Override
    public Double calcularPrecioFinal() {
        return getPrecioBase() + 20000 + getPrecioBase() * 0.10;
    }

}
