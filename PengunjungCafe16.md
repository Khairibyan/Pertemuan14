PERCOBAAN 4

Pertanyaan
1. Jelaskan mengapa penulisan parameter di praktikum 4 ditulis dengan String...
namaPengunjung!
2. Modifikasi method daftarPengunjung menggunakan for-each loop.
3. Bisakah menggunakan dua tipe data varaargs dalam satu fungsi? Jelaskan jawaban
Anda berdasarkan aturan varargs di Java, dan berikan contohnya!
4. Jelaskan apa yang terjadi jika fungsi daftarPengunjung dipanggil tanpa argumen.
Apakah program akan error saat kompilasi, error saat dijalankan, atau tetap berjalan?
Jika tetap berjalan, bagaimana output yang dihasilkan?

Jawaban :
1. Karena di percobaan 4 kita butuh fungsi yang bisa menerima jumlah argumen yang tidak tetap.
Kadang dipanggil dengan 1 nama, kadang 3 nama, kadang lebih.
String... namaPengunjung membuat fungsi bisa menerima:
daftarPengunjung("Ali")
daftarPengunjung("Ali", "Budi", "Citra")
daftarPengunjung() (tanpa argumen)
2. Done
3. Tidak bisa. Java hanya mengizinkan satu varargs dalam satu fungsi, dan posisinya harus berada di paling akhir.
Kalau dua varargs ditulis dalam satu fungsi, program tidak akan bisa dikompilasi karena Java tidak tahu bagaimana membedakan jumlah argumen untuk setiap varargs.
Satu-satunya bentuk yang valid adalah satu varargs dan dia harus ada di posisi terakhir setelah parameter biasa.
4. Program tetap berjalan dan tidak menghasilkan error. Varargs yang tidak dikirim akan dianggap sebagai array kosong, jadi fungsi tetap dieksekusi tetapi tidak mencetak nama apa pun. Outputnya hanya menampilkan judul “Daftar Nama Pengunjung:” tanpa isi.