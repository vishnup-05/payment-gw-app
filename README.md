# Payment Gateway Service

A simple payment gateway service that integrates with Stripe to handle customer and payment processing.

## Features

*   Create and manage customers.
*   Add and retrieve customer payment methods.
*   Process payments using Stripe.

## Technologies Used

*   Java 17
*   Spring Boot 3
*   Maven
*   H2 Database (in-memory)
*   Stripe API

## API Endpoints

*   `POST /customers`: Create a new customer.
*   `POST /customers/{customerId}/payment-methods`: Add a payment method to a customer.
*   `GET /customers/{customerId}/payment-methods`: Get a customer's payment methods.
*   `POST /payment`: Process a payment.

## How to Run

1.  Clone the repository.
2.  Set your Stripe API key in `src/main/resources/application.properties`.
3.  Build the project using Maven: `mvn clean install`
4.  Run the application: `mvn spring-boot:run`

## Configuration

*   `stripe.api.key`: Your Stripe API key.
