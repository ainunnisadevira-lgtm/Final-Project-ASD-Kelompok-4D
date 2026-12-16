package finalProjectASD_kel4;

import java.util.ArrayList;

class Dijkstra {
    Graph g;
    double[] dist;   // jarak terpendek dari titik awal
    int[] wkt;       // waktu pada rute tersebut
    int[] prev;      // node sebelumnya di rute

    Dijkstra(Graph g) {
        this.g = g;
    }

    // Dijkstra: utamakan jarak terkecil, kalau sama pilih waktu terkecil
    public void hitung(int awal) {
        int n = g.n;
        dist = new double[n];
        wkt = new int[n];
        prev = new int[n];
        boolean[] selesai = new boolean[n];

        for (int i = 0; i < n; i++) {
            dist[i] = Double.MAX_VALUE;
            wkt[i] = Integer.MAX_VALUE;
            prev[i] = -1;
        }
        dist[awal] = 0;
        wkt[awal] = 0;

        for (int k = 0; k < n; k++) {
            // cari node belum selesai dengan (jarak, waktu) terkecil
            int u = -1;
            for (int i = 0; i < n; i++) {
                if (selesai[i] || dist[i] == Double.MAX_VALUE) continue; //ini buat makesure klo nodenya blum dikunjungin
                if (u == -1 || dist[i] < dist[u] || (dist[i] == dist[u] && wkt[i] < wkt[u])) {
                    u = i;
                }
            }
            if (u == -1) break;
            selesai[u] = true;

            // relaksasi tetangga
            for (int v = 0; v < n; v++) {
                if (g.jarak[u][v] == 0) continue;
                double nd = dist[u] + g.jarak[u][v];
                int nw = wkt[u] + g.waktu[u][v];
                if (nd < dist[v] || (nd == dist[v] && nw < wkt[v])) {
                    dist[v] = nd;
                    wkt[v] = nw;
                    prev[v] = u;
                }
            }
        }
    }

    // Tree: cetak pohon rute (DFS preorder) dari titik awal
    public void cetakPohon(int node, int level, boolean[] dipakai) {
        String spasi = "";
        for (int i = 0; i < level; i++) spasi += "  ";
        System.out.println(spasi + g.nama[node] + " (" + String.format("%.1f", dist[node]) + " m, " + wkt[node] + " detik)");
        for (int v = 0; v < g.n; v++) {
            if (prev[v] == node && dipakai[v]) {
                cetakPohon(v, level + 1, dipakai);
            }
        }
    }

    public void cetakRute(int tujuan) {
        ArrayList<Integer> path = new ArrayList<>();
        for (int v = tujuan; v != -1; v = prev[v]) path.add(0, v);
        String s = "";
        for (int i = 0; i < path.size(); i++) {
            s += g.nama[path.get(i)];
            if (i < path.size() - 1) s += " -> ";
        }
        System.out.println("Rute: " + s);
    }

    // Jalur dari titik awal ke tujuan, berupa urutan indeks node (dipakai peta ASCII & tampilan rute)
    public ArrayList<Integer> jalur(int tujuan) {
        ArrayList<Integer> path = new ArrayList<>();
        for (int v = tujuan; v != -1; v = prev[v]) path.add(0, v);
        return path;
    }
}
