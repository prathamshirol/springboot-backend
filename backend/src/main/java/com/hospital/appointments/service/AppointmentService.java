package com.hospital.appointments.service;

import com.hospital.appointments.dto.AppointmentRequestDTO;
import com.hospital.appointments.dto.AppointmentUpdateDTO;
import com.hospital.appointments.dto.ApiResponseDTO;

public interface AppointmentService {
    ApiResponseDTO bookAppointment(AppointmentRequestDTO request);
    ApiResponseDTO getAppointmentById(Long id);
    ApiResponseDTO getAppointmentsByPatientId(String patientId); // changed to String
    ApiResponseDTO deleteAppointment(Long id);
    ApiResponseDTO getAllAppointments();
    ApiResponseDTO cancelAppointment(Long id);
}
