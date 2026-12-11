# banking-master-project
In this project all detail about bank


We implemented real banking transaction features like Debit, Credit, Transaction Audit Logs, JWT Security, Kafka Integration, Flyway Migration, Eureka Service Discovery, OpenFeign Communication, and much more.

Here we are using:
✔ Transaction Microservice Architecture
✔ Debit & Credit Transaction Flow
✔ Transaction Entity & Repository
✔ Flyway Database Migration
✔ PostgreSQL Integration
✔ JWT Security with OAuth2 Resource Server
✔ Kafka Integration in Spring Boot
✔ Eureka Client Configuration
✔ OpenFeign Communication
✔ Resilience4j Fault Tolerance
✔ Transaction Audit Table
✔ Real Banking Backend Development
✔ Production-Level Spring Boot Microservices

This series is focused on building a REAL BANKING APPLICATION using modern backend technologies used in companies.

Technologies Used:
Spring Boot
Spring Security
JWT Authentication
Kafka
PostgreSQL
Flyway
Eureka Server
OpenFeign
Resilience4j
JPA & Hibernate
Microservices Architecture


AccountService Class Documentation Overview
The AccountService class is responsible for managing account-related operations in the account-service module. It handles account creation, balance updates, and account retrieval. It interacts with the database through the AccountRepository and communicates with other microservices using Feign clients.  
Dependencies
AccountRepository: For database operations related to accounts.
KafkaTemplate: For publishing events to Kafka topics.
CustomerClient: Feign client to interact with the customer service.
AccountSequenceService: For generating unique account sequence numbers.
AccountNumberGenerator: For generating account numbers.
DistributedLockService: For handling distributed locking during critical operations.
<hr></hr>
Methods
1. accountCreate(CreateAccountRequest accountRequest, String ip, String deviceId)
Description: Creates a new account for a customer.
Parameters:
CreateAccountRequest accountRequest: Contains account details such as account type and initial deposit.
String ip: IP address of the request origin.
String deviceId: Device ID of the request origin.
Returns: AccountResponse containing the created account details.
Steps:
Retrieves the customer details using the CustomerClient.
Validates the initial deposit and customer details.
Generates a unique account number.
Saves the account in the database.
Optionally publishes an event to Kafka.
<hr></hr>
2. updateBalance(BalanceUpdateRequest request)
Description: Updates the balance of an account based on the transaction type (DEBIT or CREDIT).
Parameters:
BalanceUpdateRequest request: Contains account number, transaction type, and the new balance.
Returns: void.
Steps:
Retrieves the account by account number.
Updates the account balance in the database.
Optionally implements distributed locking for concurrent updates.
<hr></hr>
3. findByAccountNumber(String accountNumber)
Description: Retrieves account details by account number.
Parameters:
String accountNumber: The account number to search for.
Returns: AccountResponse containing the account details.
Steps:
Searches for the account in the database.
Throws an exception if the account is not found.
Maps the account entity to a response DTO.
<hr></hr>
Private Methods
map(Account account)
Description: Maps an Account entity to an AccountResponse DTO.
Parameters:
Account account: The account entity to map.
Returns: AccountResponse.
<hr></hr>
Key Features
Validation: Validates initial deposits and customer details during account creation.
Distributed Locking: Ensures consistency during balance updates in a distributed environment.
Kafka Integration: Publishes events for account-related actions (currently commented out).
Feign Client: Communicates with the customer service to fetch customer details.
<hr></hr>
Exceptions
Throws RuntimeException for:
Invalid account numbers.
Insufficient balance during DEBIT transactions.
Blocked accounts.