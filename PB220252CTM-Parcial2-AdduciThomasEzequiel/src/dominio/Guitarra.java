package dominio;

import enums.TipoDeMarca;

public class Guitarra extends Instrumento {

	public Guitarra(TipoDeMarca tipo, String modelo, Integer numeroDeSerie, Double precioBase) {
		super(tipo, modelo, numeroDeSerie, precioBase);
	}

	
	@Override
    public Double calcularPrecioFinal() {
        return getPrecioBase() + getPrecioBase() * 0.50;
    }
}
