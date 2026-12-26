# Brief Teknis untuk Penulisan Laporan

Dokumen ini dibuat sebagai bahan mentah untuk AI/penulis laporan. Tujuannya
agar laporan yang dihasilkan akurat, sesuai kode yang ada, dan menyorot
poin-poin teknis yang biasanya bernilai tinggi pada penilaian project OOP.

> Aturan penting untuk penulis laporan:
> - Jangan mengarang fitur, angka pengujian, atau teknologi yang tidak ada di
>   dokumen ini.
> - Semua nama class, method, tabel, dan aturan bisnis di bawah ini sudah
>   dicek langsung dari source code.
> - Gunakan bahasa Indonesia formal untuk narasi laporan.
> - Istilah teknis (class, method, SQL) boleh tetap bahasa Inggris.

---

## 1. Identitas Project

- **Judul:** Aplikasi Kasir dan Manajemen Penjualan Komponen Elektronika
- **Mata kuliah:** Pemrograman Berorientasi Objek (OOP)
- **Jenis aplikasi:** Desktop GUI (Java Swing) + database MySQL
- **Arsitektur:** Desktop dua lapis (two-tier): aplikasi Java terhubung
  langsung ke MySQL melalui JDBC
- **Build tool:** Apache Ant (project NetBeans), bukan Maven/Gradle
- **Java:** OpenJDK 27
- **Database:** MySQL 8

## 2. Tech Stack & Tools

| Komponen | Teknologi | Keterangan |
|---|---|---|
| Bahasa | Java | OOP murni, tanpa framework |
| GUI | Java Swing | Form dibuat dengan komponen standar Swing |
| Database | MySQL 8 | Skema, view, stored procedure, data awal ada di `init.sql` |
| Koneksi DB | JDBC + MySQL Connector/J 26.10.0 | Driver ada di `lib/` dan `dist/lib/` |
| Build | Apache Ant | `ant clean jar` menghasilkan `dist/Final_Project.jar` |
| IDE | NetBeans | Struktur project NetBeans, tetapi aplikasi bisa di-build lewat Ant |
| Konfigurasi | `.env` / env var / system property | Kredensial DB tidak ditulis di source code |

**Poin nilai:** menyebut bahwa kredensial database tidak hard-code di kode,
melainkan dibaca berurutan dari system property, environment variable, file
`.env`, lalu default (`Koneksi.java`).

---

## 3. Struktur Folder & Tanggung Jawab Class

```
src/pkgfinal/project/
  FinalProject.java      main class, memasang Look & Feel Nimbus, buka FormLogin
  Koneksi.java           koneksi JDBC + pembaca konfigurasi .env
  Session.java           menyimpan pengguna yang sedang login (in-memory)
  PasswordUtil.java      hash SHA-256 dan pencocokan password
  Util.java              format rupiah/tanggal, validasi email/telepon, aturan harga grosir
  Struk.java             pembuat teks struk penjualan
  FormLogin.java         form login
  FormMain.java          menu utama dengan pembatasan menu berdasarkan role
  FormKasir.java         transaksi penjualan (keranjang, aturan grosir, simpan, struk)
  FormPenjualan.java     riwayat transaksi, detail, selesai, batal
  FormLaporan.java       laporan penjualan
  FormKategori.java      CRUD kategori
  FormSupplier.java      CRUD supplier
  FormPelanggan.java     CRUD pelanggan
  FormProduk.java        CRUD produk
  FormPengguna.java      CRUD pengguna (akun login)
  dao/                   Data Access Object per tabel + LaporanDao + DaoUtil
  model/                 class model data (POJO)
init.sql                 skema database, stored procedure, view, data awal
README.md                panduan setup dan menjalankan aplikasi
```

### Pola arsitektur

Lapisan aplikasi mengikuti pola **MVC sederhana + DAO**:

1. **Model** (`model/`): class data (`Produk`, `Pelanggan`, `Penjualan`,
   `DetailPenjualan`, `Pengguna`, `Kategori`, `Supplier`, `ItemKeranjang`,
   serta abstract class `Orang`).
