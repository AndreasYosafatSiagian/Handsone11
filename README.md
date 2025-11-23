# Java Syntax and Data Types Handson Practice

**Nama:** [Andreas Yosafat Siagian]
**NIM:** [2482024]
**Kelas:** [SI]
**Mata Kuliah:** Pemrograman Berorientasi Objek

## Catatan Pembelajaran
[Tulis 3-5 poin pembelajaran penting yang Anda dapatkan dari handson ini]

Dependency Inversion Principle mengajarkan bahwa sebuah kelas tidak boleh bergantung langsung pada kelas konkret, tetapi harus bergantung pada interface. Dengan cara ini, kode yang kita buat tidak terikat pada satu cara kerja saja dan bisa dengan mudah diganti atau diperluas tanpa harus mengubah struktur utama program. Kelas yang bekerja pada level tinggi, seperti PaymentService, tidak perlu tahu detail teknis seperti bagaimana validator mengecek kartu atau bagaimana payment gateway memproses transaksi; ia hanya berhubungan dengan interface-nya saja. Prinsip ini membuat kode menjadi lebih rapi, fleksibel, mudah di-maintain, dan lebih gampang dites karena setiap bagian bisa diganti atau dimock tanpa mempengaruhi bagian lainnya. Hasil akhirnya, program jadi lebih aman dari perubahan dan jauh lebih mudah dikembangkan.