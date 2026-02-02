package com.clinic.util;

public class ActiveAppointmentException extends Exception {
    public String toString() {
        return "Patient has active appointments";
    }
}