2. **DAO** (`dao/`): seluruh query SQL dan validasi data ada di sini
   (`ProdukDao`, `PelangganDao`, `PenjualanDao`, `LaporanDao`, `PenggunaDao`,
   `KategoriDao`, `SupplierDao`).
3. **View/Controller Swing** (`Form*.java`): menangani interaksi pengguna dan
   memanggil DAO; tidak berisi query SQL langsung.
4. **Utilitas**: `Koneksi`, `Session`, `PasswordUtil`, `Util`, `Struk`.

**Poin nilai:** pemisahan tanggung jawab (separation of concerns) jelas,
query SQL terkumpul di DAO dan tidak tersebar di form.

---

## 4. Konsep OOP yang Dipakai (Highlight Nilai Tinggi)

### 4.1 Inheritance (Pewarisan)
- `Orang` adalah abstract class dengan atribut `nama`, `noTelepon`, `email`,
  `alamat`.
- `Pelanggan extends Orang`, `Supplier extends Orang`, dan
  `Pengguna extends Orang`.
- `Pengguna` menambahkan `idPengguna`, `username`, `password`, `role`,
  `status`.

### 4.2 Encapsulation (Enkapsulasi)
- Semua atribut model bersifat `private` dan diakses lewat getter/setter.
- Method validasi dan query disembunyikan sebagai `private` di DAO.

### 4.3 Abstraction & Polymorphism
- `Orang` abstract class, objek `Pelanggan`/`Supplier`/`Pengguna` di-override
  `toString()` untuk tampilan combo box.
- Model `Produk` di-bind ke `JComboBox`/`JTable` melalui getter.

### 4.4 Composition / Association
- `Penjualan` berelasi ke `Pelanggan` dan `Pengguna` (disimpan sebagai id dan
  nama untuk tampilan).
- `Penjualan` memiliki banyak `DetailPenjualan`.
- `ItemKeranjang` adalah objek keranjang sementara sebelum transaksi disimpan.

### 4.5 Exception Handling & Defensive Programming
- Validasi input bisnis melempar `IllegalArgumentException` dengan pesan
  berbahasa Indonesia; form menangkapnya dan menampilkan `JOptionPane`.
- Error database ditangkap sebagai `SQLException` dan diterjemahkan oleh
  `DaoUtil` (`isForeignKeyViolation` untuk kode 1451/1452, `isDuplicate` untuk
  kode 1062) menjadi pesan yang mudah dipahami pengguna.
- Semua koneksi, `PreparedStatement`, dan `ResultSet` ditutup memakai
  **try-with-resources** sehingga tidak ada resource leak.

**Poin nilai:** sebutkan penggunaan `PreparedStatement` di seluruh query
(parameter binding `?`) sehingga aplikasi aman dari SQL Injection.

---

## 5. Desain Database (`init.sql`)

### 5.1 Daftar tabel

| Tabel | Primary Key | Kolom penting | Relasi |
|---|---|---|---|
| `kategori` | `id_kategori` | `nama_kategori`, `deskripsi` | 1 ke banyak `produk` |
| `supplier` | `id_supplier` | `nama_supplier`, kontak, alamat | 1 ke banyak `produk` |
| `pelanggan` | `id_pelanggan` | `nama_pelanggan`, kontak, alamat | 1 ke banyak `penjualan` (opsional) |
| `produk` | `id_produk` | `id_kategori`, `id_supplier`, `harga`, `stok` | FK ke `kategori` dan `supplier` |
| `pengguna` | `id_pengguna` | `username` UNIQUE, `PASSWORD`, `ROLE`, `STATUS` | 1 ke banyak `penjualan` |
| `penjualan` | `id_penjualan` | `id_pelanggan` (nullable), `id_pengguna`, `tanggal_penjualan`, `jenis_transaksi`, `total_harga`, `metode_pembayaran`, `status_penjualan` | FK ke `pelanggan` dan `pengguna` |
| `detail_penjualan` | `id_detail` | `id_penjualan`, `id_produk`, `jumlah`, `harga_satuan`, `subtotal` | FK ke `penjualan` (ON DELETE CASCADE) dan `produk` |

