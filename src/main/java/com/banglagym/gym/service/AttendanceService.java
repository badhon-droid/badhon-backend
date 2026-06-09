package com.banglagym.gym.service;

import com.banglagym.gym.model.TrainerAttendance;
import com.banglagym.gym.repository.AttendanceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    public List<TrainerAttendance> list(Long gymId, String trainerId) {
        return attendanceRepository.findByGymIdAndTrainerIdOrderByDateDesc(gymId, trainerId);
    }

    @Transactional
    public TrainerAttendance mark(Long gymId, TrainerAttendance incoming) {
        if (incoming.getTrainerId() == null || incoming.getTrainerId().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "trainerId is required.");
        }
        if (incoming.getStatus() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "status is required (Present/Absent/Leave).");
        }
        String date = (incoming.getDate() == null || incoming.getDate().isBlank())
                ? LocalDate.now().toString() : incoming.getDate();

        // One record per trainer per day: remove any existing first.
        attendanceRepository.deleteByGymIdAndTrainerIdAndDate(gymId, incoming.getTrainerId(), date);

        incoming.setId(UUID.randomUUID().toString());
        incoming.setGymId(gymId);
        incoming.setDate(date);
        return attendanceRepository.save(incoming);
    }
}
