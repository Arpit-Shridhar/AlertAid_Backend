package com.provider.service.JourneyService.ExcaptionClass;

public class InvalidRequestException extends RuntimeException {
    public InvalidRequestException(String message) {
        super(message);
    }
}
