package tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.Before;
import org.junit.Test;

import dominio.Cliente;
import dominio.Conferencia;
import dominio.Evento;
import dominio.Gestor;
import dominio.Taller;
import excepciones.CantidadMaximaDeParticipanteException;
import excepciones.ClienteDuplicadoException;
import excepciones.EventoDuplicadoException;
import excepciones.ParticipanteDuplicadoException;
import enums.TipoDeSala;

public class TestEmpresa {

	Gestor gestor;
	
	@Before
	public void inicializacion() {
		gestor = new Gestor();
	}
	
	
	@Test
	public void dadoQueExisteUnaEmpresaCuandoAgregoUnClienteObtengoUnResultadoExitoso() throws ClienteDuplicadoException {
		
		Cliente c1 = new Cliente(123, "Jorge", "Molinari");
		assertTrue(gestor.registrarCliente(c1));
		
	}
	
	@Test (expected = EventoDuplicadoException.class)
	public void dadoQueExisteUnaEmpresaCuandoAgregoUnEventoExistenteObtengoUnaEventoDuplicadoException() throws ClienteDuplicadoException, ParticipanteDuplicadoException, EventoDuplicadoException, CantidadMaximaDeParticipanteException {
		
		Cliente c1 = new Cliente(123, "Jorge", "Molinari");
		Cliente c2 = new Cliente(124, "Maria", "Becerra");
		gestor.registrarCliente(c1);
		gestor.registrarCliente(c2);
		LocalDateTime fecha = LocalDateTime.of(2025, 5, 12, 8,14);
		
		Evento taller = new Taller("E-1", fecha, "Sala gamer", TipoDeSala.MEDIANA, "Persona X", 5, 60);
		taller.agregarParticipante(c1);
		taller.agregarParticipante(c2);
		Evento taller2 = new Taller("E-1", fecha, "Sala grande", TipoDeSala.GRANDE, "Persona Z", 3, 30);
		
		gestor.agregarEvento(taller);
		gestor.agregarEvento(taller2);
	}
	
	@Test
	public void dadoQueExisteUnaEmpresaConEventosCuandoBuscoUnEventoExistentePorSuCodigoObtengoElEvento() throws ClienteDuplicadoException, ParticipanteDuplicadoException, EventoDuplicadoException {
		
		LocalDateTime fecha = LocalDateTime.of(2025, 5, 12, 8,14);
		
		Evento taller = new Taller("E-1", fecha, "Sala gamer", TipoDeSala.MEDIANA, "Persona X", 5, 60);
		Evento taller2 = new Taller("E-2", fecha, "Sala grande", TipoDeSala.GRANDE, "Persona Z", 3, 30);
		Evento taller3 = new Taller("E-3", fecha, "Sala de taller", TipoDeSala.GRANDE, "Persona F", 3, 30);
		gestor.agregarEvento(taller);
		gestor.agregarEvento(taller2);
		gestor.agregarEvento(taller3);
		
		assertEquals("E-1", gestor.buscarEventoPorCodigo("E-1").getId());
	}
	
	@Test
	public void dadoQueExisteUnaEmpresaConEventosCuandoVerificoSiUnClienteSeEncuentraEntreLosParticipantesDeUnEventoPorClienteYExisteObtengoUnResultadoPositivo() throws ClienteDuplicadoException, ParticipanteDuplicadoException, EventoDuplicadoException, CantidadMaximaDeParticipanteException  {
		
		Cliente c1 = new Cliente(123, "Jorge", "Molinari");
		Cliente c2 = new Cliente(124, "Maria", "Becerra");
		gestor.registrarCliente(c1);
		gestor.registrarCliente(c2);
		LocalDateTime fecha = LocalDateTime.of(2025, 5, 12, 8,14);
		
		Evento taller = new Taller("E-1", fecha, "Sala gamer", TipoDeSala.MEDIANA, "Persona X", 5, 60);
		taller.agregarParticipante(c1);
		taller.agregarParticipante(c2);
		
		gestor.agregarEvento(taller);
		
		assertTrue(taller.tieneParticipante(c1.getDni()));
	}
	
