# 📚 Hibernate & JPA Practice Project

This project is a hands-on revision of Hibernate and JPA fundamentals before moving to Spring Data JPA.

It demonstrates how to build a basic CRUD application using Hibernate ORM, covering entity relationships, querying techniques, and transaction management.

---

## Project Overview

This application models a simple domain:

A Student can have multiple Certificates
Demonstrates One-to-Many and Many-to-One relationships
Performs CRUD operations using Hibernate Session API

---

## Tech Stack
- Java
- Hibernate ORM
- JPA (Jakarta Persistence)
- PostgreSQL
- Maven
- JUnit

---

## Concepts Covered
### 1. JPA Annotations
   - @Entity, @Table
   - @Id, @GeneratedValue
   - @Column
   - @Lob


### 2. Relationships
   - @OneToMany (Student → Certificates)
   - @ManyToOne (Certificate → Student)
   - mappedBy, cascade, orphanRemoval
   - Fetch types (EAGER)
   

### 3. Hibernate Core
   - SessionFactory, Session
   - Transactions (beginTransaction, commit, rollback)
   - Entity lifecycle (persist, merge, remove, find)


### 4. CRUD Operations

#### Implemented in StudentService:

- Create → saveStudent
- Read → getById, getAllStudents
- Update → updateStudent
- Delete → deleteStudent


### 5. Querying Techniques
   #### HQL (Hibernate Query Language)
   - Fetch all students
   - Fetch by name using parameters

   #### Criteria API
   - Type-safe dynamic queries
   - Filtering by college

#### Pagination
   - setFirstResult
   - setMaxResults

---

## 🧪 Testing

### Basic test cases included using JUnit:

- Fetch student by ID
- Fetch students by college
- Pagination testing

## ⚙️ Configuration

### Database configuration is defined in:

```
hibernate.cfg.xml    
```

- PostgreSQL connection
- Dialect configuration
- Auto schema update (hbm2ddl.auto=update)
- SQL logging enabled

---

## ▶️ How to Run

### 1. Start PostgreSQL and create a database:
```aiignore
hibernate
```

### 2. Update credentials in hibernate.cfg.xml

### 3. Run:
```
App.java
```


### 4. Run tests:
```aiignore
AppTest.java
```

---

## ⚠️ Limitations (Be Honest About These)

### This project is not production-ready. It has several intentional simplifications:

- No layered architecture (Controller → Service → Repository)
- Manual session handling (Spring will remove this)
- No dependency injection
- No validation or exception strategy
- No logging framework
- Uses EAGER fetching (can cause performance issues)

---

## 🎯 What This Project Helped Me Revise
- Core Hibernate APIs
- JPA annotations and mappings
- Entity relationships
- Query mechanisms (HQL + Criteria)
- Transaction handling
- Pagination

---

## 🚧 What’s Missing (Before Spring Data JPA)

#### This is where you need to stop being comfortable—you’re not ready yet if you skip these:

### 🔴 Critical Gaps
- Lazy loading vs EAGER (you used EAGER blindly)
- N+1 query problem
- Entity states (transient, persistent, detached)
- Caching (1st level at least)
- Flush vs commit behavior
### 🟡 Important Before Spring
- JPQL vs HQL differences
- DTO projections
- Bidirectional relationship pitfalls
- Cascade types in depth
- Orphan removal implications
### 🟢 Spring Data JPA Topics (Next Step)
- JpaRepository
- Derived query methods
- @Query annotation
- Pagination & Sorting (Spring way)
- Transaction management (@Transactional)
- Entity auditing
- Specification API (dynamic queries)
- Projections (interfaces / DTOs)

---

## 🧭 Next Goal

### Move from manual Hibernate handling → Spring Data JPA abstraction