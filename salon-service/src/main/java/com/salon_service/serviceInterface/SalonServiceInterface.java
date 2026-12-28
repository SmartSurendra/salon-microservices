package com.salon_service.serviceInterface;

import com.salon_service.modal.Salon;
import com.salon_service.payloadDto.SalonDTO;
import com.salon_service.payloadDto.UserDTO;

import java.util.List;

public interface SalonServiceInterface {

    Salon createSalon(SalonDTO salon, UserDTO user);

    Salon updateSalon(SalonDTO salon, UserDTO user, Long salonId);

    List<Salon> getAllSalons();

    Salon getSalonById(Long ownerId);

    Salon getSalonByOwnerId(Long ownerId);

    List<Salon> searchSalonByCity(String city);

}
