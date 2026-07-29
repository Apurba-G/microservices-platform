package com.example.employee.controller;

import com.example.employee.dto.request.EmployeeRequest;
import com.example.employee.dto.response.EmployeeResponse;
import com.example.employee.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@ActiveProfiles("test")
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private EmployeeService employeeService;

    private EmployeeResponse sampleResponse;
    private EmployeeRequest sampleRequest;

    @BeforeEach
    void setUp() {
        sampleResponse = EmployeeResponse.builder()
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
    void testCreateEmployeeEndpoint() throws Exception {
        when(employeeService.createEmployee(any(EmployeeRequest.class))).thenReturn(sampleResponse);

        mockMvc.perform(post("/api/v1/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.firstName").value("Sarah"));
    }

    @Test
    void testGetAllEmployeesEndpoint() throws Exception {
        when(employeeService.getAllEmployees()).thenReturn(List.of(sampleResponse));

        mockMvc.perform(get("/api/v1/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].id").value(1));
    }

    @Test
    void testGetEmployeeByIdEndpoint() throws Exception {
        when(employeeService.getEmployeeById(1L)).thenReturn(sampleResponse);

        mockMvc.perform(get("/api/v1/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.email").value("sarah.connor@example.com"));
    }
}
