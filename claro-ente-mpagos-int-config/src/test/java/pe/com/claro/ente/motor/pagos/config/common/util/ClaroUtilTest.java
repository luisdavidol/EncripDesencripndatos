package pe.com.claro.ente.motor.pagos.config.common.util;

import org.junit.Test;

import static org.junit.Assert.*;

public class ClaroUtilTest {

	private static final String LLAVE_BASE64 = "bW90b3JwYWdvcw==";

	@Test
	public void desencriptarUnaVez_DebeRetornarBase64() {
		String textoEncriptado = "vCPl+B/kZrU/h7tX2tUjXpxq+YtwkE8X0JKW4WO+oud91YhIeQ/T5RwcEfGHATPXMUqdR2PfyeHp9Cjm3bn1sg==";
		String resultado = ClaroUtil.desencriptar(textoEncriptado, LLAVE_BASE64);
		assertNotNull(resultado);
		assertFalse(resultado.isEmpty());
	}

	@Test
	public void desencriptarDosVeces_DebeRetornarTextoOriginal() {
		String textoEncriptado = "vCPl+B/kZrU/h7tX2tUjXpxq+YtwkE8X0JKW4WO+oud91YhIeQ/T5RwcEfGHATPXMUqdR2PfyeHp9Cjm3bn1sg==";
		String desencriptado1 = ClaroUtil.desencriptar(textoEncriptado, LLAVE_BASE64);
		String desencriptado2 = ClaroUtil.desencriptar(desencriptado1, LLAVE_BASE64);
		assertNotNull(desencriptado2);
		assertFalse(desencriptado2.isEmpty());
		System.out.println("Texto desencriptado (2 veces): " + desencriptado2);
	}

	@Test
	public void encriptarYDesencriptar_DebeSerConsistente() {
		String textoOriginal = "test1234";
		String encriptado = ClaroUtil.encriptar(textoOriginal, LLAVE_BASE64);
		assertNotNull(encriptado);
		assertFalse(encriptado.isEmpty());
		String desencriptado = ClaroUtil.desencriptar(encriptado, LLAVE_BASE64);
		assertEquals(textoOriginal, desencriptado);
	}

	@Test
	public void encriptarDosVcesYDesencriptarDosVces_DebeSerConsistente() {
		String textoOriginal = "miTextoSecreto";
		String encriptado1 = ClaroUtil.encriptar(textoOriginal, LLAVE_BASE64);
		String encriptado2 = ClaroUtil.encriptar(encriptado1, LLAVE_BASE64);
		assertNotNull(encriptado2);
		assertFalse(encriptado2.isEmpty());
		String desencriptado1 = ClaroUtil.desencriptar(encriptado2, LLAVE_BASE64);
		String desencriptado2 = ClaroUtil.desencriptar(desencriptado1, LLAVE_BASE64);
		assertEquals(textoOriginal, desencriptado2);
	}

	@Test
	public void desencriptarConLlaveVacia_RetornaVacio() {
		String resultado = ClaroUtil.desencriptar("dGVzdA==", "");
		assertEquals("", resultado);
	}

	@Test
	public void encriptarConLlaveVacia_NoLanzaExcepcion() {
		String resultado = ClaroUtil.encriptar("test", "");
		assertNotNull(resultado);
	}

	@Test
	public void encriptarTextoVacio_NoLanzaExcepcion() {
		String resultado = ClaroUtil.encriptar("", LLAVE_BASE64);
		assertNotNull(resultado);
	}

	@Test
	public void cicloEncriptarDesencriptar_DatosCredenciales() {
		String credvComercio = "XBFlTNYIGiBrZCunif+29zPiAQDbfTeD6fQo5t259bI=";
		String credvUsuario = "hgmeSSRVxqKoL+tJs+rf9czAvIS2Oiq4H03SrzRwL0qwy0wg1RuXhQCp+o0uR44t";
		String credvPassword = "cwFSpN30Tl4TQ8SDbTsI4zFKnUdj38nh6fQo5t259bI=";

		String comercio = ClaroUtil.desencriptar(ClaroUtil.desencriptar(credvComercio, LLAVE_BASE64), LLAVE_BASE64);
		String usuario = ClaroUtil.desencriptar(ClaroUtil.desencriptar(credvUsuario, LLAVE_BASE64), LLAVE_BASE64);
		String password = ClaroUtil.desencriptar(ClaroUtil.desencriptar(credvPassword, LLAVE_BASE64), LLAVE_BASE64);

		System.out.println("Comercio: " + comercio);
		System.out.println("Usuario: " + usuario);
		System.out.println("Password: " + password);

		assertNotNull(comercio);
		assertNotNull(usuario);
		assertNotNull(password);
		assertFalse(comercio.isEmpty());
		assertFalse(usuario.isEmpty());
		assertFalse(password.isEmpty());

		String encComercio1 = ClaroUtil.encriptar(comercio, LLAVE_BASE64);
		String encComercio2 = ClaroUtil.encriptar(encComercio1, LLAVE_BASE64);
		assertEquals(credvComercio, encComercio2);
	}
}
