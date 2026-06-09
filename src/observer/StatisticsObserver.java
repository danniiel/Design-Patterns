package observer;

import java.time.Duration;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

public class StatisticsObserver implements Observer{
    // Guarda el momento exacto en que ocurrió cada estado
    private Map<EstadoPedido, LocalTime> tiempos = new HashMap<>();

    @Override
    public void actualizar(String numeroPedido, EstadoPedido estado) {
        LocalTime ahora = LocalTime.now();
        tiempos.put(estado, ahora);

        System.out.println("📊 [ESTADÍSTICAS] Estado '" + estado +
                                   "' registrado a las " + ahora);

        // Si ya hay un estado anterior, calcula el tiempo transcurrido
        EstadoPedido estadoAnterior = getEstadoAnterior(estado);
        if (estadoAnterior != null && tiempos.containsKey(estadoAnterior)) {
            LocalTime tiempoAnterior = tiempos.get(estadoAnterior);
            Duration duracion = Duration.between(tiempoAnterior, ahora);
            System.out.println("📊 [ESTADÍSTICAS] Tiempo entre " + estadoAnterior +
                                       " → " + estado + ": " +
                                       duracion.toSeconds() + "s / " +
                                       duracion.toMillis() + "ms");
        }
    }

    // Devuelve el estado que debería haber ocurrido antes
    private EstadoPedido getEstadoAnterior(EstadoPedido actual) {
        switch (actual) {
            case PREPARANDO: return EstadoPedido.CONFIRMADO;
            case EN_CAMINO:  return EstadoPedido.PREPARANDO;
            case ENTREGADO:  return EstadoPedido.EN_CAMINO;
            default:         return null; // CONFIRMADO no tiene anterior
        }
    }

    // Llama esto al final para ver el resumen completo
    public void mostrarResumen(String numeroPedido) {
        System.out.println("\n===== RESUMEN PEDIDO #" + numeroPedido + " =====");

        EstadoPedido[] orden = {
                EstadoPedido.CONFIRMADO,
                EstadoPedido.PREPARANDO,
                EstadoPedido.EN_CAMINO,
                EstadoPedido.ENTREGADO
        };

        for (int i = 0; i < orden.length - 1; i++) {
            EstadoPedido desde = orden[i];
            EstadoPedido hasta = orden[i + 1];

            if (tiempos.containsKey(desde) && tiempos.containsKey(hasta)) {
                Duration d = Duration.between(tiempos.get(desde), tiempos.get(hasta));
                System.out.printf("  %-12s → %-12s : %d ms%n",
                                  desde, hasta, d.toMillis());
            }
        }

        if (tiempos.containsKey(EstadoPedido.CONFIRMADO) &&
                tiempos.containsKey(EstadoPedido.ENTREGADO)) {
            Duration total = Duration.between(
                    tiempos.get(EstadoPedido.CONFIRMADO),
                    tiempos.get(EstadoPedido.ENTREGADO)
            );
            System.out.println("  ─────────────────────────────────");
            System.out.println("  TIEMPO TOTAL: " + total.toSeconds() + " segundos");
        }
        System.out.println("=====================================");
    }
}
