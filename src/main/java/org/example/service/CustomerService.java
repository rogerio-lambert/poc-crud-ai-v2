package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.CustomerRequestDTO;
import org.example.dto.CustomerResponseDTO;
import org.example.exception.EmailAlreadyExistsException;
import org.example.model.Customer;
import org.example.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    /**
     * Creates a new customer.
     *
     * @param requestDTO the customer data
     * @return the created customer
     * @throws EmailAlreadyExistsException if a customer with the same email already exists
     */
    @Transactional
    public CustomerResponseDTO createCustomer(CustomerRequestDTO requestDTO) {
        // Check if email already exists
        if (customerRepository.existsByEmail(requestDTO.getEmail())) {
            throw new EmailAlreadyExistsException(requestDTO.getEmail());
        }

        // Convert DTO to entity
        Customer customer = convertToEntity(requestDTO);

        // Save customer
        Customer savedCustomer = customerRepository.save(customer);

        // Convert entity to response DTO
        return convertToResponseDTO(savedCustomer);
    }

    /**
     * Converts a CustomerRequestDTO to a Customer entity.
     *
     * @param requestDTO the DTO to convert
     * @return the converted entity
     */
    private Customer convertToEntity(CustomerRequestDTO requestDTO) {
        return Customer.builder()
                .name(requestDTO.getName())
                .address(requestDTO.getAddress())
                .phone(requestDTO.getPhone())
                .email(requestDTO.getEmail())
                .active(true)
                .build();
    }

    /**
     * Converts a Customer entity to a CustomerResponseDTO.
     *
     * @param customer the entity to convert
     * @return the converted DTO
     */
    private CustomerResponseDTO convertToResponseDTO(Customer customer) {
        return CustomerResponseDTO.builder()
                .id(customer.getId())
                .name(customer.getName())
                .address(customer.getAddress())
                .phone(customer.getPhone())
                .email(customer.getEmail())
                .creationDate(customer.getCreationDate())
                .updateDate(customer.getUpdateDate())
                .active(customer.getActive())
                .build();
    }
}