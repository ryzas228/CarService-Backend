package com.carservice.carservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.carservice.carservice.dto.AppointmentDto;
import com.carservice.carservice.model.AppointmentEntity;
import com.carservice.carservice.repo.AppointmentRepo;

import jakarta.persistence.EntityNotFoundException;

@Service
public class AppointmentService {
    private final AppointmentRepo appointmentRepo;

    public AppointmentService(AppointmentRepo appointmentRepo) {
        this.appointmentRepo = appointmentRepo;
    }

    public List<AppointmentEntity> getAllAppointments() {
        return this.appointmentRepo.findAll();
    }

    public AppointmentEntity getAppointmentById(Long id) {
        Optional<AppointmentEntity> optionalAppointmentEntity = this.appointmentRepo.findById(id);
        if (optionalAppointmentEntity.isPresent()) {
            return optionalAppointmentEntity.get();
        } 

        return null;
    }
    
    public AppointmentEntity updateAppointmentsEntityById(Long id, AppointmentDto appointment) {
        return appointmentRepo.findById(id)
        .map(existing -> {
            existing.setPhoneNumber(appointment.getPhoneNumber());
            existing.setMake(appointment.getMake());
            existing.setModel(appointment.getModel());
            existing.setDate(appointment.getDate());
            existing.setNote(appointment.getNote());
            existing.setState(appointment.getState());
        return appointmentRepo.save(existing);
        })
        .orElseThrow(() -> new EntityNotFoundException("Appointment not fount with id:" + id));
    }

    public void addAppointmentEntity(AppointmentDto appointment) {
        AppointmentEntity appointmentt = new AppointmentEntity();
        appointmentt.setPhoneNumber(appointment.getPhoneNumber());
        appointmentt.setMake(appointment.getMake());
        appointmentt.setModel(appointment.getModel());
        appointmentt.setNote(appointment.getNote());
        appointmentt.setDate(appointment.getDate());
        appointmentt.setState(appointment.getState());

        appointmentRepo.save(appointmentt);
    }
}
