package com.salon_service.mapper;
import com.salon_service.modal.Salon;
import com.salon_service.payloadDto.SalonDTO;

public class SalonMapper {

    public static SalonDTO mapToDTO(Salon salon){

        SalonDTO salonDTO= new SalonDTO();
        salonDTO.setId(salon.getId());
        salonDTO.setName(salon.getName());
        salonDTO.setAddress(salon.getAddress());
        salonDTO.setCity(salon.getCity());
        salonDTO.setImages(salon.getImages());
        salonDTO.setCloseTime(salon.getCloseTime());
        salonDTO.setOpenTime(salon.getOpenTime());
        salonDTO.setPhoneNumber(salon.getPhoneNumber());
        salonDTO.setOwnerId(salon.getOwnerId());

        return salonDTO;
    }
}