	@Test (expected = ParticipanteDuplicadoException.class)
	public void dadoQueExisteUnaEmpresaConEventosCuandoAgregoUnClienteAUnEventoDondeExisteElClienteObtengoUnaClienteExistenteEnEventoException() throws ClienteDuplicadoException, ParticipanteDuplicadoException, CantidadMaximaDeParticipanteException {
		
		Cliente c1 = new Cliente(123, "Jorge", "Molinari");
		gestor.registrarCliente(c1);
		LocalDateTime fecha = LocalDateTime.of(2025, 5, 12, 8,14);
		
		Evento taller = new Taller("E-1", fecha, "Sala gamer", TipoDeSala.MEDIANA, "Persona X", 5, 60);
		taller.agregarParticipante(c1);
		taller.agregarParticipante(c1);
	}
	
	@Test (expected = CantidadMaximaDeParticipanteException.class)
	public void dadoQueExisteUnaEmpresaConEventosCuandoAgregoUnClienteAUnTallerSinCupoDondeNoExisteElClienteObtengoUnResultadoFallido() throws ClienteDuplicadoException, ParticipanteDuplicadoException, CantidadMaximaDeParticipanteException {
		Cliente c1 = new Cliente(123, "Jorge", "Molinari");
		Cliente c2 = new Cliente(124, "Mariano", "Moreno");
		Cliente c3 = new Cliente(125, "Alphonso", "Davies");
		gestor.registrarCliente(c1);
		gestor.registrarCliente(c2);
		gestor.registrarCliente(c3);
		LocalDateTime fecha = LocalDateTime.of(2025, 5, 12, 8,14);
		
		Evento taller = new Taller("E-1", fecha, "Sala gamer", TipoDeSala.MEDIANA, "Persona X", 2, 60);
		taller.agregarParticipante(c1);
		taller.agregarParticipante(c2);
		taller.agregarParticipante(c3);
	}
	
	@Test
	public void dadoQueExisteUnaEmpresaConEventosCuandoConsultoLaRecaudacionTodalDeUnEventoTallerCon10ParticipantesRecibo250000() throws ClienteDuplicadoException, ParticipanteDuplicadoException, CantidadMaximaDeParticipanteException {
		
		Cliente c1 = new Cliente(123, "Jorge", "Molinari");
		Cliente c2 = new Cliente(124, "Mariano", "Moreno");
		Cliente c3 = new Cliente(125, "Alphonso", "Davies");
		Cliente c4 = new Cliente(126, "Leo", "Messi");
		Cliente c5 = new Cliente(127, "Leo", "Paredes");
		Cliente c6 = new Cliente(128, "Miguel", "Merentiel");
		Cliente c7 = new Cliente(129, "Julian", "Alvarez");
		Cliente c8 = new Cliente(130, "Lautaro", "Martinez");
		Cliente c9 = new Cliente(131, "Carlos", "Tevez");
		Cliente c10 = new Cliente(132, "Martin", "Palermo");
		gestor.registrarCliente(c1);
		gestor.registrarCliente(c2);
		gestor.registrarCliente(c3);
		gestor.registrarCliente(c4);
		gestor.registrarCliente(c5);
		gestor.registrarCliente(c6);
		gestor.registrarCliente(c7);
		gestor.registrarCliente(c8);
		gestor.registrarCliente(c9);
		gestor.registrarCliente(c10);
		LocalDateTime fecha = LocalDateTime.of(2025, 5, 12, 8,14);
		
		Evento taller = new Taller("E-1", fecha, "Sala gamer", TipoDeSala.MEDIANA, "Persona X", 10, 60);
		Evento conferencia = new Conferencia("C-1", fecha, "Sala Magna", TipoDeSala.GRANDE, "Persona Z", "Tema Politico");
		taller.agregarParticipante(c1);
		taller.agregarParticipante(c2);
		taller.agregarParticipante(c3);
		taller.agregarParticipante(c4);
		taller.agregarParticipante(c5);
		taller.agregarParticipante(c6);
		taller.agregarParticipante(c7);
		taller.agregarParticipante(c8);
		taller.agregarParticipante(c9);
		taller.agregarParticipante(c10);
		conferencia.agregarParticipante(c1);
		conferencia.agregarParticipante(c2);
		
		assertEquals(250000.00, taller.calcularRecaudacionTotal(), 0.1);
	}
	
