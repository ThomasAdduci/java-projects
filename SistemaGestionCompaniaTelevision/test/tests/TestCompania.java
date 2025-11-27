package tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.List;
import java.util.Map;
import java.util.TreeSet;

import org.junit.Before;
import org.junit.Test;

import dominio.Canal;
import dominio.Cliente;
import dominio.Gestor;
import dominio.Plan;
import dominio.PlanBasico;
import dominio.PlanPremium;
import dominio.Suscripcion;
import enums.ClasificacionDeCanal;
import enums.TipoDeCanal;
import excepciones.ClienteDuplicadoException;
import excepciones.NumeroDeCanalRepetidoException;
import excepciones.SuscripcionDuplicadaException;

public class TestCompania {
	
	Gestor gestorDeCompania;
	PlanBasico planbasico;
	PlanPremium planpremium;
	
	@Before
	public void inicializacion() {
		gestorDeCompania = new Gestor();
		planbasico = new PlanBasico("Plan Basico");
		planpremium = new PlanPremium("Plan Premium");
	}

	@Test
	public void dadoQueExisteUnaCompaniaSePuedeAgregarUnCliente() throws ClienteDuplicadoException {
		
		Cliente c1 = new Cliente(123, "Juan", "Kempes", 45);
		assertTrue(gestorDeCompania.agregarCliente(c1));
		
	}
	
	@Test (expected = ClienteDuplicadoException.class)
	public void dadoQueExisteUnaCompaniaAlAgregarUnClienteExistenteSeLanzaUnaClienteExistenteException() throws ClienteDuplicadoException {
		
		Cliente c1 = new Cliente(123, "Juan", "Kempes", 45);
		Cliente c2 = new Cliente(123, "Mariano", "Herrera", 20);
		
		gestorDeCompania.agregarCliente(c1);
		gestorDeCompania.agregarCliente(c2);
		
	}
	
	@Test
	public void dadoQueExisteUnaCompaniaConUnPlanBasicoYUnPlanPremiumCuandoSeObtieneElPrecioDeUnPlanPremiumDevuelve6000() {
		
		assertEquals(6000, planpremium.obtenerCosto(), 0.1);
		
	}
	
	@Test
	public void dadoQueExisteUnaCompaniaConClientesSePuedenListarLosClientesOrdenadosDeManeraAscendentePorSuDni() throws ClienteDuplicadoException {
	
		Cliente c1 = new Cliente(125, "Juan", "Kempes", 45);
		Cliente c2 = new Cliente(122, "Mariano", "Herrera", 20);
		Cliente c3 = new Cliente(123, "Lujan", "Rios", 25);
		
		gestorDeCompania.agregarCliente(c1);
		gestorDeCompania.agregarCliente(c2);
		gestorDeCompania.agregarCliente(c3);
		
		assertEquals(3, gestorDeCompania.getListaDeClientes().size());
		assertEquals(c2.getDni(), gestorDeCompania.getListaDeClientes().first().getDni());
		assertEquals(c1.getDni(), gestorDeCompania.getListaDeClientes().last().getDni());
	}
	
	@Test
	public void dadoQueExisteUnaCompaniaConSuscripcionesAPlanesBasicosYPremiumSePuedenListarLasSuscripcionesAPlanesPremium() throws ClienteDuplicadoException, NumeroDeCanalRepetidoException, SuscripcionDuplicadaException {
		
		Canal trece = new Canal(13, "Trece TV", TipoDeCanal.NOTICIAS, ClasificacionDeCanal.BASICO);
		Canal telefe = new Canal(11, "Telefe", TipoDeCanal.NOTICIAS, ClasificacionDeCanal.BASICO);
		Canal jetix = new Canal(22, "Jetix", TipoDeCanal.INFANTIL, ClasificacionDeCanal.PREMIUM);
		Canal tnt = new Canal(25, "TNT Sports", TipoDeCanal.DEPORTES, ClasificacionDeCanal.PREMIUM);
		planbasico.agregarCanal(trece);
		planbasico.agregarCanal(telefe);
		planpremium.agregarCanal(jetix);
		planpremium.agregarCanal(tnt);
		
		Cliente c1 = new Cliente(125, "Juan", "Kempes", 45);
		Cliente c2 = new Cliente(122, "Mariano", "Herrera", 20);
		Cliente c3 = new Cliente(123, "Lujan", "Rios", 25);
		gestorDeCompania.agregarCliente(c1);
		gestorDeCompania.agregarCliente(c2);
		gestorDeCompania.agregarCliente(c3);
		
		Suscripcion s1 = new Suscripcion(c1, planbasico, planbasico.getListadoCanalesBasicos());
		Suscripcion s2 = new Suscripcion(c2, planpremium, planpremium.getListadoCanalesPremium());
		Suscripcion s3 = new Suscripcion(c3, planpremium, planpremium.getListadoCanalesPremium());
		gestorDeCompania.generarSuscripcion(s1);
		gestorDeCompania.generarSuscripcion(s2);
		gestorDeCompania.generarSuscripcion(s3);
		
		assertEquals(2, gestorDeCompania.obtenerSuscripcionesPremium().size());
		
	}
	
