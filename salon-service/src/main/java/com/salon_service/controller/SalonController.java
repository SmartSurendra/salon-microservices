package com.salon_service.controller;

import com.salon_service.mapper.SalonMapper;
import com.salon_service.modal.Salon;
import com.salon_service.payloadDto.SalonDTO;
import com.salon_service.payloadDto.UserDTO;
import com.salon_service.serviceInterface.SalonServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/salon")
public class SalonController {

    @Autowired
    private SalonServiceInterface SalonserviceImplem;

    @PostMapping
    public ResponseEntity<SalonDTO> createSalon(@RequestBody SalonDTO salonDTO){

        UserDTO userDTO=new UserDTO();
        userDTO.setId(1L);
        Salon salon=SalonserviceImplem.createSalon(salonDTO,userDTO);
        SalonDTO salonDTO1= SalonMapper.mapToDTO(salon);
        return ResponseEntity.ok(salonDTO1);

    }
}
