package ec.edu.espe.reservations.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ReservationEventTest {

    @Test
    void debeProtegerLaListaRecibidaEnElConstructor() {
        List<String> correosOriginales = new ArrayList<>(List.of("pasajero@correo.com"));
        ReservationEvent evento = new ReservationEvent("RES-001", "Ana Torres", 350.0, correosOriginales);

        correosOriginales.add("correo-alterado@correo.com");

        assertEquals(List.of("pasajero@correo.com"), evento.getEmails());
    }

    @Test
    void debeImpedirLaModificacionDeLaListaRetornada() {
        ReservationEvent evento = new ReservationEvent(
                "RES-001", "Ana Torres", 350.0, List.of("pasajero@correo.com"));

        List<String> correosObtenidos = evento.getEmails();

        assertThrows(UnsupportedOperationException.class,
                () -> correosObtenidos.add("nuevo@correo.com"));
    }
}