### 5.2 Integritas data di database
- **FOREIGN KEY**:
  - `produk` → `kategori`, `supplier` (`ON DELETE RESTRICT`)
  - `penjualan` → `pelanggan`, `pengguna` (`ON DELETE RESTRICT`)
  - `detail_penjualan` → `penjualan` (`ON DELETE CASCADE`), `produk`
    (`ON DELETE RESTRICT`)
- **CHECK constraint**:
  - `harga >= 0`, `stok >= 0`
  - `total_harga >= 0`
  - `jumlah > 0`
- **ENUM**:
  - `pengguna.ROLE` = `Admin` / `Kasir`
  - `pengguna.STATUS` = `Aktif` / `Nonaktif`
  - `penjualan.jenis_transaksi` = `Eceran` / `Grosir` (default `Eceran`)
  - `penjualan.status_penjualan` = `Diproses` / `Selesai` / `Dibatalkan`
    (default `Diproses`)
- **UNIQUE**: `pengguna.username`

**Poin nilai:** menjelaskan bahwa aturan integritas tidak hanya di Java,
tetapi juga ditegakkan di level database (FK, CHECK, ENUM, UNIQUE).

### 5.3 Stored Procedure `tambah_produk_penjualan`
Procedure menerima `(p_id_penjualan, p_id_produk, p_jumlah)` dan melakukan:

1. Validasi jumlah > 0.
2. Mengunci baris `penjualan` dengan `SELECT ... FOR UPDATE` (status dan
   jenis transaksi).
3. Validasi transaksi ada dan statusnya `Diproses`.
4. Jika jenis transaksi `Grosir`, menolak jumlah < 5 pcs.
5. Mengunci baris `produk` dengan `SELECT ... FOR UPDATE`, mengambil `stok`
   dan `harga`.
6. Validasi produk ada dan stok mencukupi.
7. Jika `Grosir`, mengalikan harga dengan `0.90` (diskon 10%, dibulatkan 2
   desimal).
8. `INSERT` ke `detail_penjualan` (harga satuan dan subtotal dihitung di
   database).
9. Mengurangi `produk.stok`.
10. Menghitung ulang `penjualan.total_harga` dari `SUM(subtotal)` seluruh
    detail transaksi tersebut.

Procedure ini **tidak** memiliki `START TRANSACTION`/`COMMIT` sendiri.
Transaksi database dikendalikan oleh `PenjualanDao.createSale` lewat JDBC
(`setAutoCommit(false)`, `commit()`, `rollback()`), sehingga beberapa item
produk dalam satu transaksi bersifat **atomik**: kalau satu item gagal
(misalnya stok kurang), seluruh item yang sudah diproses di-rollback.

**Poin nilai (sangat kuat):**
- Penghitungan harga dan stok dilakukan di database, bukan hanya di tampilan,
  sehingga tidak bisa dimanipulasi dari UI.
- Menggunakan `FOR UPDATE` (row-level lock) untuk mencegah race condition stok
  ketika ada dua transaksi bersamaan.
- Transaksi JDBC + stored procedure membuktikan pemahaman transaksi ACID.
- Urutan lock konsisten (transaksi dulu, lalu produk) untuk mengurangi risiko
  deadlock.

### 5.4 View
- `view_produk`: join `produk` dengan `kategori` dan `supplier`.
- `view_penjualan`: join `penjualan` dengan `pelanggan` dan `pengguna`.
- Keduanya dibuat dengan `SQL SECURITY INVOKER`.
- Aplikasi saat ini memakai query JOIN langsung di DAO (hasilnya setara
  dengan view); view tetap disediakan di database sebagai dokumentasi dan
  alternatif query.

