package com.provider.service.JourneyService.Model;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class FoodHelpRequest extends HelpRequest {
    private String foodName;
    private int quantity;
    // getters/setters
}