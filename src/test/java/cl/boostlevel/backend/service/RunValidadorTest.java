package cl.boostlevel.backend.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import cl.boostlevel.backend.exception.ReglaNegocioException;

class RunValidadorTest {

	@Test
	void aceptaYNormalizaDigitosValidosIncluidosKYCero() {
		assertThat(RunValidador.normalizar("12.345.678-5")).isEqualTo("123456785");
		assertThat(RunValidador.normalizar("1234567-4")).isEqualTo("12345674");
		assertThat(RunValidador.normalizar("10.000.013-k")).isEqualTo("10000013K");
		assertThat(RunValidador.normalizar("100000040")).isEqualTo("100000040");
	}

	@Test
	void rechazaDigitoErroneoConErrorDelCampoRun() {
		assertThatThrownBy(() -> RunValidador.normalizar("12.345.678-K"))
				.isInstanceOf(ReglaNegocioException.class)
				.satisfies(error -> assertThat(((ReglaNegocioException) error).getCampos())
						.containsEntry("run", "El dígito verificador del RUN no es válido."));
	}

	@Test
	void rechazaFormatoInvalidoYVacio() {
		for (String run : new String[] { "", "12.34-5678-5", "123456-5", "123456789-5" }) {
			assertThatThrownBy(() -> RunValidador.normalizar(run))
					.isInstanceOf(ReglaNegocioException.class)
					.satisfies(error -> assertThat(((ReglaNegocioException) error).getCampos())
							.containsKey("run"));
		}
		assertThatThrownBy(() -> RunValidador.normalizar(null))
				.isInstanceOf(ReglaNegocioException.class);
	}
}
