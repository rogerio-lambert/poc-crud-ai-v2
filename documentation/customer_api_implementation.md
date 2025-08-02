# Task 1: Implementation of the "Create Customer" Functionality

## Task Description
Implement the functionality for registering new customers in the Customer-API system.

## Specific Requirements
1. **Main Functionality**: 
   - Allow the registration of a new customer with name, address, phone, and email.
   - Validate the uniqueness of the email in the system.
   - Return the created customer with its assigned ID.

2. **Required Validations**:
   - Name: required, between 3 and 100 characters
   - Address: required, maximum of 200 characters
   - Phone: required, national format with area code
   - Email: valid format and unique in the system

## Components to Be Developed

### 1. Data Model
- Create `Customer` entity with the necessary fields
- Implement unique index for the email field

### 2. DTO (Data Transfer Object)
- Create `CustomerRequestDTO` to receive request data
- Create `CustomerResponseDTO` to return data to the client
- Apply validation annotations (Bean Validation)

### 3. Repository
- Implement method to verify email uniqueness
- Implement method for customer persistence

### 4. Service
- Implement business logic for customer creation
- Validate business rules (e.g., email uniqueness)
- Convert between DTOs and entities

### 5. Controller
- Create POST endpoint `/api/v1/customers`
- Receive and validate `CustomerRequestDTO`
- Return appropriate response with status 201 (Created)
- Include the resource URI in the Location header

### 6. Error Handling
- Handle uniqueness violations (email already registered)
- Handle field validation errors
- Return appropriate error messages

### 7. Documentation
- Document the endpoint in Swagger/OpenAPI
- Include request and response examples

## Unit Tests

### 1. Tests for CustomerController
- **testCreateCustomerSuccess**: Verifies if the controller returns status 201 and the created customer when data is valid.
- **testCreateCustomerWithInvalidData**: Verifies if the controller returns status 400 when data is invalid.
- **testCreateCustomerWithDuplicateEmail**: Verifies if the controller returns appropriate error when trying to create a customer with an existing email.
- **testCreateCustomerUnauthorized**: Verifies if unauthenticated users receive status 401.
- **testCreateCustomerForbidden**: Verifies if users with USER profile receive status 403.

### 2. Tests for CustomerService
- **testCreateCustomerSuccess**: Verifies if the service creates a customer correctly when all data is valid.
- **testCreateCustomerWithExistingEmail**: Verifies if the service throws appropriate exception when trying to create a customer with an existing email.
- **testCustomerDtoToEntityMapping**: Verifies if the conversion from DTO to entity is done correctly.
- **testCustomerEntityToDtoMapping**: Verifies if the conversion from entity to DTO is done correctly.

### 3. Tests for CustomerRepository
- **testFindByEmail**: Verifies if the repository can find a customer by email.
- **testExistsByEmail**: Verifies if the repository correctly identifies the existence of an email.
- **testSaveCustomer**: Verifies if the customer is correctly saved in the database.

### 4. Tests for CustomerRequestDTO
- **testValidCustomerDTO**: Verifies if a valid DTO passes validations.
- **testInvalidNameTooShort**: Verifies if validation rejects names with less than 3 characters.
- **testInvalidNameTooLong**: Verifies if validation rejects names with more than 100 characters.
- **testInvalidEmailFormat**: Verifies if validation rejects emails in invalid format.
- **testInvalidAddressTooLong**: Verifies if validation rejects addresses with more than 200 characters.
- **testInvalidPhoneFormat**: Verifies if validation rejects phones in invalid format.

## Integration Tests

### 1. Controller-Service-Repository Integration Tests
- **testCreateCustomerEndToEnd**: Verifies if the entire chain works correctly for a valid case.
- **testCreateCustomerWithExistingEmailEndToEnd**: Verifies if the entire chain works correctly for a duplicate email case.

### 2. Database Tests
- **testCustomerPersistenceWithH2**: Verifies if the customer is correctly persisted using H2 in-memory database.
- **testCustomerPersistenceWithTestcontainers**: Verifies if the customer is correctly persisted using MySQL in Docker container via Testcontainers.

## Operation Flow
1. Client sends POST request with customer data
2. System validates the data format
3. System checks if the email already exists
4. If there are no issues, system persists the new customer
5. System returns the created customer with assigned ID

## Acceptance Criteria
- Endpoint must accept requests in JSON format
- All required fields must be validated
- Duplicate email must generate appropriate error
- Customer must be persisted in the database
- Response must contain the created customer with its ID
- Endpoint must be protected, accessible only to users with ADMIN profile
- Unit and integration tests must cover the basic flow and error scenarios
- Code coverage must be at least 95% for the implemented classes

## Estimate
- Complexity: Medium
- Estimated time: 12 hours (including tests)

## Dependencies
- MySQL database configuration
- Authentication and authorization implementation (JWT)
- Bean Validation configuration

## Examples

### Request Example
```
POST /api/v1/customers
Content-Type: application/json
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...

{
  "name": "João Silva",
  "address": "Rua das Flores, 123, São Paulo, SP",
  "phone": "(11) 98765-4321",
  "email": "joao.silva@email.com"
}
```

### Response Example (Success)
```
HTTP/1.1 201 Created
Location: /api/v1/customers/1
Content-Type: application/json

{
  "id": 1,
  "name": "João Silva",
  "address": "Rua das Flores, 123, São Paulo, SP",
  "phone": "(11) 98765-4321",
  "email": "joao.silva@email.com",
  "creationDate": "2025-06-30T14:30:45",
  "updateDate": null,
  "active": true
}
```

### Response Example (Duplicate Email)
```
HTTP/1.1 400 Bad Request
Content-Type: application/json

{
  "status": 400,
  "message": "Validation error",
  "details": "Email already registered in the system",
  "timestamp": "2025-06-30T14:30:45"
}
```