### 5.5 Data awal (seed)
- 7 kategori, 5 supplier, 10 produk, 5 pelanggan, 2 pengguna.
- Akun demo: `admin / admin123` (Admin) dan `kasir / kasir123` (Kasir).
- 5 transaksi contoh dengan detailnya:
  - #1 Eceran, Selesai, 170.000
  - #2 Eceran, Selesai, 75.000
  - #3 Eceran, Selesai, 63.000
  - #4 Eceran, Selesai, 90.000
  - #5 Grosir, Diproses, 108.000 (10 pcs Modul Relay x 10.800)
- Password seed dibuat dengan `SHA2('...', 256)` di SQL, sama dengan hash
  SHA-256 di Java.

---

## 6. Aturan Bisnis Utama (Wajib Masuk Laporan)

### 6.1 Autentikasi & Otorisasi
- Login memakai `username` dan `password`.
- Password disimpan sebagai hash **SHA-256** (kolom `PASSWORD`), bukan teks
  biasa. Java membandingkan lewat `PasswordUtil.matches` (hash input lalu
  dibandingkan dengan hash tersimpan).
- Akun berstatus `Nonaktif` tidak boleh login.
- Pembatasan menu di `FormMain`: hanya Admin yang dapat membuka menu
  Kategori, Produk, Supplier, dan Pengguna. Untuk Kasir, tombol tersebut
  dinonaktifkan.
- Pembatalan transaksi di `FormPenjualan` dicek `Session.isAdmin()`; Kasir
  mendapat pesan "Hanya Admin yang dapat membatalkan transaksi."
- `PenggunaDao` mencegah aksi berbahaya: Admin aktif terakhir tidak boleh
  dihapus, dinonaktifkan, atau diubah role-nya; pengguna yang masih punya
  riwayat transaksi tidak boleh dihapus (harus dinonaktifkan).
- `FormPengguna` mencegah pengguna menghapus atau menonaktifkan akunnya
  sendiri.

### 6.2 Siklus hidup transaksi penjualan
- Transaksi baru selalu berstatus **`Diproses`**.
- Saat transaksi disimpan (`PenjualanDao.createSale`):
  - baris `penjualan` dibuat dengan `total_harga = 0`;
  - tiap item diproses lewat stored procedure `tambah_produk_penjualan`;
  - stok langsung berkurang;
  - total akhir dihitung dari detail.
- **`Diproses` → `Selesai`** lewat `completeSale`: hanya mengubah status,
  tidak mengubah stok (stok sudah berkurang saat transaksi dibuat).
- **`Diproses` → `Dibatalkan`** lewat `cancelSale` (khusus Admin): status
  diubah dan stok seluruh produk pada detail transaksi dikembalikan.
  `cancelSale` memakai transaksi JDBC dan `SELECT ... FOR UPDATE` pada baris
  penjualan.
- Transaksi `Selesai` tidak bisa dibatalkan; transaksi `Dibatalkan` tidak
  bisa diselesaikan (validasi di form dan DAO/condition `WHERE`).

### 6.3 Aturan Eceran vs Grosir (fitur pembeda)
- **Eceran**: harga satuan normal, jumlah berapa pun.
- **Grosir**:
  - minimal **5 pcs per produk** dalam transaksi;
  - harga satuan mendapat diskon 10% (`harga × 0,90`, dibulatkan 2 desimal);
  - kalau memilih Grosir, semua produk di transaksi wajib memenuhi minimal 5
    pcs (tidak boleh campur produk di bawah 5 pcs dalam satu transaksi
    Grosir);
  - produk dengan jumlah di bawah 5 pcs ditolak saat ditambahkan ke keranjang;
  - keranjang Eceran yang berisi produk < 5 pcs tidak bisa langsung diganti
    ke Grosir (combo dikembalikan ke Eceran dengan pesan validasi).
- Konstanta di Java: `Util.MIN_WHOLESALE_QUANTITY = 5` dan
  `WHOLESALE_DISCOUNT_RATE = 0.90`.
- Aturan yang sama ditulis ulang di stored procedure SQL (`0.90` dan angka
  `5`) sebagai lapisan pertahanan terakhir.
