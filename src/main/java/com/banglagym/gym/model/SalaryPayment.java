package com.banglagym.gym.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "salary_payments")
public class SalaryPayment {

    @Id
    private String id;

    @JsonIgnore
    @Column(nullable = false)
    private Long gymId;

    @Column(nullable = false)
    private String trainerId;

    private long amount;          // whole taka
    private String date;          // "yyyy-MM-dd" (date paid)
    private String forMonth;      // "yyyy-MM" (month it covers)
    private String note;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Long getGymId() { return gymId; }
    public void setGymId(Long gymId) { this.gymId = gymId; }

    public String getTrainerId() { return trainerId; }
    public void setTrainerId(String trainerId) { this.trainerId = trainerId; }

    public long getAmount() { return amount; }
    public void setAmount(long amount) { this.amount = amount; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getForMonth() { return forMonth; }
    public void setForMonth(String forMonth) { this.forMonth = forMonth; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}
