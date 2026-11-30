package com.busycoder.loans.exceptions;

import com.busycoder.loans.dto.InfoDto;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
