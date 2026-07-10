package ec.edu.espe.reservations.util;

import ec.edu.espe.reservations.model.ReservationEvent;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReservationFiltersTest {

    @Test
    void debeAceptarUnaReservaValida() {
        ReservationEvent event = new ReservationEvent(
                "RES-001", "Ana Torres", 350.0, List.of("ana@correo.com"));

        assertTrue(ReservationFilters.IS_VALID.test(event));
    }

    @Test
    void debeRechazarPrecioNoPositivo() {
        ReservationEvent event = new ReservationEvent(
                "RES-002", "Luis Pérez", 0.0, List.of("luis@correo.com"));

        assertFalse(ReservationFilters.IS_VALID.test(event));
    }

    @Test
    void debeRechazarListaDeCorreosVacia() {
        ReservationEvent event = new ReservationEvent(
                "RES-003", "María López", 220.0, List.of());

        assertFalse(ReservationFilters.IS_VALID.test(event));
    }
}
