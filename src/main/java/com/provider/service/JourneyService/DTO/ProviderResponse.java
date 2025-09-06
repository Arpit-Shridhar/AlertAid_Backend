package com.provider.service.JourneyService.DTO;

import com.provider.service.JourneyService.constent.HelpRequestStatus;
import com.provider.service.JourneyService.constent.HelpType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ProviderResponse {

    private Long providerId;
    private String name;
    private Long mobileNo;
    private HelpType providerType;
    private String problem;
    private HelpRequestStatus status;
    private double latitude;
    private double longitude;
    private LocalDateTime invitedAt;

    @Override
    public String toString() {
        return "ProviderResponse{" +
                "providerId=" + providerId +
                ", name='" + name + '\'' +
                ", mobileNo=" + mobileNo +
                ", providerType=" + providerType +
                ", problem='" + problem + '\'' +
                ", status=" + status +
                ", invitedAt=" + invitedAt +
                '}';
    }
}
