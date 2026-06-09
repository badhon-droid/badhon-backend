package com.banglagym.gym.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "trainers")
public class Trainer {

    @Id
    private String id;

    @JsonIgnore
    @Column(nullable = false)
    private Long gymId;

    @Column(nullable = false)
    private String fullName;

    private String phone;
    private String gender;
    private String address;
    private String specialization;
    private String joinDate;
    private long monthlySalary;   // whole taka
    private String status;        // "Active" / "Inactive"

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Long getGymId() { return gymId; }
    public void setGymId(Long gymId) { this.gymId = gymId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public String getJoinDate() { return joinDate; }
    public void setJoinDate(String joinDate) { this.joinDate = joinDate; }

    public long getMonthlySalary() { return monthlySalary; }
    public void setMonthlySalary(long monthlySalary) { this.monthlySalary = monthlySalary; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
