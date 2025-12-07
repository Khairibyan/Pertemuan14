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
