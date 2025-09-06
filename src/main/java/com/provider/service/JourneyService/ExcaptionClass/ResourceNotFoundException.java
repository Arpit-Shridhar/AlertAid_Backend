package com.provider.service.JourneyService.ExcaptionClass;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}