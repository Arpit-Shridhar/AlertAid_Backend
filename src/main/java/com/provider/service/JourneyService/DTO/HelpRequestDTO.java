package com.provider.service.JourneyService.DTO;

import com.provider.service.JourneyService.Model.User;
import com.provider.service.JourneyService.constent.FuelType;
import com.provider.service.JourneyService.constent.HelpType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HelpRequestDTO
{

    private HelpType helpType;

    private User user;

    private double latitude;
    private double longitude;

    // Type-specific fields (set only those that are relevant):
    private FuelType fuelType;
    private Double fuelQuantity;
    private String problem;
    private String vehicleModelName;
    private String foodName;
    private Integer foodQuantity;
}
