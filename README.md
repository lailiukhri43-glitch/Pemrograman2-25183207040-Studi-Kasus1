# Pemrograman2-25183207040-Studi-Kasus1
Nama: Laili Ukhri Jatul Fitri
NIM: 25183207040
Kelas: PTI 3A

GAMBAR OUTPUT
<img width="1366" height="768" alt="studi kasus 1" src="https://github.com/user-attachments/assets/a119d727-863d-4961-9ed7-63813df0679a" />

JAWABAN PERTANYAAN ANALISIS
1. Class Kendaraan dibuat abstract karena Kendaraan merupakan kelas induk yang menjadi dasar bagi Mobil dan Motor. Class ini memiliki method abstrak hitungBiayaSewa() yang cara perhitungannya berbeda pada setiap jenis kendaraan. Jika kita menulis new Kendaraan(...), program akan mengalami error karena class abstract tidak bisa dibuat menjadi objek secara langsung. Kita harus membuat objek dari subclass seperti Mobil atau Motor.
2. Keuntungannya adalah kita bisa menyimpan berbagai jenis kendaraan dalam satu list tanpa harus membuat list terpisah. Selain itu, kita bisa menggunakan perulangan untuk menampilkan informasi dan menghitung biaya sewa semua kendaraan dengan lebih mudah. Hal ini juga menerapkan konsep polymorphism.
