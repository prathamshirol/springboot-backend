package com.hospital.appointments.service;

import com.hospital.appointments.dto.TimeSlotRequestDTO;
import com.hospital.appointments.dto.ApiResponseDTO;

public interface TimeSlotService {
    void generateTimeSlots(TimeSlotRequestDTO request);
    ApiResponseDTO getTimeSlotsByDoctorId(String doctorId);
    ApiResponseDTO getTimeSlotsByDoctorIdAndDate(String doctorId, String date); // new method
}
