package cl.boostlevel.backend.service;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import cl.boostlevel.backend.exception.ReglaNegocioException;
import org.junit.jupiter.api.Test;

class PoliticaContrasenasTest {
	@Test void aceptaDoceCaracteresYSetentaYDosBytes() {
		assertThatCode(() -> PoliticaContrasenas.validar("123456789012", "password")).doesNotThrowAnyException();
		assertThatCode(() -> PoliticaContrasenas.validar("x".repeat(72), "password")).doesNotThrowAnyException();
	}
	@Test void rechazaNulaCortaYUnicodeSobreLimite() {
		for (String password : new String[] { null, "12345678901", "á".repeat(37) }) {
			assertThatThrownBy(() -> PoliticaContrasenas.validar(password, "clave"))
				.isInstanceOf(ReglaNegocioException.class)
				.satisfies(error -> org.assertj.core.api.Assertions.assertThat(
						((ReglaNegocioException) error).getCampos()).containsKey("clave"));
		}
	}
}
