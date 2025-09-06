package com.provider.service.JourneyService.Model;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class RepairingHelpRequest extends HelpRequest {
    private String problem;
    private String vehicleModelName;
    // getters/setters
}