package finalProjectASD_kel4;

import java.util.ArrayList;
import java.util.Scanner;

public class RekomendasiKantin {

    static final String GARIS = "==================================================================";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Graph g = new Graph();
        Dijkstra dj = new Dijkstra(g);
        MergeSort ms = new MergeSort();
        InfoKantin info = new InfoKantin();

        boolean ulang = true;
        while (ulang) {

            // ===== INPUT: ruangan + menit tersisa =====
            System.out.println();
            System.out.println(GARIS);
            System.out.println("   SISTEM REKOMENDASI KANTIN DEPARTEMEN SISTEM INFORMASI ITS");
            System.out.println(GARIS);
            System.out.println("Pilih titik awal:");
            for (int i = 8; i <= 15; i++) {
                System.out.println("  " + (i - 7) + ". " + g.nama[i]);
            }
            System.out.print("Nomor titik awal : ");
            int pilih = bacaInt(sc);
            System.out.print("Waktu maksimal (menit) : ");
            int menit = bacaInt(sc);

            // ===== Input valid? =====
            if (pilih < 1 || pilih > 8 || menit < 1) {
                System.out.println("Input tidak valid");
                break; // Finish
            }
            int awal = pilih + 7;
            int batas = menit * 60;

            // ===== Proses: Dijkstra =====
            dj.hitung(awal);

            // ===== Ada kantin yang memenuhi? =====
            ArrayList<Hasil> list = new ArrayList<>();
            boolean[] dipakai = new boolean[g.n];
            for (int i = 0; i < 8; i++) {
                if (dj.wkt[i] <= batas) {
                    list.add(new Hasil(i, g.nama[i], dj.dist[i], dj.wkt[i]));
                    for (int v = i; v != -1; v = dj.prev[v]) dipakai[v] = true;
                }
            }
            if (list.size() == 0) {
                System.out.println("Tidak ada kantin dalam " + menit + " menit");
                break; // Finish
            }

            // ===== Urutkan: Merge Sort =====
            Hasil[] arr = list.toArray(new Hasil[0]);
            ms.sort(arr);
            int tampil = Math.min(5, arr.length);

            // ===== Output: kantin + urutan + rute =====
            tampilkanRekomendasi(g, dj, info, arr, tampil, awal, menit);

            //// ===== Menu pilihan =====
            boolean menuAktif = true;
            while (menuAktif) {
                System.out.println();
                System.out.println("Pilihan:");
                System.out.println("  1. Buka map jalanan");
                System.out.println("  2. Buka rekomendasi makanan kantin");
                System.out.println("  3. Lihat pohon rute");
                System.out.println("  4. Coba lagi");
                System.out.println("  5. Sudah selesai");
                System.out.print("Pilih (1-5) : ");
                int opsi = bacaInt(sc);

                if (opsi == 1) {
                    PetaAscii.cetak(g, dj, awal, arr, tampil);
                } else if (opsi == 2) {
                    tampilkanMakanan(info, arr[0]);
                } else if (opsi == 3) {
                    System.out.println();
                    System.out.println("POHON RUTE dari " + g.nama[awal]);
                    dj.cetakPohon(awal, 0, dipakai);
                } else if (opsi == 4) {
                    menuAktif = false; // kembali ke input
                } else if (opsi == 5) {
                    menuAktif = false;
                    ulang = false;     // Finish
                } else {
                    System.out.println("Pilihan tidak valid, coba lagi.");
                }
            }
        }

        System.out.println();
        System.out.println("Terima kasih sudah memakai sistem ini. Selamat menikmati waktu istirahat!");
        sc.close();
    }

    // ---------- tampilan daftar rekomendasi ----------
    static void tampilkanRekomendasi(Graph g, Dijkstra dj, InfoKantin info, Hasil[] arr, int tampil, int awal, int menit) {
        System.out.println();
        System.out.println(GARIS);
        System.out.println(" TOP " + tampil + " KANTIN dari " + g.nama[awal] + " (maks " + menit + " menit)");
        System.out.println(GARIS);

        for (int i = 0; i < tampil; i++) {
            Hasil h = arr[i];
            System.out.println();
            System.out.println(" #" + (i + 1) + "  " + h.nama);
            System.out.println("     Jarak : " + String.format("%.1f", h.jarak) + " m");
            System.out.println("     Waktu : " + h.waktu + " detik (" + (h.waktu / 60) + " mnt " + (h.waktu % 60) + " dtk)");
            cetakRuteRapi(g, dj.jalur(h.id));
        }
        System.out.println();
        System.out.println(GARIS);
    }

    // rute dipotong per baris supaya tidak melebihi lebar terminal
    static void cetakRuteRapi(Graph g, ArrayList<Integer> path) {
        String prefix = "     Rute  : ";
        String indent = "             ";
        StringBuilder baris = new StringBuilder(prefix);
        int batasKolom = 90;
        for (int i = 0; i < path.size(); i++) {
            String bagian = g.nama[path.get(i)] + (i < path.size() - 1 ? " -> " : "");
            if (baris.length() + bagian.length() > batasKolom && baris.length() > indent.length()) {
                System.out.println(baris.toString().replaceAll("\\s+$", ""));
                baris = new StringBuilder(indent);
            }
            baris.append(bagian);
        }
        System.out.println(baris);
    }

    // ---------- opsi 2: 1 makanan dari kantin terbaik + ilustrasi ASCII ----------
    static void tampilkanMakanan(InfoKantin info, Hasil terbaik) {
        int k = terbaik.id;
        System.out.println();
        System.out.println(GARIS);
        System.out.println(" REKOMENDASI MAKANAN");
        System.out.println(GARIS);
        System.out.println(" Kantin  : " + terbaik.nama + " (kantin terbaik dari rekomendasi)");
        System.out.println(" Makanan : " + info.makanan[k]);
        System.out.println(" Info    : " + info.keterangan[k]);
        System.out.println();
        for (String baris : AsciiArt.ambil(info.jenisArt[k])) {
            System.out.println("      " + baris);
        }
        System.out.println(GARIS);
    }

    // baca angka; kalau bukan angka kembalikan nilai tidak valid
    static int bacaInt(Scanner sc) {
        if (sc.hasNextInt()) return sc.nextInt();
        sc.next();
        return Integer.MIN_VALUE;
    }
}
