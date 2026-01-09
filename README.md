# AI-Powered Email Template Generator

## Description
Spring Boot microservice that generates customer-friendly email templates using OpenAI.

## API
POST /api/email/generate

### Request
{
"purpose": "Payment reminder",
"recipientName": "Ramesh",
"tone": "polite"
}

### Response
{
"emailTemplate": "Dear Ramesh...",
"aiResponseTimeMs": 700
}

## Technologies Used
- Java 17
- Spring Boot
- OpenAI API
- REST API
- Maven

## How to Run
1. Set environment variable:
   OPENAI_API_KEY=your_key
2. Run:
   mvn spring-boot:run
3. Call API using Postman
