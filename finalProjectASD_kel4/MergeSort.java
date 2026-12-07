package finalProjectASD_kel4;

class MergeSort {

    // Merge Sort: jarak dulu, kalau sama baru waktu
    public void sort(Hasil[] arr) {
        mergeSort(arr, 0, arr.length - 1);
    }

    private boolean kiriLebihKecilAtauSama(Hasil a, Hasil b) {
        if (a.jarak != b.jarak) return a.jarak < b.jarak;
        return a.waktu <= b.waktu;
    }

    private void mergeSort(Hasil[] arr, int kiri, int kanan) {
        if (kiri >= kanan) return;
        int tengah = (kiri + kanan) / 2;
        mergeSort(arr, kiri, tengah);
        mergeSort(arr, tengah + 1, kanan);
        merge(arr, kiri, tengah, kanan);
    }

    private void merge(Hasil[] arr, int kiri, int tengah, int kanan) {
        Hasil[] temp = new Hasil[kanan - kiri + 1];
        int i = kiri, j = tengah + 1, k = 0;
        while (i <= tengah && j <= kanan) {
            if (kiriLebihKecilAtauSama(arr[i], arr[j])) temp[k++] = arr[i++];
            else temp[k++] = arr[j++];
        }
        while (i <= tengah) temp[k++] = arr[i++];
        while (j <= kanan) temp[k++] = arr[j++];
        for (k = 0; k < temp.length; k++) arr[kiri + k] = temp[k];
    }
}
