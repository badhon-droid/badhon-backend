package com.banglagym.gym.repository;

import com.banglagym.gym.model.TrainerAttendance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<TrainerAttendance, String> {
    List<TrainerAttendance> findByGymIdAndTrainerIdOrderByDateDesc(Long gymId, String trainerId);
    void deleteByGymIdAndTrainerIdAndDate(Long gymId, String trainerId, String date);
}
