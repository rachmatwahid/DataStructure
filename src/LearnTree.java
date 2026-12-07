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
    }
}
