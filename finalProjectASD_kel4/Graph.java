package finalProjectASD_kel4;

class Graph {
    String[] nama = {
        // 0-7 kantin
        "Kantin Arsitektur", "Kantin Geomatika", "Kantin Perpustakaan", "Kantin TC (Informatika)",
        "KJ 1.1", "KJ 1.3", "KJ 3", "KJ 4",
        // 8-15 titik awal / kelas
        "1101-1102", "2103", "CCWS (lt.1)", "2208-2209",
        "4101", "4102", "4201", "4202",
        // 16-20 gedung yang dilewati
        "FKK Lama", "Pascasarjana", "Parkiran Perpustakaan", "Gedung 3 DSI", "Lab. Infrastruktur Sipil",
        // 21-34 persimpangan
        "Persimpangan Geomat", "Persimpangan Arsi A", "Persimpangan Arsi B", "Persimpangan Arsi C",
        "Persimpangan Pasca-Rektorat", "Persimpangan Parkir Perpustakaan", "Persimpangan Perpustakaan", "Persimpangan Gerbang Sistem Informasi",
        "Persimpangan Parkiran Sistem Informasi", "Persimpangan Gedung 1", "Persimpangan Gedung 1-Parkiran", "Persimpangan Gedung 4",
        "Persimpangan SI-Lab IS", "Persimpangan SI-Parkir Perpustakaan",
        // 35-37 tangga
        "Tangga Gedung 1", "Tangga Gedung 2", "Tangga Gedung 4"
    };

    int n = nama.length;
    double[][] jarak = new double[n][n];   // meter (0 = tidak ada jalan)
    int[][] waktu = new int[n][n];         // detik

    int cari(String s) {
        for (int i = 0; i < n; i++) {
            if (nama[i].equals(s)) return i;
        }
        return -1;
    }

    // graph tidak berarah
    void tambahEdge(String a, String b, double meter, int detik) {
        int u = cari(a);
        int v = cari(b);
        jarak[u][v] = meter;
        jarak[v][u] = meter;
        waktu[u][v] = detik;
        waktu[v][u] = detik;
    }

    Graph() {
        // tambahEdge(a, b, jarak meter (kuning), waktu detik (ungu))

        // sisi barat
        tambahEdge("Kantin Arsitektur", "Persimpangan Arsi A", 90, 65);
        tambahEdge("Kantin Geomatika", "Persimpangan Geomat", 31, 21);
        tambahEdge("Kantin Geomatika", "FKK Lama", 61, 67);
        tambahEdge("Persimpangan Geomat", "Persimpangan Arsi C", 60, 55);
        tambahEdge("Persimpangan Arsi A", "Persimpangan Arsi B", 7.5, 5);
        tambahEdge("Persimpangan Arsi B", "Persimpangan Arsi C", 5.5, 9);
        tambahEdge("FKK Lama", "Persimpangan Arsi C", 45, 43);
        tambahEdge("FKK Lama", "Pascasarjana", 44, 32);
        tambahEdge("Persimpangan Arsi B", "Persimpangan Pasca-Rektorat", 50, 39);
        tambahEdge("Pascasarjana", "Persimpangan Pasca-Rektorat", 51, 40);

        // sisi selatan
        tambahEdge("Pascasarjana", "Persimpangan Gerbang Sistem Informasi", 29, 31);
        tambahEdge("Persimpangan Pasca-Rektorat", "Persimpangan Parkir Perpustakaan", 41, 28);
        tambahEdge("Persimpangan Parkir Perpustakaan", "Parkiran Perpustakaan", 36, 26);
        tambahEdge("Persimpangan Parkir Perpustakaan", "Persimpangan Perpustakaan", 27, 12);
        tambahEdge("Persimpangan Perpustakaan", "Kantin Perpustakaan", 22, 32);
        tambahEdge("Parkiran Perpustakaan", "Persimpangan SI-Parkir Perpustakaan", 18, 23);
        tambahEdge("Persimpangan SI-Parkir Perpustakaan", "Persimpangan Gerbang Sistem Informasi", 16, 16);
        tambahEdge("Persimpangan Gerbang Sistem Informasi", "Persimpangan Parkiran Sistem Informasi", 23, 15);
        tambahEdge("Persimpangan Parkiran Sistem Informasi", "Persimpangan Gedung 1", 30, 30);

        // gedung DSI (kiri/bawah)
        tambahEdge("Persimpangan Gedung 1", "1101-1102", 5, 5);
        tambahEdge("1101-1102", "KJ 1.1", 5, 11);
        tambahEdge("KJ 1.1", "Tangga Gedung 1", 15, 13);
        tambahEdge("Tangga Gedung 1", "KJ 1.3", 19, 32);
        tambahEdge("Persimpangan Gedung 1", "Tangga Gedung 2", 7, 8);
        tambahEdge("Tangga Gedung 2", "2103", 10, 15);
        tambahEdge("Tangga Gedung 2", "KJ 1.3", 33, 43);
        tambahEdge("2103", "CCWS (lt.1)", 7, 10);
        tambahEdge("Tangga Gedung 2", "2208-2209", 27, 38);
        tambahEdge("Tangga Gedung 2", "Persimpangan Gedung 1-Parkiran", 17, 8);

        // gedung DSI (kanan/timur)
        tambahEdge("Persimpangan Gedung 1-Parkiran", "Gedung 3 DSI", 37, 21);
        tambahEdge("Gedung 3 DSI", "KJ 3", 4, 3);
        tambahEdge("KJ 3", "KJ 4", 21, 10);
        tambahEdge("KJ 4", "Persimpangan Gedung 4", 4, 3);
        tambahEdge("Persimpangan Gedung 4", "4101", 14, 12);
        tambahEdge("4101", "4102", 8, 4);
        tambahEdge("4102", "Tangga Gedung 4", 3, 2);
        tambahEdge("Tangga Gedung 4", "4202", 5, 23);
        tambahEdge("Tangga Gedung 4", "4201", 6, 26);

        // menuju Kantin TC (Informatika)
        tambahEdge("Persimpangan Gedung 4", "Persimpangan SI-Lab IS", 33, 30);
        tambahEdge("Persimpangan SI-Lab IS", "Lab. Infrastruktur Sipil", 19, 47);
        tambahEdge("Lab. Infrastruktur Sipil", "Kantin TC (Informatika)", 35, 47);
    }
}
