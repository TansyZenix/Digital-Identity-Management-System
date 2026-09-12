# Digital Identity Management System

A Java console-based identity and access management system. This application provides user authentication, resource management, access control, and audit logging through a command-line interface.

> This was my Java course exemption project from my sophomore year.

## Features

- **User Module** — Register new accounts and log in to browse available resources
- **Admin Module** — View all users, lock/unlock user accounts, manage access permissions
- **Resource Manager Module** — Create, update, delete resources, and control resource accessibility
- **Log Manager Module** — View and manage system audit logs (login attempts, changes, etc.)

## Architecture

```
src/
├── BasicalClass/          # Domain models (User, Resource, RecordsOfChanges)
├── Interfaces/            # Service interfaces
├── JDBC/                  # Database connection utilities
├── Main/                  # Application entry point and main panels
├── Methods/               # Business logic implementations
│   ├── Panels/
│   ├── Record/
│   └── Resource/
└── Properties/            # Configuration files (credentials, settings)
database/                  # SQL initialization scripts
lib/                       # JDBC dependencies
```

## Prerequisites

- Java 8 or higher
- MySQL 8.0+
- MySQL Connector/J (included in `lib/`)

## Setup

1. **Create the database**

   ```sql
   CREATE DATABASE DigitalIdentityManagementSystem;
   ```

2. **Import the schema and sample data**

   ```bash
   mysql -u root -p DigitalIdentityManagementSystem < database/DigitalIdentityManagementSystem.sql
   ```

3. **Configure database connection**

   Edit `src/Properties/JDBC.properties` and set your MySQL credentials:

   ```properties
   root=your_password
   ```

   Or update the connection string in `src/JDBC/JDBCUtil.java`.

4. **Compile and run**

   ```bash
   # Compile
   javac -cp lib/mysql-connector-java-8.0.11.jar -d out src/**/*.java

   # Run
   java -cp out;lib/mysql-connector-java-8.0.11.jar Client
   ```

## Default Accounts

After importing the sample data, the following accounts are available:

| Role | Username | Password |
|---|---|---|
| Admin | admin | admin123 |
| Resource Manager | admin | admin123 |
| Log Manager | admin | admin123 |
| Regular User | alice | alice123 |
| Regular User | bob | bob123 |

## Usage

The application presents a menu-driven interface:

```
Please select a mode:
1. User Mode
2. Admin Mode
3. Resource Manager Mode
4. Log Manager Mode
5. Exit
```

### User Mode
- Login with existing credentials
- Register a new account
- Browse available resources

### Admin Mode (requires login)
- View all registered users
- View locked/normal users
- Lock or unlock user accounts

### Resource Manager Mode (requires login)
- View all resources (locked, normal, or all)
- Add, update, or delete resources
- Control resource access (lock/unlock)

### Log Manager Mode (requires login)
- View all system change logs
- Delete individual or all logs

## Tech Stack

- **Language**: Java (console application)
- **Database**: MySQL
- **Connectivity**: JDBC
- **Authentication**: Role-based access control

## License

Released under the MIT License. See [LICENSE](LICENSE) for details.
