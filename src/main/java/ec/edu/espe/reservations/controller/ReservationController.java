package ec.edu.espe.reservations.controller;

import ec.edu.espe.reservations.model.ReservationEvent;
import ec.edu.espe.reservations.util.ReservationFilters;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private static final ReservationEvent DEFAULT_RESERVATION = new ReservationEvent(
            "RES-DEFAULT",
            "Pasajero genérico",
            1.0,
            List.of("default@aerolinea.com")
    );

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ReservationEvent> streamReservations() {
        return Flux.just(
                        new ReservationEvent("RES-001", "Ana Torres", 350.0,
                                List.of("ana.torres@correo.com")),
                        new ReservationEvent("RES-002", "Luis Pérez", -25.0,
                                List.of("luis.perez@correo.com")),
                        new ReservationEvent("RES-003", "María López", 420.5,
                                List.of("maria.lopez@correo.com", "contacto@empresa.com")),
                        new ReservationEvent("RES-004", "Carlos Rivera", 180.0,
                                List.of()),
                        new ReservationEvent("RES-005", "Sofía Andrade", 275.75,
                                List.of("sofia.andrade@correo.com"))
                )
                .filter(ReservationFilters.IS_VALID)
                .defaultIfEmpty(DEFAULT_RESERVATION)
                .doOnNext(ReservationFilters.PRINT_PROCESSED)
                .delayElements(Duration.ofMillis(700));
    }
}
