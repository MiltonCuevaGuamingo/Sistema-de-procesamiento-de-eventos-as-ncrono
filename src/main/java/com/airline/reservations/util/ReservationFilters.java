package com.airline.reservations.util;

import com.airline.reservations.model.ReservationEvent;

import java.util.function.Consumer;
import java.util.function.Predicate;

public final class ReservationFilters {

    public static final Predicate<ReservationEvent> VALID_RESERVATION = reservation ->
            reservation.getPrice() > 0 && !reservation.getEmails().isEmpty();

    public static final Consumer<ReservationEvent> LOG_PROCESSED_EVENT = reservation ->
            System.out.println("Evento procesado: " + reservation);

    private ReservationFilters() {
    }
}