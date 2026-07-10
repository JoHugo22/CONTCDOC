package ec.edu.espe.reservations.controller;

import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

class ReservationControllerTest {

    private final ReservationController controller = new ReservationController();

    @Test
    void debeEmitirSoloLasTresReservasValidas() {
        StepVerifier.create(controller.streamReservations())
                .expectNextMatches(event -> "RES-001".equals(event.getId()))
                .expectNextMatches(event -> "RES-003".equals(event.getId()))
                .expectNextMatches(event -> "RES-005".equals(event.getId()))
                .verifyComplete();
    }
}
