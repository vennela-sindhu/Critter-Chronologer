package com.udacity.jdnd.course3.critter.entity;


import com.udacity.jdnd.course3.critter.schedule.ScheduleDTO;
import com.udacity.jdnd.course3.critter.user.EmployeeSkill;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.ElementCollection;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;
import java.util.HashSet;

@Entity
@Table
@Data
public class Schedule {

    @Id
    @GeneratedValue
    private long id;
    @ElementCollection
    private List<Long> employeeIds = new ArrayList<>();

    @ElementCollection
    private List<Long> petIds = new ArrayList<>();

    private LocalDate date;
    @ElementCollection
    private Set<EmployeeSkill> activities = new HashSet<>();

    public Schedule() {}

    public Schedule(ScheduleDTO incomingScheduleDTO) {
        if (incomingScheduleDTO != null) {
            populateFromDTO(incomingScheduleDTO);
        }
    }

    public List<Long> getPetIds() {
        return petIds == null ? new ArrayList<>() : new ArrayList<>(petIds);
    }

    public List<Long> getEmployeeIds() {
        return employeeIds == null ? new ArrayList<>() : new ArrayList<>(employeeIds);
    }

    public ScheduleDTO buildScheduleDTO() {
        return assembleDTO();
    }

    private void populateFromDTO(ScheduleDTO incomingScheduleDTO) {
        this.id = incomingScheduleDTO.getId();
        List<Long> tempEmployeeIds = incomingScheduleDTO.getEmployeeIds();
        this.employeeIds = (tempEmployeeIds != null) ? new ArrayList<>(tempEmployeeIds) : new ArrayList<>();

        List<Long> tempPetIds = incomingScheduleDTO.getPetIds();
        this.petIds = (tempPetIds != null) ? new ArrayList<>(tempPetIds) : new ArrayList<>();

        this.date = incomingScheduleDTO.getDate();

        Set<EmployeeSkill> tempActivities = incomingScheduleDTO.getActivities();
        this.activities = (tempActivities != null) ? new HashSet<>(tempActivities) : new HashSet<>();
    }

    private ScheduleDTO assembleDTO() {
        ScheduleDTO dto = new ScheduleDTO();
        dto.setId(this.id);
        dto.setEmployeeIds(this.employeeIds == null ? new ArrayList<>() : new ArrayList<>(this.employeeIds));
        dto.setPetIds(this.petIds == null ? new ArrayList<>() : new ArrayList<>(this.petIds));
        dto.setDate(this.date);
        dto.setActivities(this.activities == null ? new HashSet<>() : new HashSet<>(this.activities));
        return dto;
    }
}
