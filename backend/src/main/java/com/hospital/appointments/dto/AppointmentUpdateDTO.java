package com.hospital.appointments.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentUpdateDTO {
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private String status;

    public AppointmentUpdateDTO() {}

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public LocalTime getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(LocalTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
