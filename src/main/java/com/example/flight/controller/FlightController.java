package com.example.flight.controller;

import com.example.flight.entity.Flight;
import com.example.flight.entity.Reservation;
import com.example.flight.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @PostMapping
    public Flight addFlight(@RequestBody Flight flight) {
        return flightService.addFlight(flight);
    }

    @GetMapping
    public List<Flight> getFlights() {
        return flightService.getAllFlights();
    }

    @PostMapping("/{id}/reserve")
    public Reservation reserve(@PathVariable Long id, @RequestParam String name,
                               @RequestParam String email, @RequestParam int seats) {
        return flightService.reserveSeat(id, name, email, seats);
    }

    @DeleteMapping("/cancel/{id}")
    public void cancel(@PathVariable Long id) {
        flightService.cancelReservation(id);
    }
}

