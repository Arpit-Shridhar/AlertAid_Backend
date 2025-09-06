package com.provider.service.JourneyService.DTO;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiErrorResponse {

        private int status;
        private String error;
        private String message;
        private String path;
        private LocalDateTime timestamp;
}
