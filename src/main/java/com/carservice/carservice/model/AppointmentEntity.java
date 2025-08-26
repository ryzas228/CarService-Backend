package com.carservice.carservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "appointment")
@Getter
@Setter
public class AppointmentEntity {
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;
    private String phoneNumber;
    private String make;
    private String model;
    private String date;
    private String note;
    private String state; 

    public AppointmentEntity(){}
    
    public AppointmentEntity(Long id, String phoneNumber, String make, String model, String date, String note,  String state) {
        this.date = date;
        this.id = id;
        this.make = make;
        this.model = model;
        this.note = note;
        this.phoneNumber = phoneNumber;
        this.state = state;
    }
}
