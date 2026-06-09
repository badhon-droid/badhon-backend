package com.banglagym.gym.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

/**
 * Field names here become the JSON keys sent to the Android app, so they must
 * match the app's Member model exactly:
 * id, fullName, phone, gender, address, joinDate, status, currentPlanId, expiryDate.
 * gymId is internal (tenant scoping) and hidden from the JSON.
 */
@Entity
@Table(name = "members")
public class Member {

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
    private String joinDate;
    private String status;
    private String currentPlanId;
    private String expiryDate;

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

    public String getJoinDate() { return joinDate; }
    public void setJoinDate(String joinDate) { this.joinDate = joinDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCurrentPlanId() { return currentPlanId; }
    public void setCurrentPlanId(String currentPlanId) { this.currentPlanId = currentPlanId; }

    public String getExpiryDate() { return expiryDate; }
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }
}
