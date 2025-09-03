package com.hospital.appointments.service.impl;

import com.hospital.appointments.dto.AppointmentRequestDTO;
import com.hospital.appointments.dto.ApiResponseDTO;
import com.hospital.appointments.exception.ResourceNotFoundException;
import com.hospital.appointments.exception.SlotUnavailableException;
import com.hospital.appointments.model.Appointment;
import com.hospital.appointments.model.TimeSlot;
import com.hospital.appointments.repository.AppointmentRepository;
import com.hospital.appointments.repository.TimeSlotRepository;
import com.hospital.appointments.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentServiceImpl.class);

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private TimeSlotRepository timeSlotRepository;

    @Override
    public ApiResponseDTO bookAppointment(AppointmentRequestDTO request) {
        logger.info("Attempting to book appointment for patientId={}, doctorId={}, date={}, time={}",
                request.getPatientId(), request.getDoctorId(), request.getAppointmentDate(), request.getAppointmentTime());

        Optional<TimeSlot> slot = timeSlotRepository
                .findByDoctorIdAndSlotDateAndStartTimeLessThanEqualAndEndTimeGreaterThanAndIsBookedFalse(
                        request.getDoctorId(),
                        request.getAppointmentDate(),
                        request.getAppointmentTime(),
                        request.getAppointmentTime()
                );

        if (slot.isEmpty()) {
            logger.warn("No available time slot for doctorId={}, date={}, time={}",
                    request.getDoctorId(), request.getAppointmentDate(), request.getAppointmentTime());
            throw new SlotUnavailableException("Selected time slot is not available");
        }

        TimeSlot availableSlot = slot.get();
        availableSlot.setBooked(true);
        timeSlotRepository.save(availableSlot);
        logger.info("Time slot marked as booked for doctorId={} at {}", request.getDoctorId(), request.getAppointmentTime());

        Appointment appointment = new Appointment(
                request.getPatientId(),
                request.getDoctorId(),
                request.getAppointmentDate(),
                request.getAppointmentTime()
        );

        Appointment saved = appointmentRepository.save(appointment);

        return new ApiResponseDTO(true, "Appointment booked successfully", saved);
    }

    @Override
    public ApiResponseDTO getAllAppointments() {
        logger.info("Fetching all appointments");
        var appointments = appointmentRepository.findAll();
        if (appointments.isEmpty()) {
            logger.warn("No appointments found");
            throw new ResourceNotFoundException("No appointments found");
        }
        logger.info("Found {} appointments", appointments.size());
        return new ApiResponseDTO(true, "Appointments fetched successfully", appointments);
    }

    @Override
    public ApiResponseDTO getAppointmentById(Long id) {
        logger.info("Fetching appointment by id={}", id);
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found for ID: " + id));
        logger.info("Appointment found with id={}", id);
        return new ApiResponseDTO(true, "Appointment found", appointment);
    }

    @Override
    public ApiResponseDTO getAppointmentsByPatientId(String patientId) { // changed to String
        logger.info("Fetching appointments for patientId={}", patientId);
        var appointments = appointmentRepository.findByPatientId(patientId);
        if (appointments.isEmpty()) {
            logger.warn("No appointments found for patientId={}", patientId);
            throw new ResourceNotFoundException("No appointments found for patient ID: " + patientId);
        }
        logger.info("Found {} appointments for patientId={}", appointments.size(), patientId);
        return new ApiResponseDTO(true, "Appointments fetched", appointments);
    }

    @Override
    public ApiResponseDTO deleteAppointment(Long id) {
        logger.info("Deleting appointment with id={}", id);
        if (!appointmentRepository.existsById(id)) {
            logger.warn("Attempted to delete non-existing appointment id={}", id);
            throw new ResourceNotFoundException("Appointment ID not found");
        }
        appointmentRepository.deleteById(id);
        logger.info("Appointment deleted successfully with id={}", id);
        return new ApiResponseDTO(true, "Appointment deleted", null);
    }

    @Override
    public ApiResponseDTO cancelAppointment(Long id) {
        logger.info("Cancelling appointment with id={}", id);
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment ID not found"));

        appointment.setStatus("Cancelled");
        appointmentRepository.save(appointment);
        logger.info("Appointment cancelled with id={}", id);
        return new ApiResponseDTO(true, "Appointment cancelled", appointment);
    }
}
