# 🛒 E-commerce Backend API

API REST desarrollada con Spring Boot para simular una tienda online completa.

---

## 🚀 Tecnologías

- Java 25
- Spring Boot
- Spring Security + JWT
- PostgreSQL
- JPA / Hibernate
- Maven

---

## 🔐 Características

- Registro y login con JWT
- Roles (ADMIN / USER)
- CRUD de productos
- Sistema de pedidos con relaciones
- Paginación de productos
- Filtros por nombre y precio
- Validaciones con Bean Validation
- Manejo global de errores

---

## 📦 Endpoints principales

### Auth
- POST `/api/auth/register`
- POST `/api/auth/login`

### Productos
- GET `/api/productos?page=0&size=5`
- GET `/api/productos/buscar`
- POST `/api/productos/admin`

### Pedidos
- POST `/api/pedidos`

---

## 🧪 Funcionalidades destacadas

✔ Autenticación con JWT  
✔ Seguridad por roles  
✔ Relaciones entre entidades  
✔ API paginada  
✔ Filtros dinámicos  
✔ Arquitectura en capas  

---

## ▶️ Cómo ejecutar

1. Clonar repositorio  
2. Crear base de datos MySQL: `ecommerce`  
3. Configurar `application.properties`  
4. Ejecutar Spring Boot  
5. Probar con Postman  

---

## 📌 Autor

Desarrollado como proyecto de portafolio backend con Spring Boot.
