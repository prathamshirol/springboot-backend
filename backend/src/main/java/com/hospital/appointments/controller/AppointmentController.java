package com.hospital.appointments.controller;

import com.hospital.appointments.dto.AppointmentRequestDTO;
import com.hospital.appointments.dto.AppointmentUpdateDTO;
import com.hospital.appointments.service.AppointmentService;
import com.hospital.appointments.dto.ApiResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentController.class);

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public ApiResponseDTO bookAppointment(@RequestBody AppointmentRequestDTO request) {
        logger.info("Booking appointment for patientId: {}", request.getPatientId());
        return appointmentService.bookAppointment(request);
    }

    @GetMapping("/{id}")
    public ApiResponseDTO getAppointmentById(@PathVariable Long id) {
        logger.info("Fetching appointment by ID: {}", id);
        return appointmentService.getAppointmentById(id);
    }

    @GetMapping
    public ApiResponseDTO getAllAppointments() {
        logger.info("Fetching all appointments");
        return appointmentService.getAllAppointments();
    }

    @GetMapping("/patient/{patientId}")
    public ApiResponseDTO getAppointmentsByPatientId(@PathVariable String patientId) {
        logger.info("Fetching appointments for patientId: {}", patientId);
        return appointmentService.getAppointmentsByPatientId(patientId);
    }

    @DeleteMapping("/{id}")
    public ApiResponseDTO deleteAppointment(@PathVariable Long id) {
        logger.info("Deleting appointment with ID: {}", id);
        return appointmentService.deleteAppointment(id);
    }

    @PutMapping("/cancel/{id}")
    public ApiResponseDTO cancelAppointment(@PathVariable Long id) {
        logger.info("Cancelling appointment with ID: {}", id);
        return appointmentService.cancelAppointment(id);
    }
}
