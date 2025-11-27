package dominio;

import java.util.List;

public class Suscripcion {

	private Integer id;
	private Integer proximoId = 1;
	private Cliente cliente;
	private Plan plan;
	private List<Canal> listaDeCanales;
	
	public Suscripcion(Cliente cliente, Plan plan, List<Canal> listaDeCanales) {
		this.id = proximoId++;
		this.cliente = cliente;
		this.plan = plan;
		this.listaDeCanales = listaDeCanales;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public Plan getPlan() {
		return plan;
	}
	
	
	
}
