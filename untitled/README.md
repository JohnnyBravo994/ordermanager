Order Manager API

A complete Java EE order management system with automatic order fulfillment, built for the technical assessment.

🚀 Features Implemented

Complete CRUD Operations for Users, Items, Orders, and Stock Movements

Automatic Order Fulfillment - Orders are automatically fulfilled when stock is available

Real-time Stock Management - New stock automatically fulfills pending orders

Email Notifications - Users receive email notifications when orders are completed

Order Tracking - Real-time order completion status

RESTful API - Clean, professional API design

Comprehensive Logging - All operations logged with Log4j2

🛠️ Technology Stack

Java 8

Java EE (JAX-RS, CDI, JPA)

Hibernate 5.6

PostgreSQL

Jersey REST Framework

CDI with Weld

Log4j2 for Logging

Maven for Build Management

📋 API Endpoints
Users

GET /api/users - List all users

POST /api/users - Create user

GET /api/users/{id} - Get user by ID

PUT /api/users/{id} - Update user

DELETE /api/users/{id} - Delete user

Items

GET /api/items - List all items

POST /api/items - Create item

GET /api/items/{id} - Get item by ID

PUT /api/items/{id} - Update item

DELETE /api/items/{id} - Delete item

Orders

GET /api/orders - List all orders

POST /api/orders - Create order (automatically tries to fulfill)

GET /api/orders/{id}/status - Get order completion status

Stock Movements

POST /api/stock/movements - Create stock movement (automatically fulfills pending orders)

🗄️ Database Setup

Create PostgreSQL database:

CREATE DATABASE order_manager_db;


Configure database connection:

In the persistence.xml file (typically located in src/main/resources/META-INF), update the database connection settings (e.g., database URL, username, and password).

Example:

<persistence-unit name="order_manager">
    <jta-data-source>jdbc/order_manager_db</jta-data-source>
    <properties>
        <property name="hibernate.dialect" value="org.hibernate.dialect.PostgreSQLDialect"/>
        <property name="hibernate.hbm2ddl.auto" value="update"/>
        <property name="hibernate.show_sql" value="true"/>
    </properties>
</persistence-unit>

⚙️ Running the Project

Clone the Repository

git clone https://your-repository-url.com
cd order-manager-api


Install Dependencies and Build the Project

The project uses Maven for build management. To install dependencies and build the project, run the following command:

mvn clean install


Start the Application

The application is packaged as a .war file that can be deployed to a Java EE compliant application server (e.g., WildFly, Payara, or Glassfish).

To start the application, deploy the .war file to your server or run it locally with an embedded servlet container if configured.

If you are using WildFly, for example:

mvn wildfly:run


After the application is running, you can access the API at http://localhost:8080/order-manager-api.

📡 Calling the API Routes

You can interact with the API using tools like Postman, curl, or by integrating it into your frontend application.

Examples:
1. List all users

Request: GET /api/users

Response: List of all users in the system

Example using curl:

curl -X GET http://localhost:8080/order-manager-api/api/users

2. Create a new user

Request: POST /api/users

Body (JSON):

{
"username": "john_doe",
"email": "john.doe@example.com",
"password": "securepassword"
}


Example using curl:

curl -X POST http://localhost:8080/order-manager-api/api/users -H "Content-Type: application/json" -d '{"username": "john_doe", "email": "john.doe@example.com", "password": "securepassword"}'

3. Get item by ID

Request: GET /api/items/{id}

Example using curl:

curl -X GET http://localhost:8080/order-manager-api/api/items/1

4. Create a new order

Request: POST /api/orders

Body (JSON):

{
"userId": 1,
"items": [
{ "itemId": 2, "quantity": 5 }
]
}


Example using curl:

curl -X POST http://localhost:8080/order-manager-api/api/orders -H "Content-Type: application/json" -d '{"userId": 1, "items": [{"itemId": 2, "quantity": 5}]}'

5. Get order status

Request: GET /api/orders/{id}/status

Example using curl:

curl -X GET http://localhost:8080/order-manager-api/api/orders/1/status

6. Create stock movement

Request: POST /api/stock/movements

Body (JSON):

{
"itemId": 2,
"quantity": 50,
"movementType": "IN"
}


Example using curl:

curl -X POST http://localhost:8080/order-manager-api/api/stock/movements -H "Content-Type: application/json" -d '{"itemId": 2, "quantity": 50, "movementType": "IN"}'