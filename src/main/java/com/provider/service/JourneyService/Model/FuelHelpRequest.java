package com.provider.service.JourneyService.Model;

import com.provider.service.JourneyService.constent.FuelType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;


    @Entity
    @Data
    public class FuelHelpRequest extends HelpRequest {
        @Enumerated(EnumType.STRING)
        private FuelType fuelType; // PETROL, DIESEL, etc.

        private double quantity;
        // getters/setters
    }

