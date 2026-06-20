# Account Management Service

Spring Boot account management service with **Spring Security**, **OAuth2 Authorization Server**, and **JWT** authentication/authorization.

## Features

- User registration and login with JWT access + refresh tokens
- OAuth2 Authorization Server (`/oauth2/token`) for client credentials flow
- Role-based access control (`USER`, `ADMIN`)
- Account CRUD: self-service profile and admin account management
- H2 in-memory database (development)

## Requirements

- Java 17+
- Maven 3.6+

## Run

```bash
mvn spring-boot:run
```

The service starts at `http://localhost:8080`.

## Default Admin

| Field    | Value              |
|----------|--------------------|
| Username | `admin`            |
| Password | `admin12345`       |
| Role     | `ADMIN`            |

## API Endpoints

### Authentication (public)

| Method | Path               | Description              |
|--------|--------------------|--------------------------|
| POST   | `/api/auth/register` | Register a new user    |
| POST   | `/api/auth/login`    | Login, get JWT tokens  |
| POST   | `/api/auth/refresh`  | Refresh access token   |
| POST   | `/api/auth/logout`   | Revoke refresh token   |

### Account Management (JWT required)

| Method | Path                  | Access   | Description           |
|--------|-----------------------|----------|-----------------------|
| GET    | `/api/accounts/me`    | Any user | Get own profile       |
| PUT    | `/api/accounts/me`    | Any user | Update own profile    |
| GET    | `/api/accounts`       | Admin    | List all accounts     |
| GET    | `/api/accounts/{id}`  | Admin    | Get account by ID     |
| PUT    | `/api/accounts/{id}`  | Admin    | Update any account    |
| DELETE | `/api/accounts/{id}`  | Admin    | Delete account        |

### OAuth2 (Authorization Server)

| Method | Path               | Description                          |
|--------|--------------------|--------------------------------------|
| POST   | `/oauth2/token`    | OAuth2 token endpoint                |
| GET    | `/.well-known/openid-configuration` | OIDC discovery metadata |

**Registered OAuth2 client:**

| Field          | Value            |
|----------------|------------------|
| Client ID      | `account-client` |
| Client Secret  | `secret`         |
| Grant types    | `client_credentials`, `refresh_token` |
| Scopes         | `openid`, `account.read`, `account.write` |

## Usage Examples

### Register

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"john","email":"john@example.com","password":"password123","firstName":"John","lastName":"Doe"}'
```

### Login

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"john","password":"password123"}'
```

### Get Profile

```bash
curl http://localhost:8080/api/accounts/me \
  -H "Authorization: Bearer <access_token>"
```

### OAuth2 Client Credentials

```bash
curl -X POST http://localhost:8080/oauth2/token \
  -u account-client:secret \
  -d "grant_type=client_credentials&scope=account.read"
```

## Configuration

Key settings in `application.yml`:

- `app.oauth.issuer` — JWT issuer URI
- `app.jwt.access-token-expiration-minutes` — access token TTL (default: 30)
- `app.jwt.refresh-token-expiration-days` — refresh token TTL (default: 7)
