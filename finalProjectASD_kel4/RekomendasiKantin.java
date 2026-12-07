package finalProjectASD_kel4;

import java.util.ArrayList;
import java.util.Scanner;

public class RekomendasiKantin {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Graph g = new Graph();
        Dijkstra dj = new Dijkstra(g);
        MergeSort ms = new MergeSort();

        // titik awal = node 8 sampai 15
        System.out.println("Pilih titik awal:");
        for (int i = 8; i <= 15; i++) {
            System.out.println((i - 7) + ". " + g.nama[i]);
        }
        System.out.print("Nomor titik awal: ");
        int pilih = sc.nextInt();
        System.out.print("Waktu maksimal (menit): ");
        int menit = sc.nextInt();

        sc.close();

        if (pilih < 1 || pilih > 8 || menit < 1) {
            System.out.println("Input tidak valid");
            return;
        }
        int awal = pilih + 7;
        int batas = menit * 60;

        // 1. Graph + Dijkstra
        dj.hitung(awal);

        // 2. Ambil kantin (node 0-7) yang waktunya <= batas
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
            return;
        }

        // 3. Tree: pohon rute
        System.out.println();
        System.out.println("Pohon rute:");
        dj.cetakPohon(awal, 0, dipakai);

        // 4. Merge Sort
        Hasil[] arr = list.toArray(new Hasil[0]);
        ms.sort(arr);

        // 5. Output top 5
        System.out.println();
        System.out.println("Top 5 kantin:");
        int tampil = Math.min(5, arr.length);
        for (int i = 0; i < tampil; i++) {
            System.out.println((i + 1) + ". " + arr[i].nama + " | " + arr[i].jarak + " m | "
                    + arr[i].waktu + " detik");
            dj.cetakRute(arr[i].id);
        }
    }
}
