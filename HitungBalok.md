PERCOBAAN 5
Pertanyaan
1. Sebutkan tahapan dan urutan eksekusi program pada Percobaan 5, mulai dari program
dijalankan hingga menampilkan luas persegi panjang dan volume balok!
2. Tuliskan output yang dihasilkan program HitungBalokNoAbsen jika pengguna
memasukkan panjang = 4, lebar = 3, dan tinggi = 5. Jelaskan secara singkat alur
jalannya program sampai output tersebut muncul.
3. Apakah output dari program di bawah ini kemudian jelaskan alur jalannya program
tersebut!
4. Pada saat apakah fungsi yang kita buat harus menggunakan parameter atau tidak?
Pada saat apakah fungsi yang kita buat harus memiliki nilai kembalian atau tidak?
Jelaskan!
5. Jelaskan kapan sebuah fungsi sebaiknya menggunakan parameter dan kapan fungsi
boleh tanpa parameter, dengan mengacu pada fungsi hitungLuas dan hitungVolume
di Percobaan 5.
6. Jelaskan kapan sebuah fungsi sebaiknya memiliki nilai kembalian (return value) dan
kapan tidak perlu memiliki nilai kembalian, dengan mengacu pada fungsi main,
hitungLuas, dan hitungVolume.

Jawaban :
1. Saat program dijalankan, proses dimulai dari method main(). Program membuat objek Scanner untuk membaca input dari pengguna. Setelah itu, program meminta tiga data: panjang, lebar, dan tinggi, lalu menyimpannya ke variabel p, l, dan t.
Setelah nilai diperoleh, program memanggil method hitungLuas(p, l) untuk menghitung luas persegi panjang. Nilai yang dikembalikan dari method tersebut disimpan ke variabel L dan langsung ditampilkan ke layar. Berikutnya program memanggil method hitungVolume(t, p, l) untuk menghitung volume balok. Nilai volume yang dihasilkan disimpan ke variabel vol dan ditampilkan. Setelah semua selesai, objek Scanner ditutup dan program berakhir.
2. Jika pengguna memasukkan panjang 4, lebar 3, dan tinggi 5, maka:
Luas = 4 × 3 = 12
Volume = 4 × 3 × 5 = 60
Output:

Luas Persegi Panjang adalah 12
Volume Balok adalah 60

3. Output yang dihasilkan:
1234567
Alur program:
Program pertama menghitung Jumlah(1, 1) sehingga menghasilkan 2 dan menyimpannya ke variabel temp. Kemudian program memanggil TampilJumlah(temp, 5). Di dalam method tersebut, dilakukan perhitungan Jumlah(temp, 5) yang berarti 2 + 5 = 7. Nilai 7 ini kemudian dikirim ke method TampilHinggaKei, yang mencetak angka dari 1 sampai 7 secara berurutan tanpa spasi. Karena itu output akhirnya menjadi "1234567".
4. Fungsi memerlukan parameter jika proses yang dikerjakan membutuhkan data dari luar fungsi. Parameter digunakan untuk mengirim nilai yang dibutuhkan agar fungsi dapat bekerja sesuai input pengguna.
Fungsi membutuhkan nilai kembalian (return value) jika hasil dari fungsi tersebut masih diperlukan oleh bagian program lain. Namun jika fungsi hanya menjalankan aksi tertentu seperti mencetak teks, dan hasilnya tidak perlu dikembalikan, maka fungsi tidak membutuhkan nilai kembalian.
5. Pada Percobaan 5, baik hitungLuas maupun hitungVolume harus memakai parameter karena nilai panjang, lebar, dan tinggi selalu berubah berdasarkan input pengguna. Tanpa parameter, fungsi tidak bisa menerima nilai yang dibutuhkan untuk perhitungan.
Fungsi hanya boleh tanpa parameter jika semua nilai yang diperlukan sudah tersedia di dalam fungsi itu sendiri. Namun untuk percobaan ini, seluruh perhitungan bergantung pada input pengguna, sehingga kedua fungsi wajib menggunakan parameter.
6. Fungsi sebaiknya memiliki return value jika hasil perhitungannya harus dikirim kembali ke bagian program lain. Pada program ini:
hitungLuas mengembalikan nilai luas karena dipakai di dalam main.
hitungVolume mengembalikan nilai volume yang juga ditampilkan di main.
Sebaliknya, fungsi tidak perlu return value jika hanya menjalankan perintah tertentu tanpa mengembalikan hasil, seperti method main yang hanya menjadi pusat alur program dan tidak perlu mengembalikan nilai apa pun.