package org.example.unit.service;

import org.example.dto.CustomerRequestDTO;
import org.example.dto.CustomerResponseDTO;
import org.example.exception.EmailAlreadyExistsException;
import org.example.model.Customer;
import org.example.repository.CustomerRepository;
import org.example.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    private CustomerRequestDTO validRequestDTO;
    private Customer savedCustomer;

    @BeforeEach
    void setUp() {
        // Setup valid request DTO
        validRequestDTO = CustomerRequestDTO.builder()
                .name("John Doe")
                .address("123 Main St, City, State")
                .phone("(11) 98765-4321")
                .email("john.doe@example.com")
                .build();

        // Setup saved customer
        savedCustomer = Customer.builder()
                .id(1L)
                .name("John Doe")
                .address("123 Main St, City, State")
                .phone("(11) 98765-4321")
                .email("john.doe@example.com")
                .active(true)
                .build();
    }

    @Test
    void testCreateCustomerSuccess() {
        // Given
        when(customerRepository.existsByEmail(validRequestDTO.getEmail())).thenReturn(false);
        when(customerRepository.save(any(Customer.class))).thenReturn(savedCustomer);

        // When
        CustomerResponseDTO responseDTO = customerService.createCustomer(validRequestDTO);

        // Then
        assertNotNull(responseDTO);
        assertEquals(savedCustomer.getId(), responseDTO.getId());
        assertEquals(savedCustomer.getName(), responseDTO.getName());
        assertEquals(savedCustomer.getEmail(), responseDTO.getEmail());
        assertEquals(savedCustomer.getAddress(), responseDTO.getAddress());
        assertEquals(savedCustomer.getPhone(), responseDTO.getPhone());
        assertEquals(savedCustomer.getActive(), responseDTO.getActive());

        verify(customerRepository).existsByEmail(validRequestDTO.getEmail());
        verify(customerRepository).save(any(Customer.class));
    }

    @Test
    void testCreateCustomerWithExistingEmail() {
        // Given
        when(customerRepository.existsByEmail(validRequestDTO.getEmail())).thenReturn(true);

        // When & Then
        assertThrows(EmailAlreadyExistsException.class, () -> {
            customerService.createCustomer(validRequestDTO);
        });

        verify(customerRepository).existsByEmail(validRequestDTO.getEmail());
        verify(customerRepository, never()).save(any(Customer.class));
    }

    @Test
    void testCustomerDtoToEntityMapping() {
        // Given
        when(customerRepository.existsByEmail(validRequestDTO.getEmail())).thenReturn(false);
        when(customerRepository.save(any(Customer.class))).thenAnswer(invocation -> {
            Customer customer = invocation.getArgument(0);
            // Simulate ID generation
            customer.setId(1L);
            return customer;
        });

        // When
        customerService.createCustomer(validRequestDTO);

        // Then
        verify(customerRepository).save(argThat(customer -> {
            assertEquals(validRequestDTO.getName(), customer.getName());
            assertEquals(validRequestDTO.getAddress(), customer.getAddress());
            assertEquals(validRequestDTO.getPhone(), customer.getPhone());
            assertEquals(validRequestDTO.getEmail(), customer.getEmail());
            assertTrue(customer.getActive());
            return true;
        }));
    }
}