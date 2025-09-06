package com.provider.service.JourneyService.Model;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class MedicalHelpRequest extends HelpRequest {
    private String problem;
    private int age;
    // getters/setters
}