# Smart Queue API

Xidmət mərkəzlərində müştəri növbəsini idarə etmək üçün hazırlanmış REST API.

## İstifadə Olunan Texnologiyalar
* **Java 17**
* **Spring Boot 3.3.5** (Spring Web, Spring Data JPA, Bean Validation)
* **PostgreSQL 16**
* **Liquibase** (YAML formatında database schema migration)
* **Docker & Docker Compose**
* **Lombok**
* **Springdoc OpenAPI (Swagger UI)**

## Database Strukturu
Sxem dəyişiklikləri **Liquibase** (`src/main/resources/db/changelog/`) vasitəsilə idarə olunur.
`queue_items` cədvəli:
* `id` (`BIGINT`, Auto Increment, Primary Key)
* `name` (`VARCHAR(150)`, Not Null)
* `status` (`VARCHAR(20)`: `WAITING`, `SERVING`, `COMPLETED`)
* `created_at` (`TIMESTAMP`, Not Null)

## API Endpoint-lər

| Metod | Endpoint | Təsvir |
| :--- | :--- | :--- |
| `POST` | `/api/queue` | Yeni müştərini növbəyə əlavə edir (`WAITING`) |
| `GET` | `/api/queue` | Bütün gözləyən (`WAITING`) müştəriləri sırayla göstərir |
| `GET` | `/api/queue/{id}` | Müştərinin cari statusunu və növbədə neçənci olduğunu göstərir |
| `POST` | `/api/queue/next` | Növbədəki ilk müştərini çağırır (`SERVING` edir) |
| `DELETE` | `/api/queue/{id}` | Müştərini növbədən silir |

## Layihənin İşə Salınması

1. **Repository-ni klonlayın:**
   ```bash
   git clone <repository-url>
   cd smart-queue-api