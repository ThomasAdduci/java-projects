package tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import dominio.Bajo;
import dominio.Bateria;
import dominio.GestorDeVentas;
import dominio.Guitarra;
import dominio.Instrumento;
import dominio.Venta;
import enums.TipoDeMarca;
import excepciones.InstrumentoDuplicadoException;
import excepciones.PrecioBaseIncorrectoException;
import excepciones.VentaDuplicadaException;

public class TestVentaInstrumento {

	private GestorDeVentas gestor;
	private Venta venta;
	private Venta venta2;
	
	@Before
	public void inicializacion() {
		
		gestor = new GestorDeVentas();
		venta = new Venta();
		venta2 = new Venta();
		
	}
	
	
	//1
	@Test
	public void deberiaPermitirseElRegistroDeUnaGuitarra() throws PrecioBaseIncorrectoException, InstrumentoDuplicadoException {
		
		Instrumento guitarra1 = new Guitarra(TipoDeMarca.FENDER, "Astro", 12345678, 1000.00);
		assertTrue(gestor.registrarInstrumento(guitarra1));
		
	}
	
	//2
	@Test (expected = PrecioBaseIncorrectoException.class)
	public void noDeberiaPermitirseElRegistroDeUnBajoConPrecioBaseInvalido() throws PrecioBaseIncorrectoException, InstrumentoDuplicadoException {
		
		Instrumento bajo1 = new Bajo(TipoDeMarca.YAMAHA, "Versel", 12345679, 0.00);
		gestor.registrarInstrumento(bajo1);
		
	}
	
	//3
	@Test (expected = InstrumentoDuplicadoException.class)
	public void noDeberiaPermitirseElRegistroDeUnaBateriaEnUnaVentaConElMismoNumeroDeSerie() throws PrecioBaseIncorrectoException, InstrumentoDuplicadoException, VentaDuplicadaException {
		
		Instrumento bateria1 = new Bateria(TipoDeMarca.YAMAHA, "React", 12345676, 1000.00);
		Instrumento bateria2 = new Bateria(TipoDeMarca.YAMAHA, "React", 12345676, 1000.00);
		
		venta.agregarInstrumento(bateria1);
		venta.agregarInstrumento(bateria2);
		gestor.registrarVenta(venta);
		
	}
	
	//4
	@Test
	public void deberiaPermitirseRegistrarUnaVentaConUnaGuitarraUnaBateriaYUnBajo() throws PrecioBaseIncorrectoException, InstrumentoDuplicadoException, VentaDuplicadaException {
		
		Instrumento guitarra1 = new Guitarra(TipoDeMarca.FENDER, "Astro", 12345678, 1000.00);
		Instrumento bajo1 = new Bajo(TipoDeMarca.YAMAHA, "Versel", 12345679, 1000.00);
		Instrumento bateria1 = new Bateria(TipoDeMarca.YAMAHA, "React", 12345676, 1000.00);
		gestor.registrarInstrumento(bajo1);
		gestor.registrarInstrumento(guitarra1);
		gestor.registrarInstrumento(bateria1);
		
		venta.agregarInstrumento(guitarra1);
		venta.agregarInstrumento(bajo1);
		venta.agregarInstrumento(bateria1);
		gestor.registrarVenta(venta);
		
		assertEquals(1, gestor.getListadoDeVentas().size());
		assertEquals(3, venta.getInstrumentos().size());
	}
	
	//5
	@Test
	public void deberiaPoderCalcularseElPrecioFinalDeUnaBateria() throws PrecioBaseIncorrectoException, InstrumentoDuplicadoException {
		
		Instrumento bateria1 = new Bateria(TipoDeMarca.YAMAHA, "React", 12345676, 1000.00);
		gestor.registrarInstrumento(bateria1);
		Double valorEsperado = 1000.0 + (1000.0 * 0.30); //1300
		assertEquals(valorEsperado, bateria1.calcularPrecioFinal(), 0.1);
	}
	
	//6
	@Test
	public void deberiaPoderCalcularseElPrecioFinalDeUnaVentaConUnaGuitarraYUnBajo() throws PrecioBaseIncorrectoException, InstrumentoDuplicadoException, VentaDuplicadaException {
		
		Instrumento guitarra1 = new Guitarra(TipoDeMarca.FENDER, "Astro", 12345678, 1000.00);
		Instrumento bajo1 = new Bajo(TipoDeMarca.YAMAHA, "Versel", 12345679, 1000.00);
		gestor.registrarInstrumento(bajo1);
		gestor.registrarInstrumento(guitarra1);
		
		venta.agregarInstrumento(guitarra1);
		venta.agregarInstrumento(bajo1);
		gestor.registrarVenta(venta);
		
		// guitarra = 1000 * 1.5 = 1500
	    // bajo = 1000 + 20000 + 100 = 21100
	    // total = 22600
		Double valorEsperado = 22600.00;
		assertEquals(valorEsperado, venta.calcularMontoFinal(), 0.1);
		
	}
	
