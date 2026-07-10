package ec.edu.espe.reservations.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Evento de reserva completamente inmutable.
 */
public final class ReservationEvent {

    private final String id;
    private final String passengerName;
    private final Double price;
    private final List<String> emails;

    public ReservationEvent(String id, String passengerName, Double price, List<String> emails) {
        this.id = Objects.requireNonNull(id, "El id es obligatorio");
        this.passengerName = Objects.requireNonNull(passengerName, "El nombre del pasajero es obligatorio");
        this.price = price;
        Objects.requireNonNull(emails, "La lista de correos es obligatoria");
        this.emails = Collections.unmodifiableList(new ArrayList<>(emails));
    }

    public String getId() {
        return id;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public Double getPrice() {
        return price;
    }

    public List<String> getEmails() {
        return Collections.unmodifiableList(new ArrayList<>(emails));
    }

    @Override
    public String toString() {
        return "ReservationEvent{" +
                "id='" + id + '\'' +
                ", passengerName='" + passengerName + '\'' +
                ", price=" + price +
                ", emails=" + emails +
                '}';
    }
}
