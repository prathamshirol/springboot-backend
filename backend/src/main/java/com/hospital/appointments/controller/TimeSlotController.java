package com.hospital.appointments.controller;

import com.hospital.appointments.dto.TimeSlotRequestDTO;
import com.hospital.appointments.dto.ApiResponseDTO;
import com.hospital.appointments.service.TimeSlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;

@CrossOrigin(origins = "http://localhost:4200") // allow Angular frontend
@RestController
@RequestMapping("api/appointments/timeslots")
public class TimeSlotController {

    private static final Logger logger = LoggerFactory.getLogger(TimeSlotController.class);

    @Autowired
    private TimeSlotService timeSlotService;

    @PostMapping("/generate")
    public String generateTimeSlots(@RequestBody TimeSlotRequestDTO request) {
        logger.info("Generating time slots for doctorId: {} on date: {}", request.getDoctorId(), request.getDate());
        timeSlotService.generateTimeSlots(request);
        return "Time slots generated for doctor " + request.getDoctorId() + " on date " + request.getDate();
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<ApiResponseDTO> getTimeSlotsByDoctorIdAndDate(
            @PathVariable String doctorId,
            @RequestParam String date) {
        logger.info("Fetching time slots for doctorId: {} on date: {}", doctorId, date);
        ApiResponseDTO response = timeSlotService.getTimeSlotsByDoctorIdAndDate(doctorId, date);
        return ResponseEntity.ok(response);
    }
}
