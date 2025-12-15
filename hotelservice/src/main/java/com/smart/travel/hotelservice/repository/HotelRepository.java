package com.smart.travel.hotelservice.repository;

import com.smart.travel.hotelservice.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {

    boolean existsByIdAndAvailableTrue(Long id);

    List<Hotel> findByNameContainingIgnoreCase(String name);

    List<Hotel> findByLocationAndAvailableTrue(String location);

    @Query("""
        SELECT h FROM Hotel h
        WHERE h.location = :location
        AND h.available = true
        AND h.roomsAvailable >= :rooms
        AND h.pricePerNight <= :maxPrice
        AND (:hotelType IS NULL OR h.hotelType = :hotelType)
    """)
    List<Hotel> findAvailableHotelsWithFilters(
            @Param("location") String location,
            @Param("rooms") int rooms,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("hotelType") String hotelType
    );
}
