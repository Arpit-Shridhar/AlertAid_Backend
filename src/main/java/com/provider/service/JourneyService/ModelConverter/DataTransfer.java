package com.provider.service.JourneyService.ModelConverter;

import com.provider.service.JourneyService.DTO.HelpRequestDTO;
import com.provider.service.JourneyService.Model.*;
import com.provider.service.JourneyService.Repo.*;
import com.provider.service.JourneyService.constent.HelpRequestStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataTransfer {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private FuelHelpRequestRepository fuelHelpRequest;
    @Autowired
    private RepairingHelpRequestRepository repairingHelpRequestRepository;
    @Autowired
    private MedicalHelpRequestRepository medicalHelpRequestRepository;
    @Autowired
    private FoodHelpRequestRepository foodHelpRequestRepository;

    public HelpRequest dataTransfer(HelpRequestDTO dto) {

        User savedUser = userRepository.save(dto.getUser());
        System.out.println("------------------------------------>"+savedUser);
        dto.setUser(savedUser);

        HelpRequest entity = convertDtoToEntity(dto);

        return entity;
    }

    public HelpRequest convertDtoToEntity(HelpRequestDTO dto) {
        HelpRequest request;

        switch (dto.getHelpType()) {
            case FUEL:
                FuelHelpRequest fuel = new FuelHelpRequest();
                fuel.setFuelType(dto.getFuelType());
                fuel.setQuantity(dto.getFuelQuantity());
                request = fuel;
                break;

            case REPAIR:
                RepairingHelpRequest repair = new RepairingHelpRequest();
                repair.setProblem(dto.getProblem());
                repair.setVehicleModelName(dto.getVehicleModelName());
                request = repair;
                break;

            case MEDICAL:
                MedicalHelpRequest medical = new MedicalHelpRequest();
                medical.setProblem(dto.getProblem());
                request = medical;
                break;

            case FOOD:
                FoodHelpRequest food = new FoodHelpRequest();
                food.setFoodName(dto.getFoodName());
                food.setQuantity(dto.getFoodQuantity());
                request = food;
                break;

            default:
                throw new IllegalArgumentException("Unsupported HelpType: " + dto.getHelpType());
        }

        // Set common fields
        request.setLatitude(dto.getLatitude());
        request.setLongitude(dto.getLongitude());
        request.setUser(dto.getUser());  // Save or fetch user first!
        request.setHelpType(dto.getHelpType());
        request.setCreatedTime(LocalDateTime.now());
//        request.setStatus(HelpRequestStatus.ASSIGNED);

        return request;
    }

}
