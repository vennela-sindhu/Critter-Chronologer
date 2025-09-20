package com.udacity.jdnd.course3.critter.service;


import com.udacity.jdnd.course3.critter.entity.Schedule;
import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.ScheduleRepository;
import com.udacity.jdnd.course3.critter.schedule.ScheduleDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


@Service
@Transactional
public class ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepo;

    @Autowired
    private CustomerRepository customerRepo;

    public ScheduleDTO save(ScheduleDTO scheduleDTO) {
        Schedule schedule = new Schedule(scheduleDTO);
        scheduleRepo.save(schedule);
        return schedule.buildScheduleDTO();
    }

    public List<ScheduleDTO> getAllSchedules() {
        return scheduleRepo.findAll().stream()
                .map(Schedule::buildScheduleDTO)
                .collect(Collectors.toList());
    }

    public List<ScheduleDTO> getScheduleByPetId(long petId) {
        return scheduleRepo.findAll().stream()
                .filter(schedule -> schedule.getPetIds().contains(petId))
                .map(Schedule::buildScheduleDTO)
                .collect(Collectors.toList());
    }

    public List<ScheduleDTO> getEmployeeSchedules(long employeeId) {
        return scheduleRepo.findAll().stream()
                .filter(schedule -> schedule.getEmployeeIds().contains(employeeId))
                .map(Schedule::buildScheduleDTO)
                .collect(Collectors.toList());
    }

    public List<ScheduleDTO> getScheduleByCustomerId(long customerId) {
        return customerRepo.findById(customerId)
                .map(customer -> customer.getPetIds().stream()
                        .flatMap(petId -> getScheduleByPetId(petId).stream())
                        .collect(Collectors.toList()))
                .orElse(Collections.emptyList());
    }
}