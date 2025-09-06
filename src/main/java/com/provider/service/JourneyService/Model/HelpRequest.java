package com.provider.service.JourneyService.Model;


import com.provider.service.JourneyService.constent.HelpRequestStatus;
import com.provider.service.JourneyService.constent.HelpType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class HelpRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double latitude;
    private double longitude;

    @ManyToOne
    private User user;

    @Enumerated(EnumType.STRING)
    private HelpRequestStatus status;

    @ManyToOne
    private ServiceProvider assignedProvider;

    private LocalDateTime createdTime;

    @Enumerated(EnumType.STRING)
    private HelpType helpType;

    private String problem;
}
