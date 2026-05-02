package com.klef.fsad.exam.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "payment")
public class Payment {

    @Id
    @NotNull(message = "Payment ID must be provided manually and must not be null")
    @Column(name = "payment_id", nullable = false)
    private Integer paymentId;

    @NotBlank(message = "Name must not be empty")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "Date must not be null")
    @Column(nullable = false)
    private LocalDate date;

    @NotBlank(message = "Status must not be empty")
    @Column(nullable = false)
    private String status;

    @NotNull(message = "Amount must not be null")
    @Column(nullable = false)
    private Double amount;

    private String mode;

    public Payment() {
    }

    public Payment(Integer paymentId, String name, LocalDate date, String status, Double amount, String mode) {
        this.paymentId = paymentId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.amount = amount;
        this.mode = mode;
    }

    public Integer getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Integer paymentId) {
        this.paymentId = paymentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }
}
