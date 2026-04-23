# CPRV - Collaborative Project Resource Management System

## Overview

CPRV is a comprehensive project management system built with Spring Boot (backend) and React (frontend). It provides tools for managing projects, tasks, resources, clients, and more with features like time tracking, Gantt charts, Kanban boards, and real-time notifications.

## Technology Stack

### Backend
- **Framework**: Spring Boot 3.x
- **Language**: Java 17+
- **Database**: MySQL/H2
- **Security**: Spring Security with JWT authentication
- **API Documentation**: Swagger/OpenAPI
- **Email**: JavaMailSender with SMTP

### Frontend
- **Framework**: React 19
- **UI Library**: Material-UI (MUI)
- **State Management**: React Context API
- **Routing**: React Router
- **Charts**: Recharts
- **Calendar**: react-big-calendar
- **Drag & Drop**: @hello-pangea/dnd

## Project Structure

```
cprv/
├── src/main/java/com/example/cprv/
│   ├── controller/          # REST API controllers
│   ├── service/             # Business logic
│   ├── repository/          # Data access layer
│   ├── entity/              # Database entities
│   ├── dto/                 # Data transfer objects
│   ├── enums/               # Enumerations
│   └── config/              # Configuration classes
├── src/main/resources/
│   ├── application.properties  # Application configuration
│   └── static/               # Static resources
└── frontend/
    ├── src/
    │   ├── components/      # Reusable React components
    │   ├── pages/           # Page-level components
    │   ├── api/             # API service wrappers
    │   ├── context/         # React Context providers
    │   └── utils/           # Utility functions
    └── package.json
```

## Features

### Core Features
- **User Management**: Role-based access control (Admin, Manager, Developer, Client)
- **Project Management**: Create, update, delete projects with timeline and budget tracking
- **Task Management**: Comprehensive task management with priority, status, and assignment
- **Resource Allocation**: Assign resources to projects and track utilization
- **Client Management**: Manage client information and relationships

### Advanced Features
- **Time Tracking**: Track time spent on tasks with start/stop functionality
- **Milestones**: Define and track project milestones
- **Gantt Chart**: Visualize project timelines and dependencies
- **Kanban Board**: Drag-and-drop task management with status columns
- **Calendar Integration**: View tasks, projects, and milestones in a calendar view
- **File Management**: Upload and download project-related files
- **Task Comments**: Add comments to tasks for collaboration
- **Project Templates**: Create reusable project templates

### Security Features
- **JWT Authentication**: Secure token-based authentication
- **Password Reset**: Email-based password reset functionality
- **Two-Factor Authentication**: Optional 2FA support for enhanced security
- **Activity Logging**: Track user activities for audit purposes
- **Audit Trail**: Comprehensive audit trail for all system changes

### User Experience Features
- **Search & Filtering**: Advanced search and filter across all entities
- **Export Functionality**: Export data to CSV, JSON, or print
- **Dashboard Charts**: Visual analytics with pie charts and bar charts
- **Dark Mode**: Toggle between light and dark themes
- **In-App Notifications**: Real-time notifications for important events
- **Email Notifications**: Email alerts for system events

## Getting Started

### Prerequisites
- Java 17+
- Node.js 18+
- MySQL 8.0+ (or H2 for development)
- Maven 3.6+

### Backend Setup

1. **Clone the repository**
```bash
git clone <repository-url>
cd cprv
```

2. **Configure database**
```properties
# src/main/resources/application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/cprv_db
spring.datasource.username=root
spring.datasource.password=your-password
spring.jpa.hibernate.ddl-auto=update
```

3. **Configure email (optional)**
```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

4. **Build and run**
```bash
mvn clean install
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### Frontend Setup

1. **Navigate to frontend directory**
```bash
cd frontend
```

2. **Install dependencies**
```bash
npm install
```

3. **Start development server**
```bash
npm run dev
```

The frontend will start on `http://localhost:5173`

### Default Users

The system comes with default users for testing:

| Role       | Email              | Password |
|------------|--------------------|----------|
| Admin      | admin@cprv.com     | admin123 |
| Manager    | manager@cprv.com   | manager123 |
| Developer  | dev@cprv.com       | dev123 |
| Client     | client@cprv.com    | client123 |

## API Documentation

Swagger UI is available at: `http://localhost:8080/swagger-ui.html`

## Database Schema

### Core Tables
- **users**: User accounts and authentication
- **projects**: Project information and details
- **tasks**: Task details and assignments
- **clients**: Client information
- **resource_allocations**: Resource assignments to projects
- **files**: File attachments
- **task_comments**: Comments on tasks
- **milestones**: Project milestones
- **time_logs**: Time tracking entries
- **project_templates**: Reusable project templates
- **activity_logs**: User activity tracking
- **audit_trails**: System audit trail
- **password_reset_tokens**: Password reset tokens

## Security Configuration

### JWT Configuration
```properties
jwt.secret=your-secret-key-min-256-bits
jwt.expiration=86400000
```

### Role-Based Access Control
- **ADMIN**: Full system access
- **MANAGER**: Manage projects, tasks, resources
- **DEVELOPER**: Work on assigned tasks, view projects
- **CLIENT**: View assigned projects and tasks

## Development Guidelines

### Backend
- Follow RESTful API conventions
- Use DTOs for data transfer
- Implement proper error handling
- Add Swagger documentation for all endpoints
- Use `@PreAuthorize` for security

### Frontend
- Use Material-UI components
- Implement proper error handling
- Use React Context for state management
- Follow React best practices
- Ensure responsive design

## Testing

### Backend Testing
```bash
mvn test
```

### Frontend Testing
```bash
npm test
```

## Deployment

### Backend Deployment
1. Build JAR: `mvn clean package`
2. Deploy to server
3. Configure production database
4. Set environment variables

### Frontend Deployment
1. Build: `npm run build`
2. Deploy static files to web server
3. Configure API endpoint
4. Set up production environment

## Support

For issues, questions, or contributions, please contact the development team.

## License

This project is proprietary and confidential.
