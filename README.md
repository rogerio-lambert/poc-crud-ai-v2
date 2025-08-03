# Customer API - Docker Setup

This repository contains a Docker setup for running the Customer API application locally.

## Prerequisites

- [Docker](https://docs.docker.com/get-docker/)
- [Docker Compose](https://docs.docker.com/compose/install/)

## Components

The Docker Compose setup includes the following services:

1. **Application Service (app)**
   - Spring Boot application
   - Exposes port 8080

2. **Database Service (db)**
   - MySQL 8.0
   - Exposes port 3306
   - Data is persisted in a Docker volume

## How to Use

### Starting the Services

To start all services, run the following command from the project root:

```bash
docker-compose up -d
```

This will start both the application and database services in detached mode.

### Stopping the Services

To stop all services, run:

```bash
docker-compose down
```

To stop the services and remove the volumes (which will delete all data), run:

```bash
docker-compose down -v
```

### Viewing Logs

To view the logs of all services:

```bash
docker-compose logs
```

To view the logs of a specific service:

```bash
docker-compose logs app  # For application logs
docker-compose logs db   # For database logs
```

To follow the logs in real-time:

```bash
docker-compose logs -f
```

### Accessing the Application

Once the services are running, you can access the application at:

```
http://localhost:8080
```

### Database Connection

If you need to connect to the MySQL database directly, you can use the following connection details:

- Host: localhost
- Port: 3306
- Database: customer_db
- Username: root
- Password: root

## Environment Variables

The application service is configured with the following environment variables:

- `SPRING_PROFILES_ACTIVE=docker`: Activates the Docker profile
- `SPRING_DATASOURCE_URL`: JDBC URL for connecting to the MySQL database
- `SPRING_DATASOURCE_USERNAME`: Database username
- `SPRING_DATASOURCE_PASSWORD`: Database password

You can modify these variables in the `docker-compose.yml` file if needed.

## Troubleshooting

If you encounter any issues:

1. Check the logs using `docker-compose logs`
2. Ensure Docker and Docker Compose are up to date
3. Try restarting the services with `docker-compose restart`
4. If the application fails to connect to the database, ensure the database service is fully started before the application service