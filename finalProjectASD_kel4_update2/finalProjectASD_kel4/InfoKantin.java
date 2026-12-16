package finalProjectASD_kel4;

// Data tambahan tiap kantin: jam ramai + rekomendasi makanan.
// Urutan array SAMA dengan indeks node kantin di Graph (0-7).

class InfoKantin {

    // jenis ilustrasi ASCII (lihat AsciiArt.java)
    static final int MANGKUK = 0, PIRING = 1, MINUMAN = 2, BURGER = 3, DIMSUM = 4, SNACK_BengBeng = 5, SNACK_Kanzler = 6, AIR = 7;

    //                              0 Arsi         1 Geomat      2 Perpus        3 TC            4 KJ 1.1       5 KJ 1.3      6 KJ 3          7 KJ 4
    String[] makanan   = { "Bakso Arsi", "Paket Hemat", "Poin Steak", "Nasi Goreng Ayam Geprek", "Snack Beng-Beng", "Sosis Kanzler", "Air Putih Botol", "Dimsum Goreng Keju" };
    String[] keterangan = {
        "Bakso paling hits se-ITS, dengan kondimen bebas ambil sendiri (Harga: 10.000 - 20.000)",
        "Andalan mahasiswa akhir bulan, nasi bisa ambil sepuasnya (Harga : 12.000 - 18.000)",
        "Makanan \"Mewah\" ala bule di ITS (Harga : 15.000 - 19.000)",
        "Nasi goreng andalan anak SI, porsinya banyak & ngenyangin (Harga: 18.000)",
        "Snack kecil yang cukup buat ganjal perut sebelum kelas (Harga: 3.000)",
        "Snack yang bisa ngenyangin karena mengandung protein (Harga: 9.000)",
        "Air putih, tapi jadi minuman yang sering habis di Kulkas Gedung 3 (Harga: 3.000)",
        "Dimsum goreng keju favorit seluruh anak SI (Harga: 5.000)"
    };
    int[] jenisArt = { MANGKUK, PIRING, PIRING, PIRING, SNACK_BengBeng, SNACK_Kanzler, AIR, DIMSUM };
}
