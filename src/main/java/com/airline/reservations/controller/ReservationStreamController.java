package com.airline.reservations.controller;

import com.airline.reservations.model.ReservationEvent;
import com.airline.reservations.util.ReservationFilters;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationStreamController {

    private static final ReservationEvent DEFAULT_RESERVATION = new ReservationEvent(
            "default",
            "Reserva Generica",
            1.0,
            List.of("default@airline.com")
    );

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ReservationEvent> streamReservations() {
        return Flux.just(
                        new ReservationEvent("R-001", "Ana Torres", 320.50, List.of("ana.torres@email.com")),
                        new ReservationEvent("R-002", "Luis Vega", -50.00, List.of("luis.vega@email.com")),
                        new ReservationEvent("R-003", "Maria Solis", 180.75, List.of("maria.solis@email.com")),
                        new ReservationEvent("R-004", "Carlos Ruiz", 0.00, List.of()),
                        new ReservationEvent("R-005", "Sofia Perez", 540.00, List.of("sofia.perez@email.com", "sofia@work.com"))
                )
                .filter(ReservationFilters.VALID_RESERVATION)
                .doOnNext(ReservationFilters.LOG_PROCESSED_EVENT)
                .defaultIfEmpty(DEFAULT_RESERVATION);
    }
}