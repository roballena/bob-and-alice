# Interview Code Assessment - Online Shopping Application

## 🚀 Starting the Application

```bash
# Build and run
./gradlew clean build
./gradlew bootRun

# Or run from IDE
Run BobAndAliceApplication.java
```

**Application will start on:** `http://localhost:8080/shop/login.xhtml`

---

## 👤 Default Credentials

### Web Interface Login

- URL: `http://localhost:8080/shop/login.xhtml`
- Username: `admin`
- Password: `admin123`

### API Access

- Get API key from console logs on startup
- Look for: "X-API-Key: MySuperSecretKey123!"

---

## 🌐 Web Interface Endpoints

| Page       | URL                    | Purpose                   |
|------------|------------------------|---------------------------|
| Login      | `/shop/login.xhtml`    | Admin authentication      |
| Products   | `/shop/products.xhtml` | Product management (CRUD) |
| H2 Console | `/shop/h2-console`     | Database inspection       |

---

## 🔌 REST API Endpoints

**Base URL:** `http://localhost:8080/shop/api`

| Method | Endpoint                                   | Description       | Auth Required  | Notes         |
|--------|--------------------------------------------|-------------------|----------------|---------------|
| GET    | `/shop/api/products`                       | Get all products  | ✅ API Key      | For Problem 4 |
| GET    | `/shop/api/products/{id}`                  | Get product by ID | ✅ API Key      | For Problem 4 |
| GET    | `/shop/api/next-number?n={nth member}`     | Get product by ID | ✅ Not Required | For Problem 1 |
| GET    | `/shop/api/convert-a?input={input string}` | Get product by ID | ✅ Not Required | For Problem 2 |

**Required Header:** `X-API-Key: your-api-key-here`

---

## 📝 Quick API Test

### Using cURL

```bash
# Get all products
curl -X GET "http://localhost:8080/shop/rest/api/products" \
  -H "X-API-Key: YOUR_API_KEY"

# Get product by ID
curl -X GET "http://localhost:8080/shop/rest/api/products/1" \
  -H "X-API-Key: YOUR_API_KEY"
```

---

## 📊 Expected JSON Response

### Success (200)

```json
[
  {
    "name": "Product Name",
    "price": "99.99"
  }
]
```

### Error (401)

```json
Unauthorized: Invalid or missing API Key
```

---

## 🎯 Common Tasks

### Add a Product (Web)

1. Login at `/shop/login.xhtml`
2. Enter product name and price
3. Click "Add Product"

### Get Products (API)

```bash
curl -H "X-API-Key: KEY" http://localhost:8080/shop/api/products
```

---

## 🎓 Technologies Used

- ✅ JSF (JoinFaces)
- ✅ Spring Boot
- ✅ Hibernate (JPA)
- ✅ Jackson (JSON)
- ✅ jQuery
- ✅ H2 Database
- ✅ Embedded Tomcat
- ✅ SHA-256 (Passwords)
- ✅ AES-256 (Prices)