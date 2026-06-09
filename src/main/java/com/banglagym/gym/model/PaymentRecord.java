package com.banglagym.gym.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "payments")
public class PaymentRecord {

    @Id
    private String id;

    @JsonIgnore
    @Column(nullable = false)
    private Long gymId;

    @Column(nullable = false)
    private String memberId;

    private String memberName;
    private long amount;          // whole taka

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    private String date;          // "yyyy-MM-dd"
    private String planName;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Long getGymId() { return gymId; }
    public void setGymId(Long gymId) { this.gymId = gymId; }

    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }

    public String getMemberName() { return memberName; }
    public void setMemberName(String memberName) { this.memberName = memberName; }

    public long getAmount() { return amount; }
    public void setAmount(long amount) { this.amount = amount; }

    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }
}