	@Test
	public void dadoQueExisteUnaCompaniaConSuscripcionesAPlanesBasicosYPremiumSePuedenListarLosClientesSuscritosAPlanesBasicos() throws ClienteDuplicadoException, NumeroDeCanalRepetidoException, SuscripcionDuplicadaException {
		Canal trece = new Canal(13, "Trece TV", TipoDeCanal.NOTICIAS, ClasificacionDeCanal.BASICO);
		Canal telefe = new Canal(11, "Telefe", TipoDeCanal.NOTICIAS, ClasificacionDeCanal.BASICO);
		Canal jetix = new Canal(22, "Jetix", TipoDeCanal.INFANTIL, ClasificacionDeCanal.PREMIUM);
		Canal tnt = new Canal(25, "TNT Sports", TipoDeCanal.DEPORTES, ClasificacionDeCanal.PREMIUM);
		planbasico.agregarCanal(trece);
		planbasico.agregarCanal(telefe);
		planpremium.agregarCanal(jetix);
		planpremium.agregarCanal(tnt);
		
		Cliente c1 = new Cliente(125, "Juan", "Kempes", 45);
		Cliente c2 = new Cliente(122, "Mariano", "Herrera", 20);
		Cliente c3 = new Cliente(123, "Lujan", "Rios", 25);
		gestorDeCompania.agregarCliente(c1);
		gestorDeCompania.agregarCliente(c2);
		gestorDeCompania.agregarCliente(c3);
		
		Suscripcion s1 = new Suscripcion(c1, planbasico, planbasico.getListadoCanalesBasicos());
		Suscripcion s2 = new Suscripcion(c2, planbasico, planbasico.getListadoCanalesBasicos());
		Suscripcion s3 = new Suscripcion(c3, planpremium, planpremium.getListadoCanalesPremium());
		gestorDeCompania.generarSuscripcion(s1);
		gestorDeCompania.generarSuscripcion(s2);
		gestorDeCompania.generarSuscripcion(s3);
		
		assertEquals(2, gestorDeCompania.obtenerSuscripcionesBasicas().size());
	}
	
	@Test
	public void dadoQueExisteUnaCompaniaConSuscripcionesAPlanesBasicosYPremiumSePuedeMostrarElTotalDePrecioParaUnPlanBasicoOPremium() throws ClienteDuplicadoException, NumeroDeCanalRepetidoException, SuscripcionDuplicadaException {
		
		Canal trece = new Canal(13, "Trece TV", TipoDeCanal.NOTICIAS, ClasificacionDeCanal.BASICO);
		Canal telefe = new Canal(11, "Telefe", TipoDeCanal.NOTICIAS, ClasificacionDeCanal.BASICO);
		Canal jetix = new Canal(22, "Jetix", TipoDeCanal.INFANTIL, ClasificacionDeCanal.PREMIUM);
		Canal tnt = new Canal(25, "TNT Sports", TipoDeCanal.DEPORTES, ClasificacionDeCanal.PREMIUM);
		planbasico.agregarCanal(trece);
		planbasico.agregarCanal(telefe);
		planpremium.agregarCanal(jetix);
		planpremium.agregarCanal(tnt);
		
		Cliente c1 = new Cliente(125, "Juan", "Kempes", 45);
		Cliente c2 = new Cliente(122, "Mariano", "Herrera", 20);
		Cliente c3 = new Cliente(123, "Lujan", "Rios", 25);
		gestorDeCompania.agregarCliente(c1);
		gestorDeCompania.agregarCliente(c2);
		gestorDeCompania.agregarCliente(c3);
		
		Suscripcion s1 = new Suscripcion(c1, planbasico, planbasico.getListadoCanalesBasicos());
		Suscripcion s2 = new Suscripcion(c2, planbasico, planbasico.getListadoCanalesBasicos());
		Suscripcion s3 = new Suscripcion(c3, planpremium, planpremium.getListadoCanalesPremium());
		gestorDeCompania.generarSuscripcion(s1);
		gestorDeCompania.generarSuscripcion(s2);
		gestorDeCompania.generarSuscripcion(s3);
		
		assertEquals(10000.0, gestorDeCompania.obtenerPrecioTotalPlanBasico(), 0.1);
		assertEquals(6000.0, gestorDeCompania.obtenerPrecioTotalPlanPremium(), 0.1);
		
	}
	
