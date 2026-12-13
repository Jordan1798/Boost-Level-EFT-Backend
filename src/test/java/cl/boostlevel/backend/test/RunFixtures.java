package cl.boostlevel.backend.test;

import java.util.concurrent.ThreadLocalRandom;

/** Genera RUN ficticios válidos para pruebas aisladas. */
public final class RunFixtures {
	private RunFixtures() { }

	public static String aleatorio() {
		return conCuerpo(Integer.toString(ThreadLocalRandom.current().nextInt(10_000_000, 100_000_000)));
	}

	public static String conCuerpo(String cuerpo) {
		int suma = 0;
		for (int i = cuerpo.length() - 1, factor = 2; i >= 0; i--, factor = factor == 7 ? 2 : factor + 1) {
			suma += (cuerpo.charAt(i) - '0') * factor;
		}
		int resto = 11 - suma % 11;
		return cuerpo + (resto == 11 ? "0" : resto == 10 ? "K" : Integer.toString(resto));
	}
}
