package com.hospital.appointments.dto;

import java.time.LocalDate;

public class TimeSlotRequestDTO {
    private String doctorId;
    private LocalDate date;

    public TimeSlotRequestDTO() {}

    public TimeSlotRequestDTO(String doctorId, LocalDate date) {
        this.doctorId = doctorId;
        this.date = date;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