	@Test
	public void dadoQueExisteUnCompaniaConClientesSuscritosAPlanesBasicosOPremiumSePuedeObtnerUnMapaConElPlanComoClaveYUnaListaDeClientesOrdenadosDeManeraDescendentePorDniDelClienteComoValores() throws ClienteDuplicadoException, NumeroDeCanalRepetidoException, SuscripcionDuplicadaException {
		
		Canal trece = new Canal(13, "Trece TV", TipoDeCanal.NOTICIAS, ClasificacionDeCanal.BASICO);
		Canal telefe = new Canal(11, "Telefe", TipoDeCanal.NOTICIAS, ClasificacionDeCanal.BASICO);
		Canal jetix = new Canal(22, "Jetix", TipoDeCanal.INFANTIL, ClasificacionDeCanal.PREMIUM);
		Canal tnt = new Canal(25, "TNT Sports", TipoDeCanal.DEPORTES, ClasificacionDeCanal.PREMIUM);
		planbasico.agregarCanal(trece);
		planbasico.agregarCanal(telefe);
		planpremium.agregarCanal(jetix);
		planpremium.agregarCanal(tnt);
		
		Cliente c1 = new Cliente(125, "Juan", "Kempes", 45);
		Cliente c2 = new Cliente(122, "Mariano", "Herrera", 20);
		Cliente c3 = new Cliente(123, "Lujan", "Rios", 25);
		Cliente c4 = new Cliente(127, "Mario", "Ruiz", 60);
		gestorDeCompania.agregarCliente(c1);
		gestorDeCompania.agregarCliente(c2);
		gestorDeCompania.agregarCliente(c3);
		gestorDeCompania.agregarCliente(c4);
		
		Suscripcion s1 = new Suscripcion(c1, planbasico, planbasico.getListadoCanalesBasicos());
		Suscripcion s2 = new Suscripcion(c2, planbasico, planbasico.getListadoCanalesBasicos());
		Suscripcion s3 = new Suscripcion(c3, planpremium, planpremium.getListadoCanalesPremium());
		Suscripcion s4 = new Suscripcion(c4, planpremium, planpremium.getListadoCanalesPremium());
		gestorDeCompania.generarSuscripcion(s1);
		gestorDeCompania.generarSuscripcion(s2);
		gestorDeCompania.generarSuscripcion(s3);
		gestorDeCompania.generarSuscripcion(s4);
		
		assertEquals(2, gestorDeCompania.obtenerReporteDeClientes().size());
		assertEquals(2, gestorDeCompania.obtenerReporteDeClientes().get(planbasico).size());
		assertEquals(2, gestorDeCompania.obtenerReporteDeClientes().get(planpremium).size());
		
		Map<Plan, List<Cliente>> reporte = gestorDeCompania.obtenerReporteDeClientes();
	    List<Cliente> clientesBasico = reporte.get(planbasico);
	    assertEquals(c1, (clientesBasico).get(0));
	    
	    List<Cliente> clientesPremium = reporte.get(planpremium);
	    assertEquals(c4, (clientesPremium).get(0));
	}
	
	
	
}
