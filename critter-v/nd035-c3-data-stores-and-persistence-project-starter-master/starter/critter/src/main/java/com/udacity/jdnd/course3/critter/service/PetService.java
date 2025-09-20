package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.pet.PetDTO;
import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import com.udacity.jdnd.course3.critter.user.CustomerDTO;
import jakarta.transaction.Transactional;
import com.udacity.jdnd.course3.critter.entity.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PetService {

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private CustomerRepository customerRepository;
    public PetDTO save(PetDTO petDTO) {
        Pet newPet = new Pet(petDTO);
        Pet persistedPet = petRepository.save(newPet);

        customerRepository.findById(petDTO.getOwnerId())
                .ifPresent(owner -> {
                    owner.addPetId(persistedPet.getId());
                    customerRepository.save(owner);
                });

        return persistedPet.buildPetDTO();
    }

    public PetDTO getPetById(long petId) {
        return petRepository.findById(petId)
                .map(Pet::buildPetDTO)
                .orElse(null);
    }

    public List<PetDTO> getAllPets() {
        return petRepository.findAll()
                .stream()
                .map(Pet::buildPetDTO)
                .collect(Collectors.toList());
    }

    public List<PetDTO> getPetsByOwner(long ownerId) {
        return petRepository.findByOwnerId(ownerId)
                .stream()
                .map(Pet::buildPetDTO)
                .collect(Collectors.toList());
    }

    public CustomerDTO getOwnerByPet(long petId) {
        return petRepository.findById(petId)
                .flatMap(pet -> customerRepository.findById(pet.getOwnerId())
                        .map(Customer::assembleDTO))
                .orElse(null);
    }
}