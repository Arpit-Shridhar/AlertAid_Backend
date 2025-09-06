package com.provider.service.JourneyService.Controller;

import com.provider.service.JourneyService.DTO.HelpRequestDTO;
import com.provider.service.JourneyService.DTO.ResponseToUser;
import com.provider.service.JourneyService.ExcaptionClass.InvalidRequestException;
import com.provider.service.JourneyService.Service.HelpRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins = "http://localhost:8080")
@RestController
@RequestMapping("/api/help")
public class HelpController {

    @Autowired
    private HelpRequestService helpService;

    @PostMapping("/request")
    public ResponseEntity<?> createRequest(@RequestBody HelpRequestDTO dto) {

        try{
            ResponseToUser helpRequest = helpService.createRequest(dto);

            System.out.println("--------------------------> Help"+helpRequest);

            return ResponseEntity.status(HttpStatus.ACCEPTED).body(helpRequest);
        }catch (InvalidRequestException e){
            throw new InvalidRequestException("Provided data is invalid.");
        }

    }

}
