PERCOBAAN 1
Pertanyaan
1. Apakah fungsi tanpa parameter selalu harus bertipe void?
2. Apakah daftar menu pada program kafe dapat ditampilkan tanpa menggunakan fungsi
Menu()? Modifikasi kode program tersebut untuk dapat menampilkan daftar menu
tanpa menggunakan fungsi!
3. Jelaskan keuntungan menggunakan fungsi Menu() dibandingkan menulis semua
perintah penampilan menu langsung di dalam fungsi main.
4. Uraikan secara singkat alur eksekusi program ketika fungsi Menu() dipanggil dari main
(mulai dari program dijalankan sampai daftar menu tampil di layar).

Jawaban : 
1. Tidak. Fungsi tanpa parameter tidak harus bertipe void.
Sebuah fungsi bisa saja mengembalikan nilai meskipun tidak memiliki parameter.

2. Daftar menu dapat ditampilkan langsung di dalam fungsi main() menggunakan System.out.println() tanpa membuat fungsi Menu().

3. Kode lebih terstruktur — fungsi main tidak penuh dengan print menu.

Lebih mudah dikelola — jika menu berubah, cukup mengedit satu fungsi.

Reusable — fungsi Menu() dapat dipanggil berulang kali di berbagai bagian program.

4. -Program dimulai dari fungsi main().
-Di dalam main, baris Menu(); dieksekusi.
-Eksekusi berpindah ke fungsi Menu().
-Fungsi Menu() menampilkan daftar menu ke layar.
-Setelah selesai, eksekusi kembali lagi ke fungsi main() untuk melanjutkan instruksi berikutnya.

PERCOBAAN 2
Pertanyaan
1. Apakah kegunaan parameter di dalam fungsi?
2. Jelaskan mengapa pada percobaan ini fungsi Menu() menggunakan parameter
namaPelanggan dan isMember?
3. Apakah parameter sama dengan variabel? Jelaskan.
4. Jelaskan bagaimana cara kerja parameter isMember pada fungsi Menu(). Apa
perbedaan output ketika isMember bernilai true dan ketika false?
5. Apa yang akan terjadi jika memanggil fungsi Menu() tanpa menyertakan parameter
namaPelanggan dan isMember?
6. Modifikasi kode di atas dengan menambahkan parameter baru kodePromo (String).
Jika kodePromo adalah "DISKON50", tampilkan berikan diskon 50%. Jika kodePromo
adalah "DISKON30", tampilkan berikan diskon 30%. Jika tidak ada kode promo yang
berlaku, tampilkan kode invalid.
7. Berdasarkan fungsi Menu() di atas, jika nama pelanggan adalah "Budi", pelanggan
tersebut member, dan menggunakan kode promo "DISKON30", tuliskan satu baris
perintah pemanggilan fungsi menu yang benar.
8. Menurut Anda, apakah penggunaan parameter namaPelanggan dan isMember
pada fungsi Menu() membuat program lebih mudah dibaca dan dikembangkan
dibandingkan jika nilai-nilai tersebut ditulis langsung di dalam fungsi tanpa parameter?
Jelaskan alasan Anda.

