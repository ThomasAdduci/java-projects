package dominio;

import enums.TipoDeMarca;

public class Bateria extends Instrumento {

	public Bateria(TipoDeMarca tipo, String modelo, Integer numeroDeSerie, Double precioBase) {
		super(tipo, modelo, numeroDeSerie, precioBase);
	}

	@Override
    public Double calcularPrecioFinal() {
        return getPrecioBase() + getPrecioBase() * 0.30;
    }
	
}
