# AI Powered Patient Management System

> A small microservices-based patient management system implemented in Java/Spring Boot. This repository contains multiple services (API Gateway, auth, patient, billing, analytics, ai) with examples and infrastructure to run locally via LocalStack utilizing AWS cloud services.

## Project Summary

- Purpose: A realistic system to demonstrate backend microservices design, security, APIs, and integration testing.
- Scope: Auth, Patient, Billing, Analytics services, AI, API Gateway, infrastructure and integration tests.

## High-level Design

- Architecture: Microservices (each service is a standalone Spring Boot app) fronted by an API Gateway.
- Communication: HTTP/REST between gateway and services; gRPC request examples included for some flows.
- Data: Services such as patient-service and auth-service have their own persistence using a PostgreSQL database.
- Containerization: Each service is containerized utilizing Docker Compose

## Services (workspace folders)

- `api-gateway` — gateway + routing and config.
- `ai-service` - provide doctors and nurses with various AI tools.
- `auth-service` — authentication / user management.
- `patient-service` — patient CRUD, history, search.
- `billing-service` — billing/accounting flows.
- `analytics-service` — analytics pipelines.
- `infrastructure` — infra code for LocalStack.
- `integration-tests` — integration test suite for cross-service flows.

## Features

- Secure authentication flows (login/register/validation).
- Patient CRUD with search and history endpoints.
- Billing account creation and basic billing operations.
- Analytics service scaffolding (collects/aggregates events).
- Integration tests and example request collections for quick reviewer verification.
- AI features for doctors and nurses

## Technology Stack

- Language: Java (Spring Boot)
- Container: Docker (Dockerfiles per service), `docker-compose.yml`
- Testing: REST-assured + integration test harness under `integration-tests`
- Optional: LocalStack scripts and infra helpers under `infrastructure/` for cloud emulation