- `Util.calculateUnitPrice` dan `Util.calculateSubtotal` dipakai FormKasir
  untuk menampilkan perkiraan harga di keranjang, sehingga tampilan dan
  database konsisten.
- `FormKasir` memakai `BigDecimal` (bukan `double`) untuk semua perhitungan
  uang agar tidak ada error pembulatan floating point.

**Contoh hitungan yang bisa dimasukkan ke laporan:**
- Arduino Uno R3 Rp 85.000
  - Eceran: Rp 85.000/pcs
  - Grosir: Rp 76.500/pcs (85.000 × 0,90)
- Transaksi Grosir: 5 Arduino × 76.500 = 382.500; 5 Resistor × 450 = 2.250;
  total 384.750.
- Transaksi Eceran: 2 Arduino × 85.000 = 170.000.

### 6.4 Laporan penjualan
`LaporanDao` menyediakan tiga query:
1. `getSummary`: jumlah transaksi, total pendapatan (`SUM`), rata-rata
   pendapatan (`AVG`) dari transaksi berstatus **`Selesai`**.
2. `getBestSellingProducts`: produk terlaris berdasarkan `SUM(jumlah)` dan
   total penjualan, diurutkan dari terjual terbanyak, hanya transaksi
   `Selesai`.
3. `getMonthlySales`: rekap per bulan (`DATE_FORMAT '%Y-%m'`), jumlah
   transaksi dan total pendapatan, hanya transaksi `Selesai`.
- Rentang tanggal inklusif: query memakai `tanggal_penjualan >= awal hari`
  dan `< awal hari berikutnya` sehingga transaksi di tanggal akhir ikut
  terhitung.
- Transaksi `Diproses` dan `Dibatalkan` **tidak** dihitung dalam ringkasan
  pendapatan (namun tetap tampil di daftar transaksi).
- `FormLaporan` menampilkan tiga tabel: daftar transaksi (dengan kolom Jenis,
  Kasir, Metode, Total, Status), produk terlaris, dan penjualan per bulan,
  ditambah label ringkasan.

### 6.5 Pola harga & format
- Format rupiah: `Rp 85.000` (pemisah ribuan titik, desimal koma) melalui
  `Util.formatRupiah`.
- Format tanggal input: `yyyy-MM-dd`; tanggal tampil: `dd-MM-yyyy HH:mm`.
- Metode pembayaran tersedia: Tunai, Transfer Bank, QRIS, Kartu Debit.
- Pelanggan opsional; jika tidak dipilih, transaksi memakai label "Umum"
  dan `id_pelanggan = NULL` (ditangani `LEFT JOIN` di query).

---

## 7. Alur Program (untuk BAB Implementasi / Flowchart)

1. `FinalProject.main()` memasang Look & Feel Nimbus lalu membuka
   `FormLogin`.
2. Pengguna login → `PenggunaDao.findByUsername` mengambil data → password
   dicek dengan `PasswordUtil.matches` → status dicek `Aktif` →
   `Session.login(user)` → `FormMain` terbuka.
3. `FormMain` menyesuaikan menu berdasarkan role (`Session.isAdmin()`).
4. **Kasir**: `FormKasir` memuat pelanggan dan produk (dengan pencarian
   `LIKE` nama/merek/kategori). Pengguna memilih jenis transaksi, menambah
   produk ke keranjang (validasi stok dan minimal grosir), lalu klik Simpan.
   `FormKasir` meminta konfirmasi, memanggil `PenjualanDao.createSale`,
   membersihkan keranjang, memuat ulang produk (stok terbaru), dan
   menampilkan struk dari `Struk.build` + `findDetails`.
5. **Data Penjualan**: `FormPenjualan` memuat data dengan filter status dan
   rentang tanggal. Klik baris menampilkan detail produk. Tombol Tandai
   Selesai memanggil `completeSale`; tombol Batalkan (cek Admin) memanggil
   `cancelSale`.
