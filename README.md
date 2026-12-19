# About the banking-master-project
  


## Technologies Used:
Spring Boot
Spring Security
JWT Authentication
Security oAuth2-Authorization-Server
Security oAuth2-Resource-server
Kafka
PostgreSQL
Flyway
Eureka Server
OpenFeign
Resilience4j
JPA & Hibernate
Microservices Architecture

## List Of microservices in order:-
1. Auth-Service
2. Customer-Service
3. Account-Service
4. Transaction-Service
5. Config-Server
6. Eureka-Server
7. Api-Gateway-Service
---------------------------------------------------

# A. How to set up and configure the project
1. Clone the repository
2. Create a PostgreSQL database and update the database configuration in the application.properties file of each microservice. 
3. open the docker desktop, for ELK use "docker-compose up -d" to run ELK stack.
4. open the docker desktop, for redis use "docker run -d --name redis-server -p 6379:6379 redis" to run redis server.

# B. How to run  the project
1. Run the Config-Server
2. Run the Eureka-Server
3. Run the Auth-Service
4. Run the Customer-Service
5. Run the Account-Service
6. Run the Transaction-Service
7. Run the APi-Gateway-Service
8. Access the application through the API Gateway at http://localhost:8080
11. You can use Postman or any other Api testing tool to test the endpoints.
12. Log tracking and monitoring can be done using ELK stack. Access Kibana at http://localhost:5601 to view logs and metrics.
---------------------------------------------------------------------
