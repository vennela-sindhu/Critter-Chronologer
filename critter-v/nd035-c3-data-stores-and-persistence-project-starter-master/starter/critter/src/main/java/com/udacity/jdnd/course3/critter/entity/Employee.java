package com.udacity.jdnd.course3.critter.entity;

import com.udacity.jdnd.course3.critter.user.EmployeeDTO;
import com.udacity.jdnd.course3.critter.user.EmployeeSkill;
import jakarta.persistence.*;
import lombok.Data;
import java.time.DayOfWeek;
import java.util.HashSet;
import java.util.Set;


@Entity
@Table
@Data
public class Employee {

    @Id
    @GeneratedValue
    private long id;
    private String name;
    @ElementCollection
    private Set<EmployeeSkill> skills = new HashSet<>();
    @ElementCollection(targetClass = DayOfWeek.class)
    @Enumerated(EnumType.STRING)
    @CollectionTable(name = "employee_days_available", joinColumns = @JoinColumn(name = "employee_id"))
    @Column(name = "day_available"  ,nullable = false)


    private Set<DayOfWeek> daysAvailable ;

    public Employee() {}

    public Employee(EmployeeDTO importedEmployeeDTO) {
        if (importedEmployeeDTO != null) {
            loadFromDTO(importedEmployeeDTO);
        }
    }

    public EmployeeDTO assembleDTO() {
        EmployeeDTO builtEmployeeDTO = new EmployeeDTO();
        copyAttributes(builtEmployeeDTO);
        return builtEmployeeDTO;
    }

    public void setDaysAvailable(Set<DayOfWeek> daysAvailable) {
        if (daysAvailable != null) {
            this.daysAvailable = new HashSet<>(daysAvailable);
        } else {
            this.daysAvailable = null;  // Set to null instead of an empty set
        }
    }


    public Set<EmployeeSkill> getSkills() {
        return skills == null ? new HashSet<>() : new HashSet<>(skills);
    }
    public Set<DayOfWeek> getDaysAvailable() {
        return daysAvailable ;
    }


    private void loadFromDTO(EmployeeDTO importedEmployeeDTO) {
        this.id = importedEmployeeDTO.getId();
        this.name = importedEmployeeDTO.getName();
        Set<EmployeeSkill> incomingSkills = importedEmployeeDTO.getSkills();
        if (incomingSkills != null) {
            this.skills = new HashSet<>(incomingSkills);
        } else {
            this.skills = new HashSet<>();
        }

        Set<DayOfWeek> incomingDays = importedEmployeeDTO.getDaysAvailable();
        if (incomingDays != null) {
            this.daysAvailable = new HashSet<>(incomingDays);
        } else {
            this.daysAvailable = new HashSet<>();
        }
    }

    private void copyAttributes(EmployeeDTO targetEmployeeDTO) {
        targetEmployeeDTO.setId(this.id);
        targetEmployeeDTO.setName(this.name);
        targetEmployeeDTO.setSkills(this.skills != null ? new HashSet<>(this.skills) : new HashSet<>());
        targetEmployeeDTO.setDaysAvailable(this.daysAvailable );
    }

}
