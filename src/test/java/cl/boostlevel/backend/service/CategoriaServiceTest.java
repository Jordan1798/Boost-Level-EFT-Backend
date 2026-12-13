package cl.boostlevel.backend.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import java.util.Optional;
import cl.boostlevel.backend.dto.categoria.CategoriaRequest;
import cl.boostlevel.backend.exception.ReglaNegocioException;
import cl.boostlevel.backend.model.Categoria;
import cl.boostlevel.backend.repository.CategoriaRepository;
import cl.boostlevel.backend.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

class CategoriaServiceTest {
	private final CategoriaRepository categorias = mock(CategoriaRepository.class);
	private final ProductoRepository productos = mock(ProductoRepository.class);
	private final CategoriaService service = new CategoriaService(categorias, productos);

	@Test void rechazaDuplicadosYEdicionInexistente() {
		when(categorias.existsByNombreIgnoreCase("Accesorios")).thenReturn(true);
		assertThatThrownBy(() -> service.crear(new CategoriaRequest(" Accesorios ")))
			.isInstanceOf(ReglaNegocioException.class)
			.satisfies(e -> assertThat(((ReglaNegocioException)e).getStatus()).isEqualTo(HttpStatus.CONFLICT));
		assertThatThrownBy(() -> service.actualizar("ausente", new CategoriaRequest("Nuevo")))
			.isInstanceOf(ReglaNegocioException.class)
			.satisfies(e -> assertThat(((ReglaNegocioException)e).getStatus()).isEqualTo(HttpStatus.NOT_FOUND));
	}

	@Test void noDesactivaConProductosActivosNiModificaUnaCategoriaYaInactiva() {
		Categoria activa = new Categoria("C1", "Consolas", true);
		when(categorias.findById("C1")).thenReturn(Optional.of(activa));
		when(productos.existsByCategoria_IdAndActivoTrue("C1")).thenReturn(true);
		assertThatThrownBy(() -> service.desactivar("C1")).isInstanceOf(ReglaNegocioException.class);
		assertThatThrownBy(() -> service.cambiarEstado("C1", false)).isInstanceOf(ReglaNegocioException.class);
		verify(categorias, never()).save(activa);
	}
}
