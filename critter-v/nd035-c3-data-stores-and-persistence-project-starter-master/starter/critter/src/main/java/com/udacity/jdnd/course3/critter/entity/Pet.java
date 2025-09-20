package com.udacity.jdnd.course3.critter.entity;


import com.udacity.jdnd.course3.critter.pet.PetDTO;
import com.udacity.jdnd.course3.critter.pet.PetType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table
@Data
public class Pet {

    @Id
    @GeneratedValue
    private long id;
    private PetType type;
    private String name;
    private long ownerId;
    private LocalDate birthDate;
    private String notes;

    public Pet() {}

    public Pet(PetDTO incomingPetDTO) {
        if (incomingPetDTO != null) {
            assignFromDTO(incomingPetDTO);
        }
    }

    public PetDTO buildPetDTO() {
        return preparePetDTO();
    }

    public long getOwnerId() {
        return this.ownerId;
    }

    public long getId() {
        return this.id;
    }

    private void assignFromDTO(PetDTO incomingPetDTO) {
        this.id = incomingPetDTO.getId();
        this.name = incomingPetDTO.getName();
        this.ownerId = incomingPetDTO.getOwnerId();
        this.notes = incomingPetDTO.getNotes();
        this.birthDate = incomingPetDTO.getBirthDate();
    }

    private PetDTO preparePetDTO() {
        PetDTO petSnapshot = new PetDTO();
        petSnapshot.setId(id);
        petSnapshot.setName(name);
        petSnapshot.setOwnerId(ownerId);
        petSnapshot.setNotes(notes);
        petSnapshot.setBirthDate(birthDate);
        return petSnapshot;
    }
}
