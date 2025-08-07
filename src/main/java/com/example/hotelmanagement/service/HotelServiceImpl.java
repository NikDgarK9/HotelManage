package com.example.hotelmanagement.service;

import com.example.hotelmanagement.dto.*;
import com.example.hotelmanagement.exception.HotelNotFoundException;
import com.example.hotelmanagement.model.*;
import com.example.hotelmanagement.repository.HotelRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;

    public HotelServiceImpl(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    @Override
    public List<HotelShortResponseDto> getAllHotels() {
        return hotelRepository.findAll().stream()
                .map(this::convertToShortResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public HotelDetailedResponseDto getHotelById(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new HotelNotFoundException("Hotel not found with id: " + id));
        return convertToDetailedResponseDto(hotel);
    }

    @Override
    public List<HotelShortResponseDto> searchHotels(String name, String brand, String city, String country, String amenity) {
        if (name != null) {
            return hotelRepository.findByNameContainingIgnoreCase(name).stream()
                    .map(this::convertToShortResponseDto)
                    .collect(Collectors.toList());
        } else if (brand != null) {
            return hotelRepository.findByBrandContainingIgnoreCase(brand).stream()
                    .map(this::convertToShortResponseDto)
                    .collect(Collectors.toList());
        } else if (city != null) {
            return hotelRepository.findByAddressCityContainingIgnoreCase(city).stream()
                    .map(this::convertToShortResponseDto)
                    .collect(Collectors.toList());
        } else if (country != null) {
            return hotelRepository.findByAddressCountryContainingIgnoreCase(country).stream()
                    .map(this::convertToShortResponseDto)
                    .collect(Collectors.toList());
        } else if (amenity != null) {
            return hotelRepository.findByAmenitiesContaining(amenity).stream()
                    .map(this::convertToShortResponseDto)
                    .collect(Collectors.toList());
        } else {
            return getAllHotels();
        }
    }

    @Override
    @Transactional
    public HotelShortResponseDto createHotel(HotelRequestDto hotelRequestDto) {
        Hotel hotel = convertToEntity(hotelRequestDto);
        Hotel savedHotel = hotelRepository.save(hotel);
        return convertToShortResponseDto(savedHotel);
    }

    @Override
    @Transactional
    public void addAmenitiesToHotel(Long hotelId, List<String> amenities) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new HotelNotFoundException("Hotel not found with id: " + hotelId));

        Set<String> existingAmenities = hotel.getAmenities();
        if (existingAmenities == null) {
            existingAmenities = new HashSet<>();
        }
        existingAmenities.addAll(amenities);
        hotel.setAmenities(existingAmenities);
        hotelRepository.save(hotel);
    }

    @Override
    public Map<String, Long> getHistogram(String param) {
        Map<String, Long> result = new HashMap<>();

        switch (param.toLowerCase()) {
            case "brand":
                hotelRepository.countHotelsByBrand().forEach(map ->
                        result.put((String) map.get("brand"), (Long) map.get("count")));
                break;
            case "city":
                hotelRepository.countHotelsByCity().forEach(map ->
                        result.put((String) map.get("city"), (Long) map.get("count")));
                break;
            case "country":
                hotelRepository.countHotelsByCountry().forEach(map ->
                        result.put((String) map.get("country"), (Long) map.get("count")));
                break;
            case "amenities":
                hotelRepository.countHotelsByAmenity().forEach(map ->
                        result.put((String) map.get("amenity"), (Long) map.get("count")));
                break;
            default:
                throw new IllegalArgumentException("Invalid parameter for histogram: " + param);
        }

        return result;
    }

    private HotelShortResponseDto convertToShortResponseDto(Hotel hotel) {
        HotelShortResponseDto dto = new HotelShortResponseDto();
        dto.setId(hotel.getId());
        dto.setName(hotel.getName());
        dto.setDescription(hotel.getDescription());

        Address address = hotel.getAddress();
        if (address != null) {
            String fullAddress = address.getHouseNumber() + " " + address.getStreet() +
                    ", " + address.getCity() + ", " + address.getPostCode() +
                    ", " + address.getCountry();
            dto.setAddress(fullAddress);
        }

        Contacts contacts = hotel.getContacts();
        if (contacts != null) {
            dto.setPhone(contacts.getPhone());
        }

        return dto;
    }

    private HotelDetailedResponseDto convertToDetailedResponseDto(Hotel hotel) {
        HotelDetailedResponseDto dto = new HotelDetailedResponseDto();
        dto.setId(hotel.getId());
        dto.setName(hotel.getName());
        dto.setDescription(hotel.getDescription());
        dto.setBrand(hotel.getBrand());
        dto.setAmenities(hotel.getAmenities());

        Address address = hotel.getAddress();
        if (address != null) {
            AddressDto addressDto = new AddressDto();
            addressDto.setHouseNumber(address.getHouseNumber());
            addressDto.setStreet(address.getStreet());
            addressDto.setCity(address.getCity());
            addressDto.setCountry(address.getCountry());
            addressDto.setPostCode(address.getPostCode());
            dto.setAddress(addressDto);
        }

        Contacts contacts = hotel.getContacts();
        if (contacts != null) {
            ContactsDto contactsDto = new ContactsDto();
            contactsDto.setPhone(contacts.getPhone());
            contactsDto.setEmail(contacts.getEmail());
            dto.setContacts(contactsDto);
        }

        ArrivalTime arrivalTime = hotel.getArrivalTime();
        if (arrivalTime != null) {
            ArrivalTimeDto arrivalTimeDto = new ArrivalTimeDto();
            arrivalTimeDto.setCheckIn(arrivalTime.getCheckIn());
            arrivalTimeDto.setCheckOut(arrivalTime.getCheckOut());
            dto.setArrivalTime(arrivalTimeDto);
        }

        return dto;
    }

    private Hotel convertToEntity(HotelRequestDto dto) {
        Hotel hotel = new Hotel();
        hotel.setName(dto.getName());
        hotel.setDescription(dto.getDescription());
        hotel.setBrand(dto.getBrand());

        AddressDto addressDto = dto.getAddress();
        if (addressDto != null) {
            Address address = new Address();
            address.setHouseNumber(addressDto.getHouseNumber());
            address.setStreet(addressDto.getStreet());
            address.setCity(addressDto.getCity());
            address.setCountry(addressDto.getCountry());
            address.setPostCode(addressDto.getPostCode());
            hotel.setAddress(address);
        }

        ContactsDto contactsDto = dto.getContacts();
        if (contactsDto != null) {
            Contacts contacts = new Contacts();
            contacts.setPhone(contactsDto.getPhone());
            contacts.setEmail(contactsDto.getEmail());
            hotel.setContacts(contacts);
        }

        ArrivalTimeDto arrivalTimeDto = dto.getArrivalTime();
        if (arrivalTimeDto != null) {
            ArrivalTime arrivalTime = new ArrivalTime();
            arrivalTime.setCheckIn(arrivalTimeDto.getCheckIn());
            arrivalTime.setCheckOut(arrivalTimeDto.getCheckOut());
            hotel.setArrivalTime(arrivalTime);
        }

        return hotel;
    }
}