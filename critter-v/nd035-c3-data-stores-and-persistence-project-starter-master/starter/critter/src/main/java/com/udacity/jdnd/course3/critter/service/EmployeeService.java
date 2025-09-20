package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.repository.EmployeeRepository;
import com.udacity.jdnd.course3.critter.user.EmployeeDTO;
import com.udacity.jdnd.course3.critter.user.EmployeeRequestDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;



@Service
@Transactional
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;


    public EmployeeDTO save(EmployeeDTO employeeDTO) {
        Employee employee = new Employee(employeeDTO);
        employeeRepository.save(employee);
        return employee.assembleDTO();
    }

    public EmployeeDTO getEmployeeById(long employeeId) {
        return employeeRepository.findById(employeeId)
                .map(Employee::assembleDTO)
                .orElse(null);  // Simplified Optional handling
    }

    public void setAvailability(Set<DayOfWeek> availableDays, long employeeId) {
        employeeRepository.findById(employeeId)
                .ifPresent(employee -> {
                    employee.setDaysAvailable(availableDays);
                    employeeRepository.save(employee);
                });  // Cleaner Optional usage
    }


    // Alternative method that returns empty list (if needed elsewhere)
    public List<EmployeeDTO> findEmployeesForService(EmployeeRequestDTO requestDTO) {
        return employeeRepository.findAll().stream()
                .filter(employee -> employee.getDaysAvailable().contains(requestDTO.getDate().getDayOfWeek()))
                .filter(employee -> employee.getSkills().containsAll(requestDTO.getSkills()))
                .map(Employee::assembleDTO)
                .collect(Collectors.toList());
    }
    public List<EmployeeDTO> getEmployeesForService(EmployeeRequestDTO requestDTO) {
        List<EmployeeDTO> result = employeeRepository.findAll().stream()
                .filter(employee ->
                        employee.getDaysAvailable() != null &&
                                employee.getDaysAvailable().contains(requestDTO.getDate().getDayOfWeek()))
                .filter(employee ->
                        employee.getSkills() != null &&
                                employee.getSkills().containsAll(requestDTO.getSkills()))
                .map(Employee::assembleDTO)
                .collect(Collectors.toList());

        return result.isEmpty() ? null : result;
    }

}