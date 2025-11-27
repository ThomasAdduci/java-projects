package dominio;

import java.util.ArrayList;
import java.util.List;

import excepciones.NumeroDeCanalRepetidoException;

public class PlanBasico extends Plan {

	private List<Canal> listadoCanalesBasicos = new ArrayList<>();
	
	public PlanBasico(String nombre) {
		super(nombre);
	}

	@Override
	public Double obtenerCosto() {
		return 5000.00;
	}

	@Override
	public void agregarCanal(Canal c) throws NumeroDeCanalRepetidoException {
		
		for (Canal canal : listadoCanalesBasicos) {
			if(canal.getNumero().equals(c.getNumero()))		
				throw new NumeroDeCanalRepetidoException("Ya se encuentra registrado un canal con ese numero");
		
		}

		this.listadoCanalesBasicos.add(c);
	
	}

	public List<Canal> getListadoCanalesBasicos() {
		return listadoCanalesBasicos;
	}


}
