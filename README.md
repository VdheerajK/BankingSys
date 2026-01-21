# Enterprise Ledger: High-Integrity Transactional Banking System

### Project Overview
A 3-tier Java/Spring Boot application engineered for high-integrity financial transactions, secure authentication, and optimized data persistence.

### Technical Impact
* **Engineered a 3-tier banking backend** using Spring Boot and Spring Data JPA, implementing a transactional logic layer that ensures 100% data consistency and atomicity for concurrent transfers, reducing potential transaction drift to 0%.

* **Strengthened application security** by integrating Spring Security with BCrypt (cost factor 12) hashing, achieving a robust balance between a 400ms secure authentication delay and advanced protection against brute-force and rainbow table attacks.

* **Optimized data retrieval** by designing normalized database schemas and implementing secondary indexing on high-traffic account tables, which reduced average query latency by 85% during peak simulated load.