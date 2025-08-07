package com.example.hotelmanagement.repository;

import com.example.hotelmanagement.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findByNameContainingIgnoreCase(String name);
    List<Hotel> findByBrandContainingIgnoreCase(String brand);
    List<Hotel> findByAddressCityContainingIgnoreCase(String city);
    List<Hotel> findByAddressCountryContainingIgnoreCase(String country);
    List<Hotel> findByAmenitiesContaining(String amenity);

    @Query("SELECT h.address.city as city, COUNT(h) as count FROM Hotel h GROUP BY h.address.city")
    List<Map<String, Object>> countHotelsByCity();

    @Query("SELECT h.brand as brand, COUNT(h) as count FROM Hotel h GROUP BY h.brand")
    List<Map<String, Object>> countHotelsByBrand();

    @Query("SELECT h.address.country as country, COUNT(h) as count FROM Hotel h GROUP BY h.address.country")
    List<Map<String, Object>> countHotelsByCountry();

    @Query("SELECT a as amenity, COUNT(h) as count FROM Hotel h JOIN h.amenities a GROUP BY a")
    List<Map<String, Object>> countHotelsByAmenity();
}