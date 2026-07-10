package ec.edu.espe.reservations.util;

import ec.edu.espe.reservations.model.ReservationEvent;

import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * Funciones reutilizables para validar y observar eventos de reserva.
 */
public final class ReservationFilters {

    public static final Predicate<ReservationEvent> IS_VALID = event ->
            event != null
                    && event.getPrice() != null
                    && event.getPrice() > 0
                    && !event.getEmails().isEmpty();

    public static final Consumer<ReservationEvent> PRINT_PROCESSED = event ->
            System.out.printf("Evento procesado: %s%n", event);

    private ReservationFilters() {
        throw new IllegalStateException("Clase utilitaria");
    }
}
