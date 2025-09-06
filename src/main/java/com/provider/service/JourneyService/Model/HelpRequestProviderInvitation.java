package com.provider.service.JourneyService.Model;

import com.provider.service.JourneyService.constent.InvitationStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class HelpRequestProviderInvitation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private HelpRequest helpRequest;

    @ManyToOne
    private ServiceProvider provider;

    @Enumerated(EnumType.STRING)
    private InvitationStatus invitationStatus; // PENDING, ACCEPTED, REJECTED, TIMEOUT

    private LocalDateTime createdTime;
    private LocalDateTime respondedAt;
    // getters/setters
}