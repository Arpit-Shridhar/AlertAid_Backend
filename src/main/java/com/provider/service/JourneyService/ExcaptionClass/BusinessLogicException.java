package com.provider.service.JourneyService.ExcaptionClass;

public class BusinessLogicException extends RuntimeException {
    public BusinessLogicException(String message) {
        super(message);
    }
}