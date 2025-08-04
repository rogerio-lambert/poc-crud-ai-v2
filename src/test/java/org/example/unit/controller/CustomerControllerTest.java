package org.example.unit.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.dto.CustomerRequestDTO;
import org.example.dto.CustomerResponseDTO;
import org.example.exception.EmailAlreadyExistsException;
import org.example.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(org.example.controller.CustomerController.class)
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CustomerService customerService;

    private CustomerRequestDTO validRequestDTO;
    private CustomerResponseDTO responseDTO;

    @BeforeEach
    void setUp() {
        // Setup valid request DTO
        validRequestDTO = CustomerRequestDTO.builder()
                .name("John Doe")
                .address("123 Main St, City, State")
                .phone("(11) 98765-4321")
                .email("john.doe@example.com")
                .build();

        // Setup response DTO
        responseDTO = CustomerResponseDTO.builder()
                .id(1L)
                .name("John Doe")
                .address("123 Main St, City, State")
                .phone("(11) 98765-4321")
                .email("john.doe@example.com")
                .creationDate(LocalDateTime.now())
                .active(true)
                .build();
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void testCreateCustomerSuccess() throws Exception {
        // Given
        when(customerService.createCustomer(any(CustomerRequestDTO.class))).thenReturn(responseDTO);

        // When & Then
        mockMvc.perform(post("/api/v1/customers")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validRequestDTO)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").value(responseDTO.getId()))
                .andExpect(jsonPath("$.name").value(responseDTO.getName()))
                .andExpect(jsonPath("$.email").value(responseDTO.getEmail()))
                .andExpect(jsonPath("$.address").value(responseDTO.getAddress()))
                .andExpect(jsonPath("$.phone").value(responseDTO.getPhone()))
                .andExpect(jsonPath("$.active").value(responseDTO.getActive()));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void testCreateCustomerWithInvalidData() throws Exception {
        // Given
        CustomerRequestDTO invalidRequestDTO = CustomerRequestDTO.builder()
                .name("Jo") // Too short
                .address("") // Empty
                .phone("1234-5678") // Invalid format
                .email("invalid-email") // Invalid format
                .build();

        // When & Then
        mockMvc.perform(post("/api/v1/customers")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequestDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void testCreateCustomerWithDuplicateEmail() throws Exception {
        // Given
        when(customerService.createCustomer(any(CustomerRequestDTO.class)))
                .thenThrow(new EmailAlreadyExistsException(validRequestDTO.getEmail()));

        // When & Then
        mockMvc.perform(post("/api/v1/customers")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validRequestDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation error"))
                .andExpect(jsonPath("$.details").value("Email already registered in the system: " + validRequestDTO.getEmail()));
    }

    @Test
    void testCreateCustomerUnauthorized() throws Exception {
        // When & Then
        mockMvc.perform(post("/api/v1/customers")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validRequestDTO)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "USER")
    void testCreateCustomerForbidden() throws Exception {
        // Given
        when(customerService.createCustomer(any(CustomerRequestDTO.class))).thenReturn(responseDTO);

        // When & Then
        mockMvc.perform(post("/api/v1/customers")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validRequestDTO)))
                .andExpect(status().isForbidden());
    }
}
