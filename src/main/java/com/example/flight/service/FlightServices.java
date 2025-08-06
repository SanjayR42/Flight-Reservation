package com.example.flight.service;

import com.example.flight.entity.Flight;
import com.example.flight.entity.Reservation;
import com.example.flight.repository.FlightRepository;
import com.example.flight.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FlightService {

    @Autowired
    private FlightRepository flightRepo;

    @Autowired
    private ReservationRepository reservationRepo;

    public Flight addFlight(Flight flight) {
        return flightRepo.save(flight);
    }

    public List<Flight> getAllFlights() {
        return flightRepo.findAll();
    }

    public Reservation reserveSeat(Long flightId, String name, String email, int seats) {
        Flight flight = flightRepo.findById(flightId).orElseThrow();
        if (flight.getSeatsAvailable() < seats) {
            throw new RuntimeException("Not enough seats available");
        }

        flight.setSeatsAvailable(flight.getSeatsAvailable() - seats);
        flightRepo.save(flight);

        Reservation r = new Reservation();
        r.setPassengerName(name);
        r.setPassengerEmail(email);
        r.setSeatsBooked(seats);
        r.setReservedAt(LocalDateTime.now());
        r.setFlight(flight);
        return reservationRepo.save(r);
    }

    public void cancelReservation(Long id) {
        Reservation r = reservationRepo.findById(id).orElseThrow();
        Flight f = r.getFlight();
        f.setSeatsAvailable(f.getSeatsAvailable() + r.getSeatsBooked());
        reservationRepo.delete(r);
        flightRepo.save(f);
    }
}
