# VotingSystem API

This is a simple Voting System that allows voters to cast votes for candidates, ensures each voter can vote only once, and provides the ability to tally and display results.

---

## 🚀 Getting Started

### 1. Generate Project with Spring Initializr
1. Go to [Spring Initializr](https://start.spring.io/).
2. Fill in the details:
   - Project: Maven
   - Language: Java
   - Spring Boot Version: (latest stable, e.g., 3.x.x)
   - Group: votingsystem
   - Artifact: 
   - Name: votingsystem
   - Packaging: Jar
   - Java: 17 (or your installed version)
3. Add dependencies:
   - Spring Web
   - - Lombok
4. Click Generate, and extract the downloaded project.

---

### 2. Open in IntelliJ IDEA
1. Open IntelliJ IDEA.
2. Import the project by selecting the extracted folder.
3. Wait until Maven builds the project and dependencies are downloaded.

---

### 3. Run the Application
1. Locate the main class:  
   src/main/java/votingsystem.java
2. Right-click and select Run 'VotingySstemApplication'.
3. The application will start on http://localhost:8080 by default.
---

## 🛠️ Tech Stack
- Java 17+
- Spring Boot
- Maven
- REST API

---

# 🗳️ Voting System APIs

This project is a **Spring Boot REST API** that simulates a **Voting System**.

It allows registration of voters and candidates, starting/ending elections, casting votes, and viewing results with an audit log.

---


## 📝 API Endpoints

### 1️⃣ Register Voter

**POST** `/voters`
Query Params: `voterId`, `name`, `password`
📌 **Description:** Registers a new voter with a unique ID, name, and password.

<img width="1366" height="768" alt="Screenshot (366)" src="https://github.com/user-attachments/assets/5dad9a3c-035f-436b-91f8-3b8d301f2cee" />
---

### 2️⃣ Register Candidate

**POST** `/candidates`
Query Params: `candidateId`, `name`, `party`
📌 **Description:** Registers a candidate with a unique ID, name, and political party.
<img width="1366" height="768" alt="Screenshot (367)" src="https://github.com/user-attachments/assets/2ff7ae11-a9dd-41e3-8801-9defa2069aec" />

---

### 3️⃣ Start Voting

**POST** `/start`
📌 **Description:** Starts the voting session (voters can now cast votes).
<img width="1366" height="768" alt="Screenshot (368)" src="https://github.com/user-attachments/assets/78099547-a84c-49f6-9a64-d6d9fdf31861" />

---

### 4️⃣ End Voting

**POST** `/end`
📌 **Description:** Ends the voting session (no more votes allowed).
<img width="1366" height="768" alt="Screenshot (369)" src="https://github.com/user-attachments/assets/a6b8d6b9-3c54-4c3e-a553-32a4e2663bb5" />

---

### 5️⃣ Cast Vote

**POST** `/cast`
Query Params: `voterId`, `candidateId`
📌 **Description:** Allows a registered voter to cast their vote for a candidate.
<img width="1366" height="768" alt="Screenshot (371)" src="https://github.com/user-attachments/assets/02ce52a5-57b0-4582-b0a1-ec97bbb3b035" />

---

### 6️⃣ Get Current Results

**GET** `/results`
📌 **Description:** Returns the current vote count for all candidates.
<img width="1366" height="768" alt="Screenshot (370)" src="https://github.com/user-attachments/assets/516771db-db07-4549-a362-a54874eeade1" />

---

### 7️⃣ Get Audit Log

**GET** `/audit`
📌 **Description:** Returns the detailed audit log of all votes cast (for transparency and verification).

---




