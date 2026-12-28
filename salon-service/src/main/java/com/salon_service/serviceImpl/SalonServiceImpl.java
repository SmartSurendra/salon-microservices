package com.salon_service.serviceImpl;

import com.salon_service.modal.Salon;
import com.salon_service.payloadDto.SalonDTO;
import com.salon_service.payloadDto.UserDTO;
import com.salon_service.repository.SalonRepository;
import com.salon_service.serviceInterface.SalonServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalonServiceImpl implements SalonServiceInterface {

    private SalonRepository salonRepository;

    @Override
    public Salon createSalon(SalonDTO req, UserDTO user) {

        Salon salon=new Salon();
        salon.setName(req.getName());
        salon.setEmail(req.getEmail());
        salon.setCity(req.getCity());
        salon.setAddress(req.getAddress());
        salon.setImages(req.getImages());
        salon.setOwnerId(req.getOwnerId());
        salon.setOpenTime(req.getOpenTime());
        salon.setCloseTime(req.getCloseTime());
        salon.setPhoneNumber(req.getPhoneNumber());

        return salonRepository.save(salon);
    }

    @Override
    public Salon updateSalon(SalonDTO salon, UserDTO user, Long salonId) {

        Salon existingSalon= salonRepository.findById(salonId).orElse(null);
        if(existingSalon !=null && salon.getOwnerId().equals(user.getId())){

            existingSalon.setCity(salon.getCity());
            existingSalon.setName(salon.getName());
            existingSalon.setAddress(salon.getAddress());
            existingSalon.setEmail(salon.getEmail());
            existingSalon.setImages(salon.getImages());
            existingSalon.setOpenTime(salon.getOpenTime());
            existingSalon.setCloseTime(salon.getCloseTime());
            existingSalon.setOwnerId(salon.getId());
            existingSalon.setPhoneNumber(salon.getPhoneNumber());
        }
         throw new RuntimeException("salon not exist");
    }

    @Override
    public List<Salon> getAllSalons() {
        return salonRepository.findAll();
    }

    @Override
    public Salon getSalonById(Long ownerId) {
        Salon salon=salonRepository.findById(ownerId).orElseThrow(()->new RuntimeException("null"));
        if(salon==null){
            throw new RuntimeException("salon not exist");
        }
        return salon;
    }

    @Override
    public Salon getSalonByOwnerId(Long ownerId) {
        return salonRepository.findByOwnerId(ownerId);
    }

    @Override
    public List<Salon> searchSalonByCity(String city) {
        return salonRepository.searchSalon(city);
    }
}
