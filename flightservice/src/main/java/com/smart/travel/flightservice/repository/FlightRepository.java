package com.smart.travel.flightservice.repository;

import com.smart.travel.flightservice.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    
    // Custom query method
    List<Flight> findByOriginAndDestinationAndTravelDate(
            String origin, 
            String destination, 
            LocalDate travelDate);
    
    // Alternative with @Query annotation
    @Query("SELECT f FROM Flight f WHERE f.origin = :origin " +
           "AND f.destination = :destination " +
           "AND f.travelDate = :travelDate " +
           "AND f.available = true")
    List<Flight> findAvailableFlights(
            @Param("origin") String origin,
            @Param("destination") String destination,
            @Param("travelDate") LocalDate travelDate);
}