package com.klef.fsad.exam.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "supplier_orders")
public class SupplierOrder {

    @Id
    @Column(name = "order_id", nullable = false)
    private Long id; // ID provided manually

    @Column(name = "supplier_name", nullable = false)
    private String name;

    @Column(name = "order_date")
    private LocalDate date;

    @Column(name = "status")
    private String status;

    public SupplierOrder() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}