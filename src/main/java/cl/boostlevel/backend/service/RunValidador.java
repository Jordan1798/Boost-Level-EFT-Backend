package cl.boostlevel.backend.service;

import java.util.Locale;
import java.util.regex.Pattern;
import cl.boostlevel.backend.exception.ReglaNegocioException;
import org.springframework.http.HttpStatus;

/** Normaliza el RUN y verifica su dígito verificador; no acredita identidad. */
public final class RunValidador {
	private static final Pattern FORMATO = Pattern.compile(
			"^(?:[0-9]{7,8}|[0-9]{1,2}(?:\\.[0-9]{3}){2})-?[0-9Kk]$");
	private static final Pattern CANONICO = Pattern.compile("^[0-9]{7,8}[0-9K]$");
	private static final String MENSAJE_FORMATO = "Ingresa 7 u 8 dígitos y el dígito verificador, con puntos o guion opcionales.";
	private static final String MENSAJE_DV = "El dígito verificador del RUN no es válido.";

	private RunValidador() { }

	public static String normalizar(String valor) {
		String run = valor == null ? "" : valor.trim();
		if (!FORMATO.matcher(run).matches()) {
			throw new ReglaNegocioException(HttpStatus.BAD_REQUEST, "El RUN tiene un formato inválido.",
					java.util.Map.of("run", MENSAJE_FORMATO));
		}
		String normalizado = run.replace(".", "").replace("-", "").toUpperCase(Locale.ROOT);
		if (!CANONICO.matcher(normalizado).matches()) {
			throw new ReglaNegocioException(HttpStatus.BAD_REQUEST, "El RUN tiene un formato inválido.",
					java.util.Map.of("run", MENSAJE_FORMATO));
		}
		int suma = 0;
		for (int i = normalizado.length() - 2, factor = 2; i >= 0; i--, factor = factor == 7 ? 2 : factor + 1) {
			suma += (normalizado.charAt(i) - '0') * factor;
		}
		int resto = 11 - suma % 11;
		char esperado = resto == 11 ? '0' : resto == 10 ? 'K' : (char) ('0' + resto);
		if (normalizado.charAt(normalizado.length() - 1) != esperado) {
			throw new ReglaNegocioException(HttpStatus.BAD_REQUEST, "El RUN tiene un dígito verificador inválido.",
					java.util.Map.of("run", MENSAJE_DV));
		}
		return normalizado;
	}
}
