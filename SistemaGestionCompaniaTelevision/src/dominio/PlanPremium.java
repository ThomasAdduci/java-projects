package dominio;

import java.util.ArrayList;
import java.util.List;

import excepciones.NumeroDeCanalRepetidoException;

public class PlanPremium extends Plan {

	private List<Canal> listadoCanalesPremium = new ArrayList<>();
	
	public PlanPremium(String nombre) {
		super(nombre);
	}

	@Override
	public Double obtenerCosto() {
		return 5000 * 1.20;
	}
	
	@Override
	public void agregarCanal(Canal c) throws NumeroDeCanalRepetidoException {
		
		for (Canal canal : listadoCanalesPremium) {
			if(canal.getNumero().equals(c.getNumero()))		
				throw new NumeroDeCanalRepetidoException("Ya se encuentra registrado un canal con ese numero");
		
		}

		this.listadoCanalesPremium.add(c);
	
	}

	public List<Canal> getListadoCanalesPremium() {
		return listadoCanalesPremium;
	}

	
	
}
