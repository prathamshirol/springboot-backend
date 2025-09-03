package com.hospital.appointments.repository;

import com.hospital.appointments.model.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {

    Optional<TimeSlot> findByDoctorIdAndSlotDateAndStartTimeLessThanEqualAndEndTimeGreaterThanAndIsBookedFalse(
            String doctorId, LocalDate date, LocalTime time1, LocalTime time2);

    List<TimeSlot> findByDoctorId(String doctorId);

    List<TimeSlot> findByDoctorIdAndSlotDate(String doctorId, LocalDate slotDate);
}