	@Test
	public void dadoQueExisteUnaEmpresaConEventos3ConferenciasObtengoUnaListaCon3Conferencias() throws EventoDuplicadoException {
		
		LocalDateTime fecha = LocalDateTime.of(2025, 5, 12, 8,14);
		Evento conferencia = new Conferencia("C-1", fecha, "Sala Magna", TipoDeSala.GRANDE, "Persona Z", "Tema Politico");
		Evento conferencia2 = new Conferencia("C-2", fecha, "Sala del Fuerte", TipoDeSala.GRANDE, "Persona F", "Tema Deportivo");
		Evento conferencia3 = new Conferencia("C-3", fecha, "Sala de la Catedral", TipoDeSala.GRANDE, "Persona Z", "Tema Economico");
		gestor.agregarEvento(conferencia);
		gestor.agregarEvento(conferencia2);
		gestor.agregarEvento(conferencia3);
		
		assertEquals(3, gestor.obtenerListadoDeConferencias().size());
	}
	
	@Test
	public void dadoQueExisteUnaEmpresaConEventosCuandoConsultoLosParticipantesDeConferenciasObtengoUnMapaConLasConferenciasComoClaveYUnaColeccionDeParticipantesPorConferenciaOrdenadaPorApellido() throws EventoDuplicadoException, ClienteDuplicadoException, ParticipanteDuplicadoException, CantidadMaximaDeParticipanteException {
		
		LocalDateTime fecha = LocalDateTime.of(2025, 5, 12, 8,14);
		Evento conferencia = new Conferencia("C-1", fecha, "Sala Magna", TipoDeSala.GRANDE, "Persona Z", "Tema Politico");
		Evento conferencia2 = new Conferencia("C-2", fecha, "Sala del Fuerte", TipoDeSala.GRANDE, "Persona F", "Tema Deportivo");
		Evento taller = new Taller("E-1", fecha, "Sala gamer", TipoDeSala.MEDIANA, "Persona X", 10, 60);
		gestor.agregarEvento(conferencia);
		gestor.agregarEvento(conferencia2);
		gestor.agregarEvento(taller);
		
		Cliente c1 = new Cliente(123, "Jorge", "Ferrero");
		Cliente c2 = new Cliente(124, "Mariano", "Abad");
		Cliente c3 = new Cliente(125, "Alphonso", "Davies");
		Cliente c4 = new Cliente(126, "Leo", "Messi");
		Cliente c5 = new Cliente(127, "Leo", "Paredes");
		Cliente c6 = new Cliente(128, "Miguel", "Merentiel");
		gestor.registrarCliente(c1);
		gestor.registrarCliente(c2);
		gestor.registrarCliente(c3);
		gestor.registrarCliente(c4);
		gestor.registrarCliente(c5);
		gestor.registrarCliente(c6);
		
		conferencia.agregarParticipante(c1);
		conferencia.agregarParticipante(c2);
		conferencia.agregarParticipante(c3);
		conferencia2.agregarParticipante(c4);
		
		assertEquals(3, gestor.obtenerReporteDeParticipantesPorEvento().get(conferencia).size());
		assertEquals(1, gestor.obtenerReporteDeParticipantesPorEvento().get(conferencia2).size());
		assertEquals(c2.getApellido(), gestor.obtenerReporteDeParticipantesPorEvento().get(conferencia).getFirst().getApellido());
		assertEquals(c1.getApellido(), gestor.obtenerReporteDeParticipantesPorEvento().get(conferencia).getLast().getApellido());
	}
	
	
	
	
	
	
	
	
	
}
