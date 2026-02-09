# 🛒 E-commerce Application

This project is a backend **E-commerce application** developed using **Spring Boot** and **Hexagonal Architecture (Ports & Adapters)**.  
It focuses on clean code, separation of concerns, and scalable design by isolating business logic from technical implementation details.

---

## 🧱 Architecture

The application follows **Hexagonal Architecture**, which ensures:

- Clear separation between domain logic and infrastructure
- High testability of business rules
- Flexibility to change frameworks or persistence layers
- Maintainable and scalable codebase

### Architecture Layers
- **Domain**: Core business logic, entities, and rules
- **Application**: Use cases and business workflows
- **Ports**: Interfaces defining communication contracts
- **Adapters**: REST controllers, database adapters, external services
- **Infrastructure**: Spring Boot configuration and technical concerns

---

## ✨ Implemented Features

The following features have been implemented using feature-based branches:

### 🔐 Authentication
- User registration
- User login

### 🔍 Product Search
- Search products by name or criteria
- Clean separation between search logic and persistence
- Exposed through REST APIs

### ❤️ Wishing Products
- Add products to wishlist
- Remove products from wishlist
- Wishlist associated with authenticated users

### ➕ Add Product
- Create new product 
