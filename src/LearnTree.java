import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public class LearnTree {
    static void main() {
        TreeMap<Integer, String> mahasiswa =
                new TreeMap<>();

        // 1. Menambahkan data
        mahasiswa.put(103, "Andi");
        mahasiswa.put(101, "Budi");
        mahasiswa.put(105, "Citra");
        mahasiswa.put(102, "Dedi");
        mahasiswa.put(104, "Eka");

        System.out.println("\nData mahasiswa:");
        System.out.println(mahasiswa);

        // 2. Mengambil data
        System.out.println("\nCari NIM 102:");
        System.out.println(mahasiswa.get(102));

        // 3. Memeriksa key
        System.out.println("\nPeriksa NIM 103:");

        if (mahasiswa.containsKey(103)) {
            System.out.println("Data ditemukan");
        } else {
            System.out.println("Data tidak ditemukan");
        }

        // 4. Mengubah data
        mahasiswa.put(102, "Budi Santoso");

        // 5. Menghapus data
        mahasiswa.remove(105);

        // 6. Menghitung jumlah data
        System.out.println("\nJumlah mahasiswa: "
                + mahasiswa.size());

        // 7. Menampilkan seluruh data
        System.out.println("\nDaftar mahasiswa:");

        for (Integer nim : mahasiswa.keySet()) {
            System.out.println(
                    nim + " - " + mahasiswa.get(nim)
            );
        }

        // 8. Menggunakan entrySet()
        System.out.println("\nMenggunakan entrySet:");

        for (Map.Entry<Integer, String> data :
                mahasiswa.entrySet()) {

            System.out.println(
                    data.getKey() + " - " + data.getValue()
            );
        }

        // Menghapus seluruh elemen
        mahasiswa.clear();

        mahasiswa.put(10, "Andi");
        mahasiswa.put(20, "Budi");
        mahasiswa.put(30, "Citra");
        mahasiswa.put(40, "Dedi");
        mahasiswa.put(50, "Eka");

        // 1. Key terkecil
        System.out.println("\nKey terkecil: "
                + mahasiswa.firstKey());

        // 2. Key terbesar
        System.out.println("Key terbesar: "
                + mahasiswa.lastKey());

        // 3. Entry pertama dan terakhir
        System.out.println("\nEntry pertama: "
                + mahasiswa.firstEntry());

        System.out.println("Entry terakhir: "
                + mahasiswa.lastEntry());

        // 4. Mengambil rentang data
        System.out.println("\nRentang 20 sampai 40:");

        System.out.println(
                mahasiswa.subMap(20, true, 40, true)
        );

        // 5. Navigasi key
        System.out.println("\nNavigasi TreeMap:");

        System.out.println("Lower 30: "
                + mahasiswa.lowerKey(30));

        System.out.println("Floor 35: "
                + mahasiswa.floorKey(35));

        System.out.println("Ceiling 35: "
                + mahasiswa.ceilingKey(35));

        System.out.println("Higher 30: "
                + mahasiswa.higherKey(30));

        // 6. Urutan terbalik
        System.out.println("\nDescending Map:");

        System.out.println(
                mahasiswa.descendingMap()
        );

        // Membuat TreeSet
        TreeSet<Integer> angka = new TreeSet<>();

        // Menambahkan elemen
        angka.add(30);
        angka.add(10);
        angka.add(50);
        angka.add(20);
        angka.add(40);

        // TreeSet tidak menyimpan elemen duplikat
        angka.add(30);

        System.out.println("Isi TreeSet: " + angka);

        // Menghitung jumlah elemen
        System.out.println("Jumlah elemen: " + angka.size());

        // Memeriksa keberadaan elemen
        System.out.println("Apakah angka 20 ada? "
                + angka.contains(20));

        // Menghapus elemen
        angka.remove(30);
        System.out.println("Setelah menghapus 30: " + angka);

        // Menampilkan semua elemen menggunakan for-each
        System.out.println("\nMenampilkan semua elemen:");

        for (int nilai : angka) {
            System.out.println(nilai);
        }

        // Memeriksa apakah TreeSet kosong
        System.out.println("\nApakah TreeSet kosong? "
                + angka.isEmpty());

        // Menghapus seluruh elemen
        angka.clear();

        System.out.println("Setelah clear(): " + angka);
        System.out.println("Jumlah elemen sekarang: "
                + angka.size());

        angka.add(10);
        angka.add(20);
        angka.add(30);
        angka.add(40);
        angka.add(50);
        angka.add(60);
        angka.add(70);

        System.out.println("Isi TreeSet: " + angka);

        // Mengambil elemen terkecil dan terbesar
        System.out.println("\nElemen terkecil: "
                + angka.first());

        System.out.println("Elemen terbesar: "
                + angka.last());

        // Operasi pencarian berdasarkan posisi relatif
        System.out.println("\nElemen sebelum 40 (lower): "
                + angka.lower(40));

        System.out.println("Elemen <= 40 (floor): "
                + angka.floor(40));

        System.out.println("Elemen >= 45 (ceiling): "
                + angka.ceiling(45));

        System.out.println("Elemen setelah 40 (higher): "
                + angka.higher(40));

        // Mengambil elemen yang lebih kecil dari 40
        System.out.println("\nheadSet(40): "
                + angka.headSet(40));

        // Mengambil elemen mulai dari 40
        System.out.println("tailSet(40): "
                + angka.tailSet(40));

        // Mengambil elemen dari 20 sampai 50
        // Batas bawah dan atas termasuk
        System.out.println("subSet(20, true, 50, true): "
                + angka.subSet(20, true, 50, true));

        // Menampilkan elemen dalam urutan menurun
        System.out.println("\ndescendingSet(): "
                + angka.descendingSet());

        // Menghapus elemen terkecil
        System.out.println("\nElemen yang dihapus (pollFirst): "
                + angka.pollFirst());

        // Menghapus elemen terbesar
        System.out.println("Elemen yang dihapus (pollLast): "
                + angka.pollLast());

        System.out.println("Isi TreeSet setelah poll: "
                + angka);
    }
}