6. **Laporan**: `FormLaporan` memvalidasi tanggal, lalu memuat daftar
   transaksi, produk terlaris, rekap bulanan, dan ringkasan pendapatan.
7. **Data Master**: `FormKategori`, `FormSupplier`, `FormPelanggan`,
   `FormProduk`, `FormPengguna` melakukan CRUD lewat DAO masing-masing.
   Error FK (mis. hapus kategori yang masih dipakai produk) diterjemahkan
   menjadi pesan yang jelas.
8. Logout memanggil `Session.logout()` dan membuka `FormLogin` kembali.

---

## 8. Validasi & Keamanan (Highlight)

- **Validasi di sisi server/DAO**, bukan hanya di form:
  - `ProdukDao`: nama wajib, maks. 150 karakter, kategori & supplier > 0,
    harga > 0, stok ≥ 0.
  - `PelangganDao` / `SupplierDao`: nama wajib, maks. 100 karakter, validasi
    format email dan nomor telepon, normalisasi `null` untuk field kosong.
  - `PenggunaDao`: username 3–50 karakter dan hanya `a-z0-9._-`, role dan
    status harus nilai valid, password minimal 6 karakter dan maks. 100.
  - `PenjualanDao`: keranjang tidak kosong, jenis transaksi valid, metode
    pembayaran tidak kosong, sesi pengguna valid, jumlah item > 0, aturan
    minimal grosir.
- **PreparedStatement** di semua query dengan parameter → mencegah SQL
  Injection.
- **Hash password SHA-256** → password tidak disimpan plaintext, dan form
  pengguna memakai `JPasswordField`.
- **Role-based UI** di `FormMain` dan pengecekan Admin di pembatalan
  transaksi.
- **Transaksi database** untuk operasi multi-langkah (`createSale`,
  `cancelSale`) dengan rollback saat gagal.
- **Audit-like state**: status transaksi tidak pernah dihapus; perubahan
  status tersimpan sebagai `Diproses` / `Selesai` / `Dibatalkan`.

### Catatan jujur untuk bab "Keterbatasan / Saran Pengembangan"
Sebutkan ini di laporan sebagai bahan evaluasi (justru menunjukkan pemahaman):
- Hash password masih SHA-256 tanpa salt; untuk produksi disarankan
  bcrypt/Argon2.
- Otorisasi menu masih berbasis UI; pembatasan akses data di server/database
  (mis. trigger/role DB) belum ada.
- `Session` hanya disimpan di memori aplikasi (belum ada timeout sesi).
- Aplikasi terhubung langsung ke MySQL (two-tier); untuk skala besar bisa
  dikembangkan ke arsitektur three-tier dengan API.
- Belum ada automated unit test permanen di repository; pengujian dilakukan
  secara manual dan uji integrasi JDBC selama pengembangan.
- Belum ada fitur cetak struk ke printer (struk hanya ditampilkan di dialog
  teks) atau ekspor laporan ke PDF/Excel.
- View database sudah tersedia tetapi DAO masih memakai query JOIN langsung.

---

## 9. Bukti/Checklist Pengujian yang Sudah Diverifikasi

Gunakan tabel ini sebagai dasar bab Pengujian. Semua skenario di bawah sudah
pernah dijalankan pada database uji `projek_oop_test` dan lulus.