Jawaban :
1. untuk mengirimkan data dari luar fungsi ke dalam fungsi.
Dengan parameter, fungsi dapat menerima nilai yang berbeda-beda setiap kali dipanggil sehingga lebih fleksibel dan tidak bergantung pada nilai yang ditulis secara langsung di dalam fungsi.
2. Fungsi Menu() menggunakan parameter:
namaPelanggan → agar bisa menampilkan nama pelanggan yang sedang dilayani.
isMember → agar fungsi dapat menampilkan informasi diskon khusus jika pelanggan merupakan member.
3. Parameter sedikit mirip dengan variable namun tidak sama, Parameter merupakan variabel khusus yang:
dideklarasikan di dalam tanda kurung fungsi,
digunakan untuk menerima input dari pemanggil fungsi,
nilainya ditentukan saat fungsi dipanggil.
Variabel biasa hanya digunakan di dalam fungsi tanpa nilai dari luar.
4. Jika isMember = true, maka program menampilkan pesan diskon member.
Jika isMember = false, maka pesan tersebut tidak ditampilkan.
Perbedaan output:
true → muncul teks: “Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!”
false → teks tersebut tidak muncul.
5. Akan terjadi error saat kompilasi.
Karena fungsi Menu() didefinisikan membutuhkan dua parameter, Java mewajibkan pemanggilan fungsi melampirkan dua argumen dengan tipe data yang sesuai.
6. Done
7. Karena fungsi sudah dimodifikasi menjadi:
Menu(String namaPelanggan, boolean isMember, String kodePromo)
Maka pemanggilan yang benar adalah:
Menu("Budi", true, "DISKON30");
8. Ya, penggunaan parameter membuat program jauh lebih mudah dibaca, lebih fleksible, lebih rapi dan sebagainya

PERCOBAAN 3
ertanyaan
1. Jelaskan secara singkat kapan suatu fungsi membutuhkan nilai kembalian (return
value) dan kapan fungsi tidak perlu mengembalikan nilai. Berikan minimal satu contoh
dari program kafe pada Percobaan 3 untuk masing-masing kasus.
2. Fungsi hitungTotalHargaNoAbsen saat ini mengembalikan total harga berdasarkan
pilihanMenu dan jumlahPesanan. Sebutkan tipe data nilai kembalian dan dua
buah parameter yang digunakan fungsi tersebut. Jelaskan arti masing-masing
parameter dalam konteks program kafe.
3. Modifikasi kode di atas sehingga fungsi hitungTotalHargaNoAbsen dapat menerima
kodePromo. Jika kodePromo adalah "DISKON50", maka mendapat diskon 50% dari
totalHarga dan tampilkan diskon. Jika kodePromo adalah "DISKON30", maka
mendapat diskon 30% dari totalHarga dan tampilkan diskon. Jika tidak ada kode
promo yang berlaku, tampilkan kode invalid dan tidak ada pengurangan total harga
totalHarga.
4. Modifikasi kode di atas sehingga bisa memilih beberapa jenis menu berbeda serta
menampilkan total keseluruhan pesanan. Bagaimana memodifikasi program sehingga
pengguna dapat: memesan lebih dari satu jenis menu (misalnya menu 1 dan 3
sekaligus), dan menampilkan total keseluruhan pesanan (gabungan dari semua jenis
menu)? 

Jawaban :

1. Fungsi membutuhkan nilai kembalian (return value) ketika fungsi tersebut harus menghasilkan suatu data yang akan dipakai lagi oleh bagian program lain. Hasil dari fungsi dikembalikan ke pemanggilnya agar bisa disimpan, dihitung lagi, atau ditampilkan.
Contoh dari program :
Fungsi hitungTotalHarga16() mengembalikan total harga hasil perhitungan berdasarkan pilihan menu dan banyaknya pesanan. Nilai ini dibutuhkan di fungsi main() untuk ditampilkan sebagai total bayar.

Sebaliknya, fungsi tidak perlu mengembalikan nilai ketika fungsi hanya menjalankan aksi, misalnya menampilkan teks, tanpa perlu menghasilkan data baru. Fungsi seperti ini biasanya menggunakan tipe void.

Contoh dari program :
Fungsi Menu() hanya menampilkan daftar menu dan informasi promo ke layar, sehingga tidak membutuhkan nilai kembalian.

2. Tipe nilai kembalian: int
Karena fungsi mengembalikan total harga dalam bentuk bilangan bulat.

Parameter 1: int pilihanMenu
Parameter ini menunjukkan nomor menu yang dipilih oleh pelanggan (1 sampai 6).
Nilai ini dipakai sebagai index ke dalam array harga.

Parameter 2: int banyakItem
Parameter ini berisi jumlah porsi atau berapa banyak item yang dipesan pelanggan.

3. Done
4. Done