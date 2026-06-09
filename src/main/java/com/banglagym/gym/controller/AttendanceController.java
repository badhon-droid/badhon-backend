package com.banglagym.gym.controller;

import com.banglagym.gym.model.TrainerAttendance;
import com.banglagym.gym.security.AuthUser;
import com.banglagym.gym.service.AttendanceService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @GetMapping("/trainers/{id}/attendance")
    public List<TrainerAttendance> list(@AuthenticationPrincipal AuthUser user, @PathVariable String id) {
        return attendanceService.list(user.gymId(), id);
    }

    @PostMapping("/attendance")
    public TrainerAttendance mark(@AuthenticationPrincipal AuthUser user, @RequestBody TrainerAttendance record) {
        return attendanceService.mark(user.gymId(), record);
    }
}