| No | Skenario | Hasil yang Diharapkan |
|---|---|---|
| 1 | Build `ant clean jar` | BUILD SUCCESSFUL, menghasilkan `dist/Final_Project.jar` |
| 2 | Login `admin/admin123` | Berhasil, role Admin, semua menu aktif |
| 3 | Login `kasir/kasir123` | Berhasil, role Kasir, menu master nonaktif |
| 4 | Login password salah | Ditolak, pesan "Username atau password salah" |
| 5 | Login akun `Nonaktif` | Ditolak, pesan akun nonaktif |
| 6 | Simpan transaksi Eceran 1 pcs | Berhasil, total harga normal, stok berkurang 1 |
| 7 | Simpan transaksi Grosir qty 4 | Ditolak, pesan minimal 5 pcs per produk |
| 8 | Simpan transaksi Grosir qty 5 | Berhasil, harga satuan diskon 10%, total sesuai |
| 9 | Ubah combo ke Grosir saat keranjang berisi qty < 5 | Ditolak, combo kembali ke Eceran |
| 10 | Transaksi multi-item dengan satu item stok kurang | Gagal total, transaksi dan stok di-rollback |
| 11 | Tandai transaksi `Diproses` menjadi `Selesai` | Status berubah, stok tidak berubah |
| 12 | Batalkan transaksi oleh Admin | Status `Dibatalkan`, stok seluruh item kembali |
| 13 | Batalkan transaksi oleh Kasir | Ditolak, pesan hanya Admin |
| 14 | Selesaikan transaksi yang sudah `Selesai`/`Dibatalkan` | Ditolak |
| 15 | Laporan rentang tanggal | Ringkasan hanya menghitung transaksi `Selesai`; daftar transaksi tetap menampilkan semua status |
| 16 | Hapus kategori/supplier yang dipakai produk | Ditolak dengan pesan jelas (FK) |
| 17 | Hapus pengguna yang punya riwayat transaksi | Ditolak, disarankan nonaktifkan |
| 18 | Hapus/ubah Admin aktif terakhir | Ditolak |
| 19 | Cek konsistensi `.form` dan `.java` | Semua komponen dan event handler sinkron |
| 20 | Buka FormKasir, FormPenjualan, FormLaporan | Semua terbuka tanpa error |

---

## 10. Saran Struktur Laporan (BAB 1–5)

Gunakan kerangka berikut dan tempatkan highlight di bagian yang ditandai.

### BAB 1 Pendahuluan
- Latar belakang: kebutuhan pencatatan penjualan komponen elektronika dan
  pengelolaan data master.
- Rumusan masalah: pencatatan manual rawan selisih stok, sulit membuat
  laporan, dan tidak ada pembatasan akses.
- Tujuan: membangun aplikasi desktop kasir + manajemen penjualan dengan
  pembagian role dan laporan.
- Batasan: aplikasi desktop, database MySQL, single toko, belum ada cetak
  printer/ekspor.

### BAB 2 Landasan Teori
- OOP: encapsulation, inheritance, abstraction, polymorphism.
- Pola DAO dan MVC.
- Java Swing, JDBC, MySQL.
- Transaksi database (ACID), stored procedure, row-level locking
  (`FOR UPDATE`), foreign key, constraint.
- Hash password SHA-256.
- **Highlight:** jelaskan kenapa transaksi database diperlukan untuk
  konsistensi stok.

### BAB 3 Analisis & Perancangan
- Kebutuhan fungsional (use case): login, kelola master, transaksi kasir,
  riwayat, laporan, logout.
- Kebutuhan non-fungsional: keamanan password, validasi input, konsistensi
  stok, kesederhanaan penggunaan.
- Actor: Admin dan Kasir (tabel hak akses).
- **ERD** dari 7 tabel di bagian 5.1 (cantumkan PK, FK, kardinalitas).
- **Class diagram**: abstract `Orang` → `Pelanggan`/`Supplier`/`Pengguna`;
  class model lain; DAO dan Form.
- **Use case diagram**.
- **Flowchart** alur transaksi kasir (bagian 7) dan alur pembatalan.
- **Rancangan UI**: screenshot tiap form.
- **Rancangan aturan harga grosir** dan validasinya.

### BAB 4 Implementasi
- Penjelasan struktur package dan tanggung jawab class (bagian 3).
- Potongan kode penting yang layak ditampilkan:
  - abstract class `Orang` dan turunannya;
  - `Koneksi` membaca `.env` (tanpa hard-code kredensial);
  - `PasswordUtil.hash/matches`;
  - `Session` dan pengecekan `isAdmin`;
  - `PenjualanDao.createSale` (transaksi JDBC, `setAutoCommit(false)`,
    commit/rollback, pemanggilan `CallableStatement`);
  - `PenjualanDao.cancelSale` (rollback stok);
  - stored procedure `tambah_produk_penjualan` (validasi, `FOR UPDATE`,
    aturan grosir, update stok, hitung ulang total);
  - validasi DAO dan penanganan error FK/duplikat (`DaoUtil`);
  - `Util.calculateUnitPrice` dengan `BigDecimal`.
