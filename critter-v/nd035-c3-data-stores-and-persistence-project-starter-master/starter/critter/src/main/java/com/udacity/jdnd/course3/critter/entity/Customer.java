package com.udacity.jdnd.course3.critter.entity;


import com.udacity.jdnd.course3.critter.user.CustomerDTO;
import jakarta.persistence.*;

import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.util.ArrayList;

@Entity
@Table
@Data
public class Customer {

    @Id
    @GeneratedValue
    private long id;
    private String name;
    private String phoneNumber;
    private String notes;
    private List<Long> petIds = new ArrayList<>();

    public Customer () {}

    public Customer(CustomerDTO importedCustomerDTO) {
        if (importedCustomerDTO != null) {
            copyBasicDetails(importedCustomerDTO);
            initializePetIds(importedCustomerDTO.getPetIds());
        }
    }

    public CustomerDTO assembleDTO() {
        CustomerDTO assembledCustomerDTO = new CustomerDTO();
        transferFields(assembledCustomerDTO);
        return assembledCustomerDTO;
    }

    public List<Long> getPetIds() {
        if (petIds == null || petIds.isEmpty()) {
            return new ArrayList<>();
        }
        List<Long> copiedPetIds = new ArrayList<>();
        for (Long petId : petIds) {
            copiedPetIds.add(petId);
        }
        return copiedPetIds;
    }

    public void addPetId(long petId) {
        if (petIds == null) {
            petIds = new ArrayList<>();
        }
        if (!petIds.contains(petId)) {
            petIds.add(petId);
        }
    }

    private void copyBasicDetails(CustomerDTO importedCustomerDTO) {
        this.id = importedCustomerDTO.getId();
        this.name = importedCustomerDTO.getName();
        this.phoneNumber = importedCustomerDTO.getPhoneNumber();
        this.notes = importedCustomerDTO.getNotes();
    }

    private void initializePetIds(List<Long> incomingPetIds) {
        if (incomingPetIds != null && !incomingPetIds.isEmpty()) {
            this.petIds = new ArrayList<>();
            for (Long petId : incomingPetIds) {
                this.petIds.add(petId);
            }
        } else {
            this.petIds = new ArrayList<>();
        }
    }

    private void transferFields(CustomerDTO targetDTO) {
        targetDTO.setId(this.id);
        targetDTO.setName(this.name);
        targetDTO.setPhoneNumber(this.phoneNumber);
        targetDTO.setNotes(this.notes);
        if (this.petIds != null) {
            targetDTO.setPetIds(new ArrayList<>(this.petIds));
        } else {
            targetDTO.setPetIds(new ArrayList<>());
        }
    }
}
