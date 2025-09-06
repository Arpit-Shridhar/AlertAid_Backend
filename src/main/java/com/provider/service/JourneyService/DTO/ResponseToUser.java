package com.provider.service.JourneyService.DTO;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class ResponseToUser {

    private ProviderResponse providerResponse;

    private LocalDateTime createdTime;
}

