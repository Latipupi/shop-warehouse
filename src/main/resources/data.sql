-- Tambah Data Item (Produk Utama)
INSERT INTO item (name, description) VALUES ('Sepatu Running Pro', 'Sepatu lari kualitas tinggi untuk profesional');
INSERT INTO item (name, description) VALUES ('Kaos Polos Cotton', 'Kaos nyaman bahan katun combed 30s');

-- Item ID 1 (Sepatu)
INSERT INTO variant (item_id, name, price, stock) VALUES (1, 'Ukuran 42 - Biru', 750000, 10);
INSERT INTO variant (item_id, name, price, stock) VALUES (1, 'Ukuran 43 - Biru', 750000, 5);
INSERT INTO variant (item_id, name, price, stock) VALUES (1, 'Ukuran 42 - Hitam', 750000, 0); -- Contoh stok habis

-- Item ID 2 (Kaos)
INSERT INTO variant (item_id, name, price, stock) VALUES (2, 'Size L - Putih', 85000, 25);
INSERT INTO variant (item_id, name, price, stock) VALUES (2, 'Size M - Putih', 85000, 15);