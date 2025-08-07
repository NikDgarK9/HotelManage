package com.example.hotelmanagement.service;

import com.example.hotelmanagement.dto.*;

import java.util.List;
import java.util.Map;

public interface HotelService {
    List<HotelShortResponseDto> getAllHotels();
    HotelDetailedResponseDto getHotelById(Long id);
    List<HotelShortResponseDto> searchHotels(String name, String brand, String city, String country, String amenity);
    HotelShortResponseDto createHotel(HotelRequestDto hotelRequestDto);
    void addAmenitiesToHotel(Long hotelId, List<String> amenities);
    Map<String, Long> getHistogram(String param);
}