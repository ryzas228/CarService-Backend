package com.carservice.carservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.carservice.carservice.model.AppointmentEntity;

@Repository
public interface AppointmentRepo extends JpaRepository<AppointmentEntity, Long> {

}
