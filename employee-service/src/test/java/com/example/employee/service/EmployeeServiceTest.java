package com.example.employee.service;

import com.example.employee.dto.request.EmployeeRequest;
import com.example.employee.dto.response.EmployeeResponse;
import com.example.employee.entity.Employee;
import com.example.employee.exception.ResourceNotFoundException;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.service.impl.EmployeeServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private Employee sampleEmployee;
    private EmployeeRequest sampleRequest;

    @BeforeEach
    void setUp() {
        sampleEmployee = Employee.builder()
                .id(1L)
                .firstName("Sarah")
                .lastName("Connor")
                .email("sarah.connor@example.com")
                .department("CARDIOLOGY")
                .position("Chief Cardiologist")
                .salary(BigDecimal.valueOf(125000))
                .hireDate(LocalDate.now())
                .active(true)
                .build();

        sampleRequest = EmployeeRequest.builder()
                .firstName("Sarah")
                .lastName("Connor")
                .email("sarah.connor@example.com")
                .department("CARDIOLOGY")
                .position("Chief Cardiologist")
                .salary(BigDecimal.valueOf(125000))
                .hireDate(LocalDate.now())
                .build();
    }

    @Test
    void testCreateEmployeeSuccess() {
        when(employeeRepository.existsByEmail("sarah.connor@example.com")).thenReturn(false);
        when(employeeRepository.save(any(Employee.class))).thenReturn(sampleEmployee);

        EmployeeResponse response = employeeService.createEmployee(sampleRequest);

        assertNotNull(response);
        assertEquals("Sarah", response.getFirstName());
        assertEquals("sarah.connor@example.com", response.getEmail());
    }

    @Test
    void testGetEmployeeByIdSuccess() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(sampleEmployee));

        EmployeeResponse response = employeeService.getEmployeeById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
    }

    @Test
    void testGetEmployeeByIdNotFoundThrowsException() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> employeeService.getEmployeeById(99L));
    }

    @Test
    void testGetAllEmployees() {
        when(employeeRepository.findAll()).thenReturn(List.of(sampleEmployee));

        List<EmployeeResponse> list = employeeService.getAllEmployees();

        assertNotNull(list);
        assertEquals(1, list.size());
    }
}
