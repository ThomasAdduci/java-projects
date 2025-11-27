package tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

import dominio.Bicicleta;
import dominio.Cliente;
import dominio.GestionDeEmpresa;
import dominio.Motocicleta;
import dominio.Vehiculo;
import enums.TipoBicicleta;
import exceptions.DniDuplicadoException;
import exceptions.VehiculoNoDisponibleException;

public class TestAlquilerDeVehiculo {

	@Test
	public void dadoQueExisteUnaEmpresaParaAlquilarVehiculosCuandoRegistroUnClienteInexistenteObtengoUnResultadoExitoso() throws DniDuplicadoException {
		
		GestionDeEmpresa mountainride = new GestionDeEmpresa();
		
		Cliente c1 = new Cliente(123, "Fabio", "Augustus");
		
		assertTrue(mountainride.registrarCliente(c1));	
	}
	
	@Test (expected = DniDuplicadoException.class)
	public void dadoQueExisteUnaEmpresaParaAlquilarVehiculosCuandoRegistroUnOtroClienteConElMismoDNIObtengoUnaExcepcionDniDuplicadoException() throws DniDuplicadoException{
		
		GestionDeEmpresa mountainride = new GestionDeEmpresa();
		
		Cliente c1 = new Cliente(123, "Fabio", "Augustus");
		Cliente c2 = new Cliente(123, "Mario", "Kempes");
		
		mountainride.registrarCliente(c1);
		mountainride.registrarCliente(c2);
		
	}
	
	@Test
	public void dadoQueExisteUnaEmpresaParaAlquilarVehiculosConVehiculosCuandoObtengoLosVehiculosBicicletaDePaseoObtengoUnaColeccionCon2Bicicletas() {
		
		GestionDeEmpresa mountainride = new GestionDeEmpresa();
		
		Vehiculo bmx = new Bicicleta("BMX Street", TipoBicicleta.MONTANIA, true);
		Vehiculo playera = new Bicicleta("Playera R24", TipoBicicleta.PASEO, false);
		Vehiculo paseo1 = new Bicicleta("Bicicleta de paseo", TipoBicicleta.PASEO, false);
		
		mountainride.agregarVehiculo(bmx);
		mountainride.agregarVehiculo(playera);
		mountainride.agregarVehiculo(paseo1);
		
		List<Bicicleta> listadoDeBicicletasDePaseo = mountainride.buscarBicicletaPorTipo(TipoBicicleta.PASEO);
		assertEquals(2, listadoDeBicicletasDePaseo.size());
	}
	
	@Test
	public void dadoQueExisteUnaEmpresaParaAlquilarVehiculosConVehiculosCuandoObtengoLosVehiculosMotoObtengoUnaColeccionCon3MotosOrdenadosPorPatenteAscendente() {
		
		GestionDeEmpresa mountainride = new GestionDeEmpresa();
		
		Vehiculo suzuki200 = new Motocicleta("Suzuki 200","ABC123", 35, 200);
		Vehiculo yamaha3x = new Motocicleta("Yamaha 3X", "BBB111", 24, 160);
		Vehiculo tornadov8 = new Motocicleta("Tornado V8", "AAB 100", 50, 220);
		Vehiculo bmx = new Bicicleta("BMX Street", TipoBicicleta.MONTANIA, true);
		
		mountainride.agregarVehiculo(suzuki200);
		mountainride.agregarVehiculo(yamaha3x);
		mountainride.agregarVehiculo(tornadov8);
		mountainride.agregarVehiculo(bmx);
		
		List<Motocicleta> listadoDeMotocicletas = mountainride.getListadoDeMotocicletas();
		for (int i = 0; i < listadoDeMotocicletas.size() - 1; i++) {
			assertTrue(listadoDeMotocicletas.get(i).getPatente().compareTo(listadoDeMotocicletas.get(i + 1).getPatente()) <= 0);
		}
	}
	
	@Test
	public void dadoQueExisteUnaEmpresaParaAlquilarVehiculosConVehiculosCuandoConsultoLosDatosDeUnVehiculoPorSuIdObtengoElVehiculo() {
		
		GestionDeEmpresa mountainride = new GestionDeEmpresa();
		
		Vehiculo suzuki200 = new Motocicleta("Suzuki 200","ABC123", 35, 200);
		Vehiculo yamaha3x = new Motocicleta("Yamaha 3X", "BBB111", 24, 160);
		Vehiculo tornadov8 = new Motocicleta("Tornado V8", "AAB 100", 50, 220);
		Vehiculo bmx = new Bicicleta("BMX Street", TipoBicicleta.MONTANIA, true);
		
		mountainride.agregarVehiculo(suzuki200);
		mountainride.agregarVehiculo(yamaha3x);
		mountainride.agregarVehiculo(tornadov8);
		mountainride.agregarVehiculo(bmx);
		
		Vehiculo vehiculoBuscado = mountainride.buscarVehiculoPorId(tornadov8.getId());
		
		assertEquals("Tornado V8", vehiculoBuscado.getNombre());
		
	}
	
	@Test
	public void dadoQueExisteUnaEmpresaParaAlquilarVehiculosConVehiculosCuandoConsultoElPrecioDeAlquilerDeUnVehiculoBicicletaDeMontaniaPorOchoHorasObtengo48000() {
		
		GestionDeEmpresa mountainride = new GestionDeEmpresa();
		
		Bicicleta bmx = new Bicicleta("BMX Street", TipoBicicleta.MONTANIA, true);
		
		mountainride.agregarVehiculo(bmx);
		
		Double valorTotalDeAlquiler = bmx.calcularAlquiler(8);
		assertEquals(48000, valorTotalDeAlquiler, 0.1);
		
	}
	
	@Test
	public void dadoQueExisteUnaEmpresaParaAlquilarVehiculosConVehiculosYClientesCuandoAlquiloUnVehiculoMotoObtengoUnResultadoExitoso() throws DniDuplicadoException, VehiculoNoDisponibleException {
		
		GestionDeEmpresa mountainride = new GestionDeEmpresa();
		
		Cliente c1 = new Cliente(123, "Fabio", "Augustus");
		mountainride.registrarCliente(c1);
		
		Motocicleta tornadov8 = new Motocicleta("Tornado V8", "AAB 100", 50, 220);
		mountainride.agregarVehiculo(tornadov8);
		
		Double valorTotalDeAlquiler = tornadov8.calcularAlquiler(8);
		
		assertTrue(mountainride.alquilarVehiculo(c1, tornadov8, 8, valorTotalDeAlquiler));
		
	}
	
	@Test (expected = VehiculoNoDisponibleException.class)
	public void dadoQueExisteUnaEmpresaParaAlquilarVehiculosConVehiculosYClientesCuandoQuieroAlquilarUnVehiculoMotoYaAlquiladoObtengoUnaExcepcionVehiculoNoDisponibleException() throws DniDuplicadoException, VehiculoNoDisponibleException {
		
		GestionDeEmpresa mountainride = new GestionDeEmpresa();
		
		Cliente c1 = new Cliente(123, "Fabio", "Augustus");
		mountainride.registrarCliente(c1);
		
		Motocicleta tornadov8 = new Motocicleta("Tornado V8", "AAB 100", 50, 220);
		mountainride.agregarVehiculo(tornadov8);
		
		Double valorTotalDeAlquiler = tornadov8.calcularAlquiler(8);
		
		mountainride.alquilarVehiculo(c1, tornadov8, 8, valorTotalDeAlquiler);
		mountainride.alquilarVehiculo(c1, tornadov8, 8, valorTotalDeAlquiler);
		
	}
	
	@Test
	public void dadoQueExisteUnaEmpresaParaAlquilarVehiculosConVehiculosYClientesCuandoConsultoLosAlquileresDeClientesObtengoUnMapaDeClaveClienteYComoValorUnaColeccionConLosVehiculosAlquiladosPorElCliente() throws DniDuplicadoException, VehiculoNoDisponibleException {
		
		GestionDeEmpresa mountainride = new GestionDeEmpresa();
		
		Cliente c1 = new Cliente(123, "Fabio", "Augustus");
		Cliente c2 = new Cliente(124, "Mario", "Casas");
		mountainride.registrarCliente(c1);
		mountainride.registrarCliente(c2);
		
		Motocicleta suzuki200 = new Motocicleta("Suzuki 200","ABC123", 35, 200);
		Motocicleta yamaha3x = new Motocicleta("Yamaha 3X", "BBB111", 24, 160);
		Motocicleta tornadov8 = new Motocicleta("Tornado V8", "AAB 100", 50, 220);
		Bicicleta bmx = new Bicicleta("BMX Street", TipoBicicleta.MONTANIA, true);
		Bicicleta playera = new Bicicleta("Playera", TipoBicicleta.PASEO, false);
		
		mountainride.agregarVehiculo(suzuki200);
		mountainride.agregarVehiculo(yamaha3x);
		mountainride.agregarVehiculo(tornadov8);
		mountainride.agregarVehiculo(bmx);
		mountainride.agregarVehiculo(playera);
		
		Double valorTotalDeAlquilerTornado = tornadov8.calcularAlquiler(8);
		Double valorTotalDeAlquilerSuzuki = suzuki200.calcularAlquiler(5);
		Double valorTotalDeAlquilerPlayera = playera.calcularAlquiler(2);
		
		mountainride.alquilarVehiculo(c1, tornadov8, 8, valorTotalDeAlquilerTornado);
		mountainride.alquilarVehiculo(c1, suzuki200, 8, valorTotalDeAlquilerSuzuki);
		mountainride.alquilarVehiculo(c1, playera, 8, valorTotalDeAlquilerPlayera);
		
		Map<Cliente, List<Vehiculo>> reporteDeVehiculosAlquiladoPorUsuario = mountainride.obtenerReporteDeVehiculosAlquiladosPorUsuario();
		List<Vehiculo> vehiculosC1 = reporteDeVehiculosAlquiladoPorUsuario.get(c1);
		assertEquals(3, vehiculosC1.size());
		assertTrue(vehiculosC1.contains(suzuki200));
		assertTrue(vehiculosC1.contains(tornadov8));
		assertTrue(vehiculosC1.contains(playera));
	}
	//vehiculos (clase padre)
	//atributos -> id (unico), nombre, campo para saber si esta disponible(booleano)
	//motos (estas poseen atributo patente, litros de combustible y cilindrada)
	//bicicletas (pueden ser bicicletas de montania o de paseo) -> ENUM (atributos -> booleano para saber si tiene frenos a disco, y tipo de bici)
	
	// valor de alquileres. (se calculan en base a las hs de uso)
	//motos $10.000 x hs
	//bicis $5.000 x hs (si es de montania 20% mas al valor de la hs)
	
	//clientes (DNI (unico), nombre y apellido)
	//gestion de alquileres -> el alquiler se hace con parametros, cliente, vehiculo alquilado, hs alquiladas y valor total del alquiler
	//se debe contar un un registro (listas) de clientes, vehiculos y alquileres.
	//para el ultimo test hay que hacer un par clave valor con cliente y listado de alquileres que hizo el cliente
}
