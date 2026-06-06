Banking Management System
A Spring Boot based Banking Management System that provides account management, fund transfers, loan processing, EMI payments, transaction history and account statement generation.
Features
Account Management
•	Create new accounts
•	Auto-generate account numbers (ACC1001, ACC1002, …)
•	View account details
•	Check account balance
•	Activate and deactivate accounts
Transactions
•	Deposit money
•	Withdraw money
•	Transfer funds between accounts
•	Transaction history tracking
•	Balance validation
Loan Management
•	Apply for loans
•	Loan approval process
•	EMI calculation
•	EMI payment functionality
•	Active loan validation
Reports
•	Account Statement Report
•	PDF Export using JasperReports
•	Excel Export using JasperReports
•	Date-wise transaction filtering
•	FD Report
Security & Validation
•	Exception handling
•	Account existence validation
•	Insufficient balance checking
•	Duplicate account prevention
Technology Stack
•	Java 17
•	Spring Boot
•	Spring Data JPA
•	PostgreSQL
•	JasperReports
•	Maven
Database Tables
Account
•	id
•	account_number
•	account_holder_name
•	account_type
•	balance
•	account_status
•	created_at
Transaction
•	id
•	from_acc_id
•	to_acc_id
•	tran_type
•	amount
•	status
•	tran_date
Loan
•	id
•	loan_number
•	account_number
•	loan_amount
•	interest_rate
•	loan_term
•	emi_amount
•	loan_status
•	start_date
•	end_date
Fixed_deposit
•	id
•	fd_number
•	account_number
•	amount
•	interest_rate
•	status
•	start_date
•	maturity_date

	
API Endpoints
Account APIs
POST /api/v2/account
GET /api/v2/account/{accountNumber}
GET /api/v2/account
PUT /api/v2/account/status/{accountNumber}
POST /api/v2/account/interest

Transaction APIs
POST /api/v2/tran/deposit
POST /api/v2/tran/withdraw
POST /api/v2/tran/transfer
GET /api/v2/tran/{accountNumber}

Loan APIs
POST /api/v2/loan
PUT /api/v2/loan/approve
PUT /api/v2/loan/reject
PUT /api/v2/loan/emi/{loanNumber}/{date}
GET /api/v2/loan
GET /api/v2/loan//{accountNumber}

Fixed_Deposit APIs
POST /api/v2/fixeddeposit
PUT /api/v2/fixeddeposit/{fdNumber}/{date}
GET /api/v2/fixeddeposit

Report APIs
GET /api/v2/reports/statement/pdf/{accountNumber}
GET /api/v2/reports/statement/excel/{accountNumber}
GET /api/v2/reports/ /transaction/pdf/{accNum}
GET /api/v2/reports/ /transaction/excel/{accNum}
GET /api/v2/reports/ transaction/pdf/fdreport
GET /api/v2/reports/ transaction/excel/fdreport
GET /api/v2/reports/ transaction/pdf/fdreport
GET /api/v2/reports/ transaction/excel/fdreport



Project Setup
1.	Clone the repository
git clone https://github.com/joysaha007 /banking-management-system.git
2.	Create PostgreSQL database
banking_db
3.	Update application.properties
spring.datasource.url=jdbc:postgresql://localhost:5432/banking_db
spring.datasource.username=postgres
spring.datasource.password=your_password
4.	Run application
mvn spring-boot:run
Dependencies
•	Spring Boot Starter Web
•	Spring Boot Starter Data JPA
•	PostgreSQL Driver
•	JasperReports
•	Apache POI (Excel Export)
•	Maven
•	Lombok
•	Spring Validation
Key Concepts Implemented
•	RESTful API Development
•	Layered Architecture
•	Exception Handling
•	Database Relationships
•	Account Balance Management
•	Loan EMI Processing
•	PDF Report Generation
•	Excel Report Generation
•	Transaction Tracking
•	Auto-generated Account Numbers

Future Improvements
•	JWT Authentication
•	User Roles and Permissions
•	Internet Banking Module
•	Fixed Deposit Module
•	Audit Logging
•	Email Notifications
•	Swagger API Documentation
•	Docker Deployment

Author
Bijoy Saha
Product Engineer,  Sonali Intellect Limited
