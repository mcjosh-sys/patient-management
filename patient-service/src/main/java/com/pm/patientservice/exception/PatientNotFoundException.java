package com.pm.patientservice.exception;

import java.util.UUID;

public class PatientNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public PatientNotFoundException(String message, UUID id) {
        super(message + " " + id.toString());
    }

    public PatientNotFoundException(String message) {
        super(message);
    }
}
