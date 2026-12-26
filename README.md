# Aplikasi Kasir dan Manajemen Penjualan Komponen Elektronika

Project akhir mata kuliah OOP. Aplikasi desktop Java Swing untuk mencatat penjualan komponen elektronika, mengelola data master, dan melihat laporan penjualan. Database-nya MySQL.

Project ini berupa project NetBeans biasa (Ant), bukan Maven/Gradle.

## Isi aplikasi

- Login dengan dua role: Admin dan Kasir.
- Data master: kategori, supplier, produk, pelanggan, dan pengguna.
- Kasir: pilih jenis transaksi (Eceran/Grosir) dan pelanggan (boleh kosong), cari produk, tambah ke keranjang, simpan transaksi, lalu tampilkan struk.
- Data penjualan: filter status dan rentang tanggal, lihat detail item, tandai transaksi selesai, batalkan transaksi.
- Laporan: daftar transaksi, jumlah transaksi, total dan rata-rata pendapatan, produk terlaris, penjualan per bulan.

Transaksi baru berstatus `Diproses` dan stok langsung berkurang saat disimpan. Stok baru dikembalikan kalau transaksi dibatalkan. Status `Selesai` hanya mengubah status, tidak menyentuh stok. Pembatalan hanya bisa dilakukan oleh Admin.

Aturan jenis transaksi:

- `Eceran`: harga satuan normal, jumlah berapa pun.
- `Grosir`: minimal **5 pcs per produk**, lalu harga satuan diskon 10% (harga normal x 0.90, dibulatkan 2 desimal).

Kalau memilih Grosir, produk dengan jumlah di bawah 5 pcs ditolak saat ditambahkan dan transaksi tidak bisa disimpan. Keranjang Eceran yang berisi produk di bawah 5 pcs juga tidak bisa langsung diganti ke Grosir. Aturan ini dicek di form, di `PenjualanDao.createSale`, dan di stored procedure `tambah_produk_penjualan`.

Harga grosir dihitung di stored procedure supaya tidak bisa dimanipulasi dari tampilan. `Util.calculateUnitPrice` memakai rumus yang sama untuk menampilkan perkiraan harga di keranjang.

## Kebutuhan

- JDK dan Ant (atau buka project lewat NetBeans).
- MySQL 8.
- MySQL Connector/J. File jar-nya ada di `lib/`, tetapi `nbproject/project.properties` masih menunjuk path di luar folder project (`../../../../../../Java/libraries/mysql-connector-j-26.10.0.jar`). Kalau build gagal karena driver tidak ketemu, arahkan path `file.reference.mysql-connector-j-26.10.0.jar` ke `lib/mysql-connector-j-26.10.0.jar` atau path jar di komputermu.

## Setup database

Jalankan `init.sql`:

```bash
mysql -u root -p < init.sql
```

Perhatian: script ini menghapus database `projek_oop` lalu membuatnya ulang, jadi semua data lama di database tersebut akan hilang.

Akun demo dari seed:

| Username | Password   | Role  |
|----------|------------|-------|
| `admin`  | `admin123` | Admin |
| `kasir`  | `kasir123` | Kasir |

Password disimpan sebagai hash SHA-256.

## Konfigurasi koneksi

Koneksi membaca nilai berikut secara berurutan: system property, environment variable, file `.env` di working directory, lalu nilai default.

| Key           | Default                                      |
|---------------|----------------------------------------------|
| `DB_URL`      | `jdbc:mysql://localhost:3306/projek_oop`     |
| `DB_USER`     | `root`                                       |
| `DB_PASSWORD` | kosong                                       |

Contoh `.env`:

```env
DB_URL=jdbc:mysql://localhost:3306/projek_oop
DB_USER=root
DB_PASSWORD=
```

`.env` sudah masuk `.gitignore`; contohnya ada di `.env.example`.

## Build dan jalankan

Lewat Ant dari root project:

```bash
ant clean jar
java -jar dist/Final_Project.jar
```

Atau langsung dari NetBeans. Jangan lupa jalankan dari root project supaya file `.env` terbaca.

## Struktur singkat

```
src/pkgfinal/project/
  FinalProject.java     main class
  Koneksi.java          koneksi JDBC dan pembaca .env
  Session.java          user yang sedang login
  PasswordUtil.java     hash dan cek password
  Util.java             format rupiah, tanggal, validasi sederhana
  Struk.java            teks struk penjualan
  Form*.java            frame Swing
  dao/                  akses database
  model/                class data
init.sql                skema, stored procedure, dan data awal
nbproject/              konfigurasi project NetBeans
```

Aturan yang perlu diketahui kalau mau mengubah kode:

- Nama field dan getter/setter di `model/` memakai bahasa Indonesia; bagian lain memakai identifier bahasa Inggris. Teks UI tetap bahasa Indonesia.
- Penjualan dibuat lewat `PenjualanDao.createSale`. Prosesnya memakai transaksi JDBC dan stored procedure `tambah_produk_penjualan`, jadi pengecekan stok dan pengurangan stok terjadi di database, bukan cuma di form.
- Laporan hanya menghitung penjualan berstatus `Selesai`.
- Kalau mau mengubah minimal atau persentase diskon grosir, ubah `MIN_WHOLESALE_QUANTITY` / `WHOLESALE_DISCOUNT_RATE` di `Util.java` dan angka `5` / `0.90` di stored procedure pada `init.sql`.
- Database punya view `view_produk` dan `view_penjualan`; aplikasi tetap memakai query JOIN langsung di DAO.
- Validasi input penting ada di DAO. Validasi di form hanya untuk pesan ke pengguna.
