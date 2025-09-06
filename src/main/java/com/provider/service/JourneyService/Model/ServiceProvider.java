package com.provider.service.JourneyService.Model;

import com.provider.service.JourneyService.constent.HelpType;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ServiceProvider {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;
        private String email;
        private Long mobileNo;
        private String password;
        private double latitude;
        private double longitude;
        private String landMark;

        @Enumerated(EnumType.STRING)
        private HelpType providerType; // FUEL, REPAIR, etc.

        private boolean available;
        // ...contact info, etc.

}
