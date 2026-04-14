# 📚 Online Book Exchange System

A full-stack web application that allows users to exchange books by creating listings. Built using **Spring Boot** and **PostgreSQL** with a clean and modern UI.

---

## 🚀 Features

- 👤 User Registration
- 📖 Add Books
- 📋 Create Listings (Book Exchange)
- 🔍 View All Books
- ✏️ Update User & Book Records
- 🗑️ Delete Users & Books
- 🎨 Clean and responsive UI

---

## 🛠️ Tech Stack

- **Backend:** Java, Spring Boot
- **Frontend:** HTML, CSS, JavaScript
- **Database:** PostgreSQL
- **Build Tool:** Maven

---

## 📊 Database Structure

- **USER**
  - user_id (PK)
  - name
  - email
  - phone

- **BOOK**
  - book_id (PK)
  - title
  - author
  - genre

- **LISTING**
  - listing_id (PK)
  - user_id (FK)
  - book_id (FK)
  - price
  - availability

---

## 🔁 How It Works

1. Users register in the system  
2. Books are added to the database  
3. Users create listings for their books  
4. Other users can view available books  
5. Exchange happens and status is updated  

---

## 🌐 Live Demo

> (Add your Render link here after deployment)

