# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a full-stack web application with a Spring Boot backend and React frontend. The project is in early development stage (0.0.1-SNAPSHOT).

**Technology Stack:**

**Backend:**
- Java 17
- Spring Boot 3.5.6
- Maven (via Maven Wrapper)
- JUnit 5 (Jupiter) for testing

**Frontend:**
- React 19.2.0
- Create React App
- Node.js / npm
- React Testing Library

**Project Structure:**
- `backend/` - Spring Boot backend application
  - `src/main/java/fr/ema/ceris/projet/` - Main application code
  - `src/main/java/fr/ema/ceris/projet/config/` - Configuration classes (CORS, etc.)
  - `src/main/resources/` - Configuration files (application.properties)
  - `src/test/java/fr/ema/ceris/projet/` - Test code
  - `target/` - Build artifacts (generated)
  - `pom.xml` - Maven configuration
- `frontend/` - React frontend application
  - `src/` - React source code
  - `src/setupProxy.js` - Proxy configuration for API calls to backend
  - `public/` - Static assets
  - `build/` - Production build (generated)
  - `node_modules/` - npm dependencies (generated)
  - `package.json` - npm configuration

## Common Commands

### Backend Commands

Since this is a Windows environment, use `.cmd` variants of Maven Wrapper commands:

**Build the project:**
```bash
cd backend
mvnw.cmd clean package
```

**Run tests:**
```bash
cd backend
mvnw.cmd test
```

**Run the application:**
```bash
cd backend
mvnw.cmd spring-boot:run
```

**Clean build artifacts:**
```bash
cd backend
mvnw.cmd clean
```

**Create OCI/Docker image:**
```bash
cd backend
mvnw.cmd spring-boot:build-image
```

**Run a single test class:**
```bash
cd backend
mvnw.cmd test -Dtest=ProjetApplicationTests
```

**Run a specific test method:**
```bash
cd backend
mvnw.cmd test -Dtest=ProjetApplicationTests#contextLoads
```

### Frontend Commands

**Install dependencies:**
```bash
cd frontend
npm install
```

**Run the development server:**
```bash
cd frontend
npm start
```
Opens on http://localhost:3000 with hot reload enabled.

**Run tests:**
```bash
cd frontend
npm test
```

**Build for production:**
```bash
cd frontend
npm run build
```

**Eject from Create React App (irreversible):**
```bash
cd frontend
npm run eject
```

## Architecture Notes

### Backend Architecture

**Entry Point:** The application bootstraps via `ProjetApplication.java` using Spring Boot's `@SpringBootApplication` annotation, which enables auto-configuration, component scanning, and Spring Boot features.

**Configuration:**
- `application.properties` sets the application name
- `CorsConfig.java` configures Cross-Origin Resource Sharing (CORS) to allow requests from the React frontend (http://localhost:3000)
- Spring Boot defaults handle server configuration (embedded Tomcat, port 8080, etc.)

**Maven Parent Inheritance:** The project inherits from `spring-boot-starter-parent` but includes empty overrides for `<license>` and `<developers>` elements to prevent unwanted inheritance. If switching to a different parent POM, these overrides may need to be removed.

**Dependencies:** Currently only uses Spring Boot core and testing frameworks. No database, web services, or other integrations are configured yet.

**Testing Strategy:** Uses JUnit 5 with Spring Boot Test support. The context loader test (`ProjetApplicationTests#contextLoads`) verifies the Spring application context loads successfully.

### Frontend Architecture

**Entry Point:** The React application bootstraps via `index.js` which renders the root `App` component into the DOM.

**API Communication:**
- Frontend uses `setupProxy.js` to proxy API calls from `/api/*` to the backend server at `http://localhost:8080`
- This eliminates the need to hardcode backend URLs and avoids CORS issues during development
- In production, a reverse proxy (nginx, Apache) should route API calls to the backend

**Dependencies:**
- `react` and `react-dom` for UI rendering
- `react-scripts` provides build tooling (webpack, babel, etc.)
- `@testing-library/*` for component testing
- `http-proxy-middleware` for API proxying during development

**Testing Strategy:** Uses React Testing Library and Jest for component and integration testing.

## Frontend-Backend Communication

**Development Setup:**
1. Backend runs on `http://localhost:8080`
2. Frontend runs on `http://localhost:3000`
3. Frontend proxy (`setupProxy.js`) forwards `/api/*` requests to backend
4. Backend CORS config allows requests from `http://localhost:3000`

**Making API Calls from React:**
```javascript
// Example API call
fetch('/api/users')
  .then(response => response.json())
  .then(data => console.log(data));
```

**Important:** The `/api` prefix is removed by the proxy before forwarding to the backend. For example:
- Frontend calls: `fetch('/api/users')`
- Backend receives: `GET http://localhost:8080/users`

## Development Workflow

### Backend Development
1. The Maven Wrapper (`mvnw.cmd` on Windows) is bundled - no Maven installation required
2. Application runs on default port 8080 (configurable via `application.properties`)
3. Spring Boot provides hot reload during development when using spring-boot-devtools (not currently included)
4. Build creates an executable JAR in `backend/target/` directory

### Frontend Development
1. npm is required (bundled with Node.js)
2. Application runs on default port 3000 with hot reload enabled
3. Changes to source files automatically refresh the browser
4. Production build creates optimized static files in `frontend/build/`

### Full-Stack Development
1. Start the backend: `cd backend && mvnw.cmd spring-boot:run`
2. In a separate terminal, start the frontend: `cd frontend && npm start`
3. Access the application at http://localhost:3000
4. API calls are automatically proxied to the backend on port 8080