	//7
	@Test
	public void DeberiaPoderObtenerseUnaColeccionDeTodosLosInstrumentosOrdenadosPorPrecioFinalDescendente() throws PrecioBaseIncorrectoException, InstrumentoDuplicadoException {
		
		Instrumento guitarra1 = new Guitarra(TipoDeMarca.FENDER, "Astro", 12345678, 1000.00); //1500
		Instrumento bajo1 = new Bajo(TipoDeMarca.YAMAHA, "Versel", 12345679, 1000.00); //21100
		Instrumento bateria1 = new Bateria(TipoDeMarca.YAMAHA, "React", 12345676, 1000.00); //1300
		gestor.registrarInstrumento(bajo1);
		gestor.registrarInstrumento(guitarra1);
		gestor.registrarInstrumento(bateria1);
		
		assertEquals(3, gestor.obtenerInstrumentosOrdenadosPorPrecioFinalDescendente().size());
		assertEquals(bajo1.calcularPrecioFinal(), gestor.obtenerInstrumentosOrdenadosPorPrecioFinalDescendente().first().calcularPrecioFinal());
		assertEquals(bateria1.calcularPrecioFinal(), gestor.obtenerInstrumentosOrdenadosPorPrecioFinalDescendente().last().calcularPrecioFinal());
		
	}
	
	//8
	@Test
	public void deberiaPoderObtenerseUnaColeccionDeBateriasOrdenadasPorPercioFinalAscendente() throws PrecioBaseIncorrectoException, InstrumentoDuplicadoException {
		
		Instrumento guitarra1 = new Guitarra(TipoDeMarca.FENDER, "Astro", 12345678, 1000.00); //1500
		Instrumento bajo1 = new Bajo(TipoDeMarca.YAMAHA, "Versel", 12345679, 1000.00); //21100
		Instrumento bateria1 = new Bateria(TipoDeMarca.YAMAHA, "React", 12345671, 200.00); //260
		Instrumento bateria2 = new Bateria(TipoDeMarca.YAMAHA, "React", 12345676, 1000.00); //1300
		Instrumento bateria3 = new Bateria(TipoDeMarca.YAMAHA, "React", 12345672, 600.00); //780
		gestor.registrarInstrumento(bajo1);
		gestor.registrarInstrumento(guitarra1);
		gestor.registrarInstrumento(bateria1);
		gestor.registrarInstrumento(bateria2);
		gestor.registrarInstrumento(bateria3);
		
		assertEquals(3, gestor.obtenerBateriasOrdenadasPorPrecioFinalAscendente().size());
		assertEquals(bateria1.calcularPrecioFinal(), gestor.obtenerBateriasOrdenadasPorPrecioFinalAscendente().first().calcularPrecioFinal());
		assertEquals(bateria2.calcularPrecioFinal(), gestor.obtenerBateriasOrdenadasPorPrecioFinalAscendente().last().calcularPrecioFinal());
		
	}
	
	//9
	@Test
	public void DeberiaPoderObtenerseUnReporteDeTodasLasVentasQueIncluyanBajosDondeLaClaveSeaLaVentaYElValorSeaElPrecioFinal() throws PrecioBaseIncorrectoException, InstrumentoDuplicadoException, VentaDuplicadaException {
		
		Instrumento guitarra1 = new Guitarra(TipoDeMarca.FENDER, "Astro", 12345678, 1000.00);
		Instrumento bajo1 = new Bajo(TipoDeMarca.YAMAHA, "Versel", 12345679, 1000.00);
		Instrumento guitarra2 = new Guitarra(TipoDeMarca.FENDER, "Astro", 12345671, 1000.00);
		Instrumento bajo2 = new Bajo(TipoDeMarca.YAMAHA, "Versel", 12345672, 1000.00);
		gestor.registrarInstrumento(bajo1);
		gestor.registrarInstrumento(guitarra1);
		gestor.registrarInstrumento(bajo2);
		gestor.registrarInstrumento(guitarra2);
		
		venta.agregarInstrumento(guitarra1);
		venta.agregarInstrumento(bajo1);
		gestor.registrarVenta(venta);
		
		venta2.agregarInstrumento(guitarra2);
		gestor.registrarVenta(venta2);
		
		assertEquals(1, gestor.obtenerReporteDeVentasConBajos().size());
		assertEquals(22600.0 ,gestor.obtenerReporteDeVentasConBajos().get(venta), 0.1);
		
	}
	
	
}
