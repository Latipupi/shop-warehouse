Shop Warehouse Management System
Sistem Manajemen Inventaris Gudang berbasis RESTful API yang dibangun menggunakan Java 17 dan Spring Boot 3.x.
Sistem ini dirancang untuk mengelola produk (Items) beserta variannya (Variants) dengan fitur pelacakan stok dan 
harga secara real-time.

1. How to Run the Application
   Aplikasi ini menggunakan database in-memory H2, sehingga Anda tidak perlu menginstal database eksternal untuk menjalankannya.

Prasyarat:
  - Java JDK 17 atau versi terbaru. 
  - Maven (sudah termasuk dalam wrapper ./mvnw).

Langkah-langkah:
  1. Clone repository ini ke komputer Anda. 
  2. Buka terminal/command prompt di direktori proyek. 
  3. Jalankan perintah berikut: ./mvnw spring-boot:run
  4. Aplikasi akan aktif di http://localhost:8080
  5. H2 Console (GUI Database) dapat diakses di http://localhost:8080/h2-console dengan:
     - JDBC URL: jdbc:h2:mem:testdb 
     - User: sa 
     - Password: (kosongkan)
     - Data dummy akan otomatis terinput karena saya sudah cantumkan data.sql di resource
     
2. Design Decisions (Keputusan Desain)
   - Relasi Item-Variant: Produk menggunakan struktur One-to-Many. Stok dan harga ditempatkan pada level Variant karena 
     secara bisnis, setiap varian (misal: beda ukuran/warna) memiliki jumlah stok fisik dan harga yang bisa berbeda.
   - Pencegahan Out-of-Stock: Validasi stok dilakukan di layer Service dengan anotasi @Transactional. 
     Jika permintaan beli melebihi stok tersedia, sistem akan melempar exception dan membatalkan transaksi.
   - Error Handling: Menggunakan ResourceNotFoundException kustom untuk menangani kasus ID yang tidak ditemukan, 
     sehingga memberikan respon HTTP status yang tepat (404).
   - Update Logic (PUT): Menggunakan pendekatan sync/merge sederhana pada varian untuk memastikan data di database 
     selalu sinkron dengan input pengguna tanpa merusak integritas data produk utama

3. API Endpoint Examples
      Manajemen Produk (CRUD)
       - Get All Items: GET /api/warehouse/items 
       - Create Item & Variants: POST /api/warehouse/items
         {
           "name": "Jaket Hoodie",
           "description": "Bahan fleece tebal",
           "variants": [
                       { "name": "Hitam - L", "price": 150000, "stock": 10 },
                       { "name": "Navy - M", "price": 145000, "stock": 5 }
                       ]
         }
       - Update Item: PUT /api/warehouse/items/{id}
       - Delete Item: DELETE /api/warehouse/items/{id}

4. Transaksi Stok
   - Proses Penjualan: POST /api/warehouse/sell/{variantId}?qty=2 
   - Sistem akan mengurangi stok varian sebanyak 2. Jika stok tidak cukup, akan muncul pesan error.