package com.hospital.appointments.service.impl;

import com.hospital.appointments.dto.TimeSlotRequestDTO;
import com.hospital.appointments.dto.ApiResponseDTO;
import com.hospital.appointments.exception.ResourceNotFoundException;
import com.hospital.appointments.model.TimeSlot;
import com.hospital.appointments.repository.TimeSlotRepository;
import com.hospital.appointments.service.TimeSlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class TimeSlotServiceImpl implements TimeSlotService {

    private static final Logger logger = LoggerFactory.getLogger(TimeSlotServiceImpl.class);

    @Autowired
    private TimeSlotRepository timeSlotRepository;

    @Override
    public void generateTimeSlots(TimeSlotRequestDTO request) {
        logger.info("Generating time slots for doctorId={} on date={}", request.getDoctorId(), request.getDate());

        LocalTime start = LocalTime.of(9, 0);
        LocalTime end = LocalTime.of(17, 0);
        int count = 0;

        while (start.isBefore(end)) {
            LocalTime next = start.plusMinutes(30);
            TimeSlot slot = new TimeSlot(
                    request.getDoctorId(),
                    request.getDate(),
                    start,
                    next
            );
            timeSlotRepository.save(slot);
            logger.debug("Time slot created: {} - {}", start, next);
            start = next;
            count++;
        }

        logger.info("Total {} time slots generated for doctorId={} on date={}", count, request.getDoctorId(), request.getDate());
    }

    @Override
    public ApiResponseDTO getTimeSlotsByDoctorId(String doctorId) { // changed to String
        logger.info("Fetching time slots for doctorId={}", doctorId);
        List<TimeSlot> slots = timeSlotRepository.findByDoctorId(doctorId);
        if (slots.isEmpty()) {
            logger.warn("No time slots found for doctorId={}", doctorId);
            throw new ResourceNotFoundException("No time slots found for doctor ID: " + doctorId);
        }
        logger.info("Found {} time slots for doctorId={}", slots.size(), doctorId);
        return new ApiResponseDTO(true, "Time slots fetched", slots);
    }

    @Override
    public ApiResponseDTO getTimeSlotsByDoctorIdAndDate(String doctorId, String date) { // doctorId now String
        LocalDate localDate = LocalDate.parse(date);
        logger.info("Fetching time slots for doctorId={} on date={}", doctorId, localDate);

        List<TimeSlot> slots = timeSlotRepository.findByDoctorIdAndSlotDate(doctorId, localDate);
        if (slots.isEmpty()) {
            logger.warn("No time slots found for doctorId={} on date={}", doctorId, localDate);
            throw new ResourceNotFoundException(
                    "No time slots found for doctor ID: " + doctorId + " on date: " + localDate
            );
        }
        logger.info("Found {} time slots for doctorId={} on date={}", slots.size(), doctorId, localDate);
        return new ApiResponseDTO(true, "Time slots fetched", slots);
    }
}
