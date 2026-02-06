# Technical Test: Quarkus, Kafka, and PostgreSQL

Projek ini adalah implementasi dari tugas teknis untuk membangun layanan yang menerima data dari Kafka, melakukan manipulasi data (mengubah kategori menjadi uppercase), dan menyimpannya ke database PostgreSQL.

## Tech Stack
- **Java 17**
- **Quarkus 3.x**
- **PostgreSQL 15** (via Docker)
- **Kafka** (via Docker)
- **Hibernate ORM with Panache**
- **SmallRye Reactive Messaging**

## Persiapan
Pastikan Anda sudah menginstal:
- Docker dan Docker Compose
- JDK 17
- Maven (atau gunakan `./mvnw`)

## Cara Menjalankan

### 1. Build Aplikasi
Build aplikasi menggunakan Maven untuk menghasilkan file jar yang diperlukan oleh Docker:
```bash
./mvnw package
```

### 2. Jalankan Seluruh Stack (App, PostgreSQL & Kafka)
Gunakan docker-compose untuk membangun image aplikasi dan menjalankan semua layanan:
```bash
docker-compose up --build -d
```
Layanan akan tersedia di:
- **Aplikasi:** http://localhost:8080
- **Quarkus Dev UI:** http://localhost:8080/q/dev (Monitoring & Debugging)
- **PostgreSQL:** localhost:5432
- **Kafka:** localhost:9092

## Monitoring dengan Quarkus Dev UI
Anda dapat mengakses **Dev UI** di [http://localhost:8080/q/dev](http://localhost:8080/q/dev) saat aplikasi berjalan dalam mode development (`./mvnw quarkus:dev`) atau di dalam container.

Di Dev UI, Anda dapat:
- **SmallRye Reactive Messaging:** Melihat status stream Kafka, topic yang terhubung, dan memantau pesan.
- **Datasources / Hibernate:** Melihat status koneksi ke PostgreSQL dan statistik query.
- **Health Checks:** Memantau kesehatan aplikasi secara real-time.
- **Configuration:** Mengubah konfigurasi aplikasi secara dinamis.

## Pengujian
Anda dapat menguji aplikasi dengan mengirimkan data JSON ke endpoint REST yang akan meneruskannya ke Kafka:

**Endpoint:** `POST http://localhost:8080/test-kafka`

**Payload:**
```json
{
  "name": "Laptop Gaming",
  "price": 15000000.0,
  "category": "electronics"
}
```

**Contoh CURL:**
Gunakan perintah berikut di terminal/command prompt:
```bash
curl -X POST http://localhost:8080/test-kafka \
     -H "Content-Type: application/json" \
     -d "{\"name\": \"Laptop Gaming\", \"price\": 15000000.0, \"category\": \"electronics\"}"
```

### Hasil Manipulasi
Layanan akan menerima data tersebut dari Kafka via `ProductConsumer`, mengubah `category` menjadi **UPPERCASE** (`ELECTRONICS`), dan menyimpannya ke tabel `product` di PostgreSQL.

Anda dapat mengecek database melalui tool database favorit Anda (DBeaver, pgAdmin, dll) atau melalui terminal:
```bash
docker exec -it postgres-db psql -U quarkus -d technical_db -c "SELECT * FROM product;"
```

## Struktur File Penting
- `src/main/java/com/ambo/service/ProductConsumer.java`: Logika utama untuk konsumsi Kafka dan pemrosesan data.
- `src/main/java/com/ambo/entity/Product.java`: Entity database menggunakan Hibernate Panache.
- `docker-compose.yml`: Konfigurasi Kafka dan PostgreSQL.
- `src/main/resources/import.sql`: Script inisialisasi tabel database.
- `src/main/resources/application.properties`: Konfigurasi aplikasi (Kafka & DB).
