Project Title
++++++++++++++
# Tax Gap Detection & Compliance Validation Service

Tech Stack
++++++++++
- Java 17
- Spring Boot 3.x
- Oracle Database
- JPA / Hibernate
- Maven

How to Run the App
## How to Run
++++++++++++++
1. Install Java 17
2. Install Oracle XE
3. Create schema TAX_AUDIT
4. Update application.yml with DB credentials
5. Run:

mvn clean install
mvn spring-boot:run

Application runs at:
http://localhost:8080

DB Setup Instructions
+++++++++++++++++++
## Database Setup (Oracle)

CREATE USER TAX_AUDIT IDENTIFIED BY TAX_AUDIT;
GRANT CONNECT, RESOURCE TO TAX_AUDIT;

Insert sample rules using:
INSERT INTO rules (...)

Sample curl / Postman Calls
+++++++++++++++++++++++++++++
## Upload Transactions

POST /api/transactions/upload

[
  {
    "transactionId": "TXN1001",
    "date": "2024-01-15",
    "customerId": "CUST01",
    "amount": 100000,
    "taxRate": 0.18,
    "reportedTax": 15000,
    "transactionType": "SALE"
  }
]


Database Schema Diagram
+++++++++++++++++++++++
+------------------+
| transactions     |
+------------------+
| transaction_id PK|
| customer_id      |
| amount           |
| tax_rate         |
| reported_tax     |
| validation_status|
+------------------+

+------------------+
| tax_computation  |
+------------------+
| transaction_id FK|
| expected_tax     |
| tax_gap          |
| compliance_status|
+------------------+

+------------------+
| rules            |
+------------------+
| rule_name        |
| enabled          |
| severity         |
| config_json      |
+------------------+

+------------------+
| exceptions       |
+------------------+
| transaction_id   |
| rule_name        |
| severity         |
| message          |
+------------------+

+------------------+
| audit_logs       |
+------------------+
| event_type       |
| transaction_id   |
| detail_json      |
+------------------+

Sample JSON for Transaction Upload
++++++++++++++++++++++++++++++++++
## Sample Upload JSON

[
  {
    "transactionId": "TXN2001",
    "date": "2024-02-01",
    "customerId": "CUST100",
    "amount": 75000,
    "taxRate": 0.12,
    "reportedTax": 6000,
    "transactionType": "SALE"
  }
]

Short Design / Architecture Explanation
++++++++++++++++++++++++++++++++++++++
Architecture Overview
1. Layered Architecture
The system follows a clean layered architecture:
Controller → Service → Repository → Domain
This ensures:
Separation of concerns
Testability
Maintainability
Scalability
2. Tax Gap Engine
For each valid transaction:
expectedTax = amount * taxRate
taxGap = expectedTax - reportedTax
Compliance rules:

|taxGap| ≤ 1 → COMPLIANT
taxGap > 1 → UNDERPAID
taxGap < -1 → OVERPAID
reportedTax missing → NON_COMPLIANT

3. Rule Engine Design
The rule engine uses the Strategy Pattern.
Rules are:
Stored in DB
Configurable via JSON
Enable/Disable without redeployment
Execution Flow:
Fetch active rules
Match rule implementation
Execute
Log execution
Create exception if failed
4. Audit Logging
All major events are logged:
INGESTION
TAX_COMPUTATION
RULE_EXECUTION
Audit logs store JSON details to preserve historical accuracy.

5. Reporting Design
Reports use native SQL queries for:
Efficient aggregation
Oracle-optimized execution plans
Avoid in-memory processing
