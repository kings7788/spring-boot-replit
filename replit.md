# Overview

This is a Spring Boot web application template designed for Replit deployment. The application demonstrates RabbitMQ messaging functionality through a web interface, featuring both simple message sending and order processing capabilities. The project uses Thymeleaf for server-side templating and provides a clean, responsive web interface for interacting with messaging services.

# User Preferences

Preferred communication style: Simple, everyday language.

# System Architecture

## Frontend Architecture
- **Template Engine**: Thymeleaf for server-side HTML rendering
- **Styling**: Inline CSS with responsive design principles
- **UI Components**: Form-based interfaces for message sending and order processing
- **Language Support**: Multi-language support (English and Traditional Chinese)

## Backend Architecture
- **Framework**: Spring Boot with Maven build system
- **Web Layer**: Spring MVC with RESTful endpoints
- **Messaging**: RabbitMQ integration for asynchronous message processing
- **Template Resolution**: Thymeleaf template engine for dynamic content rendering

## Design Patterns
- **MVC Pattern**: Clear separation between model, view, and controller layers
- **Template Method**: Thymeleaf templates with dynamic content injection
- **Observer Pattern**: Message queue processing for decoupled communication

## Build and Deployment
- **Build Tool**: Maven for dependency management and compilation
- **Deployment Strategy**: Single JAR deployment suitable for Replit environment
- **Environment Handling**: Custom configuration for Replit's containerized environment

# External Dependencies

## Core Framework Dependencies
- **Spring Boot**: Web framework and auto-configuration
- **Spring Web MVC**: Web layer and REST endpoints
- **Thymeleaf**: Template engine for server-side rendering

## Message Queue Integration
- **RabbitMQ**: Message broker for asynchronous communication
- **Spring AMQP**: Spring integration layer for RabbitMQ

## Development and Build Tools
- **Maven**: Build automation and dependency management
- **Java Runtime**: JVM-based execution environment

## Deployment Platform
- **Replit**: Cloud-based development and hosting platform
- **Nix Package Manager**: System-level dependency management for Replit environment