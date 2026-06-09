package com.banglagym.gym.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "trainer_attendance")
public class TrainerAttendance {

    @Id
    private String id;

    @JsonIgnore
    @Column(nullable = false)
    private Long gymId;

    @Column(nullable = false)
    private String trainerId;

    private String date;          // "yyyy-MM-dd"

    @Enumerated(EnumType.STRING)
    private AttendanceStatus status;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Long getGymId() { return gymId; }
    public void setGymId(Long gymId) { this.gymId = gymId; }

    public String getTrainerId() { return trainerId; }
    public void setTrainerId(String trainerId) { this.trainerId = trainerId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public AttendanceStatus getStatus() { return status; }
    public void setStatus(AttendanceStatus status) { this.status = status; }
}
