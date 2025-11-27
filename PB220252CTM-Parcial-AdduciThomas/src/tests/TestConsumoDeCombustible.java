package tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.junit.Before;
import org.junit.Test;

import dominio.Carguero;
import dominio.Exploradora;
import dominio.GestorConsumoDeCombustible;
import dominio.Mision;
import dominio.Nave;
import dominio.Sonda;
import enums.TipoDeExploradora;
import excepciones.ExcedeElTonelajeDeCargaPermitidoException;
import excepciones.IdentificadorDuplicadoException;

public class TestConsumoDeCombustible {

	private GestorConsumoDeCombustible gestor;
	
	@Before
	public void inicializacion() {
		
		gestor = new GestorConsumoDeCombustible();
		
	}
	
	@Test
	public void deberiaPermitirseElRegistroDeUnaNaveExploradoraDeLargoAlcance() throws ExcedeElTonelajeDeCargaPermitidoException, IdentificadorDuplicadoException {
		
		Nave naveExploradoraLargoAlcance = new Exploradora("E-456", "Explorator 3000", 100.00, 50.00,TipoDeExploradora.LARGO_ALCANCE);
		
		assertTrue(gestor.registrarNave(naveExploradoraLargoAlcance));
		
	}
	
	@Test (expected = ExcedeElTonelajeDeCargaPermitidoException.class)
	public void noDeberiaPermitirseElRegistroDeUnaNaveCargueraQueExcedaElTonelaje() throws ExcedeElTonelajeDeCargaPermitidoException, IdentificadorDuplicadoException {
		
		Nave naveCarguero = new Carguero("C-123", "Charguer", 80.00, 30.00, 35.00, 10000);
		
		gestor.registrarNave(naveCarguero);
		
	}
	
	@Test (expected = IdentificadorDuplicadoException.class)
	public void noDeberiaPermitirseElRegistroDeUnaNaveSondaSiElIdentificadorYaExiste() throws ExcedeElTonelajeDeCargaPermitidoException, IdentificadorDuplicadoException {
		
		Nave naveSonda = new Sonda("S-789", "Nave S-789", 80.00, 30.00);
		Nave naveSonda2 = new Sonda("S-789", "Sonda S-73", 80.00, 30.00);
		
		gestor.registrarNave(naveSonda);
		gestor.registrarNave(naveSonda2);
		
	}
	
	@Test
	public void deberiaPoderRegistrarseUnaMisionDe4HorasParaUnaNaveDeCortoAlcanceExistente() throws ExcedeElTonelajeDeCargaPermitidoException, IdentificadorDuplicadoException {
		
		Nave naveExploradoraCortoAlcance = new Exploradora("E-457", "Explorador E-57", 100.00, 50.00,TipoDeExploradora.CORTO_ALCANCE);
		
		gestor.registrarNave(naveExploradoraCortoAlcance);
		
		Mision misionCorta = new Mision(naveExploradoraCortoAlcance, 4.00, 30.00);
		
		gestor.registrarMision(misionCorta);
		
		assertTrue(gestor.getListaDeMisiones().contains(misionCorta));
		
	}
	
	@Test
	public void deberiaPoderCalcularseElConsumoDeCombustibleDeUnaNaveCargueraExistenteParaUnaMisionDe8Horas() throws ExcedeElTonelajeDeCargaPermitidoException, IdentificadorDuplicadoException {
		
		Nave naveCarguero = new Carguero("C-123", "Charguer", 80.00, 30.00, 20.00, 10000);
		gestor.registrarNave(naveCarguero);
		
		Mision misionCarguero = new Mision(naveCarguero, 8.00, 30.00);
		gestor.registrarMision(misionCarguero);
		Double totalConsumoCombustible = misionCarguero.calcularConsumoDeCombustibleParaMision(naveCarguero.calcularConsumoPorHora(), misionCarguero.getHorasDeViaje());
		assertEquals(1280, totalConsumoCombustible, 0.1);
		
	}
	
	@Test
	public void deberiaPoderCalcularseElConsumoDeCombustibleDeUnaNaveDeLargoAlcanceExistenteEnUnaMisionDe6Horas() throws ExcedeElTonelajeDeCargaPermitidoException, IdentificadorDuplicadoException {
		
		Nave naveExploradoraLargoAlcance = new Exploradora("E-456", "Explorator 3000", 100.00, 50.00,TipoDeExploradora.LARGO_ALCANCE);
		gestor.registrarNave(naveExploradoraLargoAlcance);
		
		Mision misionExploradora = new Mision(naveExploradoraLargoAlcance, 6.00, 30.00);
		gestor.registrarMision(misionExploradora);
		
		Double totalConsumoCombustible = misionExploradora.calcularConsumoDeCombustibleParaMision(naveExploradoraLargoAlcance.calcularConsumoPorHora(), misionExploradora.getHorasDeViaje());
		assertEquals(480, totalConsumoCombustible, 0.1);
	}
	