- Penjelasan alur form (bagian 7).
- Penjelasan `.form` NetBeans: Form dirancang dengan komponen Swing standar
  dan event handler sinkron dengan kode Java.

### BAB 5 Pengujian & Kesimpulan
- Tabel pengujian (bagian 9), lengkapi dengan screenshot hasil.
- Pembahasan hasil: semua fungsi utama berjalan, aturan grosir dan stok
  konsisten antara tampilan dan database.
- Kesimpulan: aplikasi memenuhi tujuan; OOP, DAO, transaksi database, dan
  validasi diterapkan.
- Saran: bcrypt, test otomatis, ekspor laporan, pemisahan sesi/login,
  arsitektur three-tier.

---

## 11. Poin yang Paling Layak Di-highlight (Ringkasan Nilai)

Kalau laporan hanya punya ruang terbatas, pastikan poin-poin ini paling
menonjol:

1. **OOP nyata**: abstract class `Orang` + pewarisan `Pelanggan`,
   `Supplier`, `Pengguna`, encapsulation di model, override `toString()`.
2. **Pola DAO**: semua akses SQL terpusat di package `dao`, form tidak
   mengandung query.
3. **Transaksi ACID**: `createSale` membungkus insert penjualan + beberapa
   pemanggilan stored procedure dalam satu transaksi JDBC dengan rollback.
4. **Stored procedure + `FOR UPDATE`**: validasi stok, pengurangan stok, dan
   perhitungan total dilakukan atomik di database (aman dari race condition
   dan manipulasi UI).
5. **Aturan bisnis Grosir yang konsisten di tiga lapis**: FormKasir
   (preview/validasi UX), `PenjualanDao` (validasi), stored procedure
   (penegakan akhir). Minimal 5 pcs per produk dan diskon 10% per item.
6. **Integritas data database**: foreign key, CHECK, ENUM, UNIQUE.
7. **Keamanan**: SHA-256 password, `PreparedStatement` di semua query
   (anti SQL Injection), pembatasan role Admin/Kasir, proteksi Admin aktif
   terakhir.
8. **Penanganan error ramah pengguna**: error MySQL FK/duplikat
   diterjemahkan ke pesan Indonesia; try-with-resources mencegah koneksi
   bocor.
9. **Uang memakai `BigDecimal`**, tanggal memakai `java.time`
   (`LocalDate`, `LocalDateTime`), bukan `double`/`Date` lama.
10. **Konfigurasi tanpa hard-code rahasia**: kredensial via `.env`/env var
    dan `.env` di-ignore git (ada `.env.example`).
11. **Laporan hanya menghitung transaksi `Selesai`** dan memakai rentang
    tanggal yang benar (`< awal hari berikutnya`).
12. **UI berbahasa Indonesia** dan alur kasir lengkap: pilih produk, atur
    jumlah, keranjang, struk, riwayat, pembatalan.

---

## 12. Catatan Teknis yang Harus Dihindari dalam Laporan

- Jangan klaim ada enkripsi password; yang ada hanya **hash SHA-256**.
- Jangan klaim ada REST API, mobile app, atau microservice; ini desktop
  two-tier.
- Jangan klaim laporan memakai view database; DAO memakai query JOIN langsung,
  meskipun view tersedia.
- Jangan klaim harga grosir dihitung di Java saja; perhitungan final ada di
  stored procedure, Java hanya untuk tampilan keranjang.
- Jangan klaim ada automated test suite di repo; pengujian dilakukan manual
  dan uji integrasi JDBC.
- Jangan sebut `pelanggan.nik`; kolom itu sudah tidak ada di skema.
