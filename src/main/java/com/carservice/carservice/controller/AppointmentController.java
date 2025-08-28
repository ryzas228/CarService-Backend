package com.carservice.carservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carservice.carservice.dto.AppointmentDto;
import com.carservice.carservice.model.AppointmentEntity;
import com.carservice.carservice.repo.AppointmentRepo;
import com.carservice.carservice.service.AppointmentService;



@RestController
@RequestMapping("appointments")
@CrossOrigin(origins = "http://localhost:4200")
public class AppointmentController {

    private final AppointmentRepo appointmentRepo;
    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService, AppointmentRepo appointmentRepo) {
        this.appointmentService = appointmentService;
        this.appointmentRepo = appointmentRepo;
    }

    @GetMapping
    public List<AppointmentEntity> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    @GetMapping("{id}")
    public AppointmentEntity getAppointmentById(@PathVariable Long id) {
        return appointmentService.getAppointmentById(id);
    }

    @PutMapping("/{id}")
    public AppointmentEntity updateAppointmentById(@PathVariable Long id, @RequestBody AppointmentDto appointment) {
        return appointmentService.updateAppointmentsEntityById(id, appointment);
    }

    @PostMapping("/add-appointment")
    public String addAppointment(@RequestBody AppointmentDto appointmentDto) {
        appointmentService.addAppointmentEntity(appointmentDto);
        return "Appointment saved successfully!";
    }
    
}
