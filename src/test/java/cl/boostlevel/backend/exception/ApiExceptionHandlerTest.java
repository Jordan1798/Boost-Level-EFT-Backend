package cl.boostlevel.backend.exception;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

class ApiExceptionHandlerTest {
	private final ApiExceptionHandler handler = new ApiExceptionHandler();
	private final MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/v1/privado");

	@Test void conservaCodigoYCamposDeReglaNegocio() {
		var response = handler.manejarReglaNegocio(new ReglaNegocioException(
				HttpStatus.BAD_REQUEST, "Datos inválidos", Map.of("nombre", "Obligatorio")), request);
		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
		assertThat(response.getBody().campos()).containsEntry("nombre", "Obligatorio");
		assertThat(response.getBody().path()).isEqualTo("/api/v1/privado");
	}

	@Test void noFiltraDetallesDeErroresDePersistenciaNiInternos() {
		var conflicto = handler.manejarConflictoPersistencia(
				new DataIntegrityViolationException("restricción y datos privados"), request);
		var interno = handler.manejarErrorInterno(new RuntimeException("secreto interno"), request);
		assertThat(conflicto.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
		assertThat(conflicto.getBody().message()).doesNotContain("privados");
		assertThat(interno.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
		assertThat(interno.getBody().message()).doesNotContain("secreto");
	}

	@Test void responde403Y413SegunLaExcepcion() {
		assertThat(handler.manejarAccesoDenegado(new AccessDeniedException("sin permiso"), request)
				.getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);
		assertThat(handler.manejarTamanoMaximo(new MaxUploadSizeExceededException(1), request)
				.getStatusCode()).isEqualTo(HttpStatus.PAYLOAD_TOO_LARGE);
	}
}