	@Test
	public void deberiaPoderObtenerseUnaColeccionDeTodasLasNavesOrdenadasPorIdentificadorAscendente() throws ExcedeElTonelajeDeCargaPermitidoException, IdentificadorDuplicadoException {
		
		Nave naveExploradoraLargoAlcance = new Exploradora("E-456", "Explorator 3000", 100.00, 50.00,TipoDeExploradora.LARGO_ALCANCE);
		Nave naveSonda = new Sonda("S-789", "Nave S-789", 80.00, 30.00);
		Nave naveCarguero = new Carguero("C-123", "Charguer", 80.00, 30.00, 25.00, 10000);
		
		gestor.registrarNave(naveExploradoraLargoAlcance);
		gestor.registrarNave(naveSonda);
		gestor.registrarNave(naveCarguero);
		
		TreeSet<Nave> navesOrdenadasPorIdentificador = (TreeSet<Nave>) gestor.getListaDeNaves();
		List<Nave> listaDeNavesOrdenadas = new ArrayList<>(navesOrdenadasPorIdentificador);
		
		assertEquals(naveCarguero.getId(), navesOrdenadasPorIdentificador.first().getId());
		assertEquals(naveSonda.getId(), navesOrdenadasPorIdentificador.last().getId());
		
	}
	
	@Test
	public void deberiaPoderObtenerseUnaColeccionDeLasNavesSondaOrdenadasPorNombreDescendente() throws ExcedeElTonelajeDeCargaPermitidoException, IdentificadorDuplicadoException {
		
		Nave sonda1 = new Sonda("S-101", "Aonda", 80.00, 30.00);
	    Nave sonda2 = new Sonda("S-102", "Honda", 85.00, 32.00);
	    Nave sonda3 = new Sonda("S-103", "Zonda", 90.00, 35.00);
	    Nave exploradora = new Exploradora("E-456", "Explorator 3000", 100.00, 40.00, TipoDeExploradora.CORTO_ALCANCE);

	    gestor.registrarNave(sonda1);
	    gestor.registrarNave(sonda2);
	    gestor.registrarNave(sonda3);
	    gestor.registrarNave(exploradora);

	    assertEquals(3, gestor.obtenerNavesSondaOrdenadasPorNombreDescendente().size());
	    assertEquals(sonda3.getNombre(), gestor.obtenerNavesSondaOrdenadasPorNombreDescendente().first().getNombre());
	    assertEquals(sonda1.getNombre(), gestor.obtenerNavesSondaOrdenadasPorNombreDescendente().last().getNombre());
	}
	
	@Test
	public void deberiaPoderObtenerseUnReporteDeTodasLasMisionesRealizadasPorCadaNaveDeTodosLosGrupos() throws ExcedeElTonelajeDeCargaPermitidoException, IdentificadorDuplicadoException {
		
		Nave sonda1 = new Sonda("S-101", "Aonda", 80.00, 30.00);
	    Nave sonda2 = new Sonda("S-102", "Honda", 85.00, 32.00);
	    Nave exploradora = new Exploradora("E-456", "Explorator 3000", 100.00, 40.00, TipoDeExploradora.CORTO_ALCANCE);
	    Nave naveCarguero = new Carguero("C-123", "Charguer", 80.00, 30.00, 25.00, 10000);

	    gestor.registrarNave(sonda1);
	    gestor.registrarNave(sonda2);
	    gestor.registrarNave(naveCarguero);
	    gestor.registrarNave(exploradora);
	    
	    Mision misionExploradora = new Mision(exploradora, 6.00, 30.00);
		gestor.registrarMision(misionExploradora);
		
		Mision misionCarguero = new Mision(naveCarguero, 8.00, 30.00);
		Mision misionCarguero2 = new Mision(naveCarguero, 6.00, 25.00);
		gestor.registrarMision(misionCarguero);
		gestor.registrarMision(misionCarguero2);

		Mision misionSonda = new Mision(sonda1, 5.00, 20.00);
		gestor.registrarMision(misionSonda);
		
		Mision misionSonda2 = new Mision(sonda2, 5.00, 20.00);
		gestor.registrarMision(misionSonda2);
		
		Mision misionSonda2Parte2 = new Mision(sonda2, 5.00, 20.00);
		gestor.registrarMision(misionSonda2Parte2);
		
		assertEquals(4, gestor.obtenerReporteDeMisiones().size());
		assertEquals(1, gestor.obtenerReporteDeMisiones().get(exploradora).size());
		assertEquals(2, gestor.obtenerReporteDeMisiones().get(naveCarguero).size());
		assertEquals(1, gestor.obtenerReporteDeMisiones().get(sonda1).size());
		assertEquals(2, gestor.obtenerReporteDeMisiones().get(sonda2).size());
		
	}
	
	
	
	
}
