package finalProjectASD_kel4;

import java.util.ArrayList;

// Menggambar peta jalan (array 2 dimensi char) lengkap dengan kompas dan titik-titik relevan.
// Peta ini skematik (bukan skala asli).
class PetaAscii {

    static final int LEBAR = 118;
    static final int TINGGI = 40;

    // posisi {kolom, baris} tiap node, urutan SAMA dengan Graph.nama (indeks 0-37)
    static final int[][] POS = {
        {3, 14},   // 0  Kantin Arsitektur
        {19, 5},   // 1  Kantin Geomatika
        {40, 38},  // 2  Kantin Perpustakaan
        {100, 3},  // 3  Kantin TC
        {76, 12},  // 4  KJ 1.1
        {84, 15},  // 5  KJ 1.3
        {95, 21},  // 6  KJ 3
        {100, 19}, // 7  KJ 4
        {72, 16},  // 8  1101-1102
        {78, 26},  // 9  2103
        {72, 28},  // 10 CCWS
        {88, 25},  // 11 2208-2209
        {109, 14}, // 12 4101
        {113, 14}, // 13 4102
        {110, 9},  // 14 4201
        {116, 8},  // 15 4202
        {36, 13},  // 16 FKK Lama
        {46, 19},  // 17 Pascasarjana
        {55, 30},  // 18 Parkiran Perpustakaan
        {90, 21},  // 19 Gedung 3 DSI
        {101, 8},  // 20 Lab. Infrastruktur Sipil
        {12, 9},   // 21 Persimpangan Geomat
        {14, 24},  // 22 Persimpangan Arsi A
        {18, 23},  // 23 Persimpangan Arsi B
        {22, 21},  // 24 Persimpangan Arsi C
        {30, 29},  // 25 Persimpangan Pasca-Rektorat
        {40, 32},  // 26 Persimpangan Parkir Perpustakaan
        {37, 35},  // 27 Persimpangan Perpustakaan
        {62, 22},  // 28 Persimpangan Gerbang SI
        {67, 22},  // 29 Persimpangan Parkiran SI
        {72, 20},  // 30 Persimpangan Gedung 1
        {84, 20},  // 31 Persimpangan Gedung 1-Parkiran
        {105, 17}, // 32 Persimpangan Gedung 4
        {102, 12}, // 33 Persimpangan SI-Lab IS
        {59, 26},  // 34 Persimpangan SI-Parkir Perpustakaan
        {81, 12},  // 35 Tangga Gedung 1
        {79, 22},  // 36 Tangga Gedung 2
        {115, 11}  // 37 Tangga Gedung 4
    };

    // Gambar peta. top = daftar kantin rekomendasi (urut ranking), awal = node titik awal.
    static void cetak(Graph g, Dijkstra dj, int awal, Hasil[] top, int jumlah) {
        char[][] peta = new char[TINGGI][LEBAR];
        for (int r = 0; r < TINGGI; r++) java.util.Arrays.fill(peta[r], ' ');

        // 1. semua jalan (garis titik tipis)
        for (int u = 0; u < g.n; u++) {
            for (int v = u + 1; v < g.n; v++) {
                if (g.jarak[u][v] != 0) garis(peta, u, v, '.');
            }
        }

        // 2. jalur rute rekomendasi (garis tebal) + kumpulkan node relevan
        boolean[] relevan = new boolean[g.n];
        for (int i = 0; i < jumlah; i++) {
            ArrayList<Integer> path = dj.jalur(top[i].id);
            for (int k = 0; k < path.size(); k++) {
                relevan[path.get(k)] = true;
                if (k > 0) garis(peta, path.get(k - 1), path.get(k), '#');
            }
        }

        // 3. titik: kantin lain = 'k', persimpangan biasa = '+'
        for (int i = 0; i < g.n; i++) {
            int[] p = POS[i];
            peta[p[1]][p[0]] = (i < 8) ? 'k' : '+';
        }

        // 4. titik relevan: S = awal, 1-5 = kantin rekomendasi, huruf = titik yang dilewati
        char[] tanda = new char[g.n];
        for (int i = 0; i < jumlah; i++) tanda[top[i].id] = (char) ('1' + i);
        tanda[awal] = 'S';
        char huruf = 'A';
        ArrayList<String> legendaLewat = new ArrayList<>();
        for (int i = 0; i < g.n; i++) {
            if (relevan[i] && tanda[i] == 0) {
                tanda[i] = huruf;
                legendaLewat.add(huruf + " = " + g.nama[i]);
                huruf = (huruf == 'Z') ? 'a' : (char) (huruf + 1);
            }
        }
        for (int i = 0; i < g.n; i++) {
            if (tanda[i] != 0) peta[POS[i][1]][POS[i][0]] = tanda[i];
        }

        // 5. kompas (pojok kiri atas, area kosong)
        tulis(peta, 0, 6, "U");
        tulis(peta, 1, 6, "^");
        tulis(peta, 2, 1, "B <--+--> T");
        tulis(peta, 3, 6, "v");
        tulis(peta, 4, 6, "S");

        // cetak
        StringBuilder batas = new StringBuilder("+");
        for (int c = 0; c < LEBAR; c++) batas.append('-');
        batas.append('+');
        System.out.println();
        System.out.println("PETA JALAN (Digambarkan melalui array 2 dimensi)");
        System.out.println(batas);
        for (int r = 0; r < TINGGI; r++) {
            System.out.println("|" + new String(peta[r]) + "|");
        }
        System.out.println(batas);

        // legenda
        System.out.println("Keterangan:");
        System.out.println("  S = titik awal (" + g.nama[awal] + ")");
        for (int i = 0; i < jumlah; i++) {
            System.out.println("  " + (i + 1) + " = " + top[i].nama);
        }
        for (String s : legendaLewat) System.out.println("  " + s);
        System.out.println("  # = rute rekomendasi   . = jalan lain   k = kantin lain   + = persimpangan");
        System.out.println("  Kompas: U = Utara, S = Selatan, T = Timur, B = Barat");
    }

    private static void tulis(char[][] peta, int baris, int kolom, String teks) {
        for (int i = 0; i < teks.length(); i++) peta[baris][kolom + i] = teks.charAt(i);
    }

    // garis Bresenham antara dua node. Garis '#' boleh menimpa '.', tapi tidak sebaliknya.
    private static void garis(char[][] peta, int a, int b, char ch) {
        int x0 = POS[a][0], y0 = POS[a][1], x1 = POS[b][0], y1 = POS[b][1];
        int dx = Math.abs(x1 - x0), dy = Math.abs(y1 - y0);
        int sx = x0 < x1 ? 1 : -1, sy = y0 < y1 ? 1 : -1;
        int err = dx - dy;
        while (true) {
            if (ch == '#' || peta[y0][x0] != '#') peta[y0][x0] = ch;
            if (x0 == x1 && y0 == y1) break;
            int e2 = 2 * err;
            if (e2 > -dy) { err -= dy; x0 += sx; }
            if (e2 < dx)  { err += dx; y0 += sy; }
        }
    }
}
