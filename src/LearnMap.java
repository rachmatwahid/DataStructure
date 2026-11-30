import java.util.*;

public class LearnMap {
    static void main() {
        // Create a Map
        Map<String, Integer> daftarHarga = new HashMap<>();

        // Add elements using Key-Value format
        daftarHarga.put("BRG-01", 15000);
        daftarHarga.put("BRG-02", 25000);
        daftarHarga.put("BRG-03", 10000);

        // Replace element
        daftarHarga.put("BRG-01", 17500);

        // Access element by key
        System.out.println("Harga BRG-01: Rp " + daftarHarga.get("BRG-01")); // 17500
        System.out.println("Harga BRG-99: Rp " + daftarHarga.getOrDefault("BRG-99", 0)); // 0 (aman dari null)

        // Search for a key
        if (daftarHarga.containsKey("BRG-02")) {
            System.out.println("BRG-02 tersedia di katalog.");
        }

        // Access all elements
        System.out.println("\n=== Katalog Harga ===");
        for (Map.Entry<String, Integer> item : daftarHarga.entrySet()) {
            System.out.println(item.getKey() + " -> Rp " + item.getValue());
        }

        // Create a List
        List<String> logAkses = List.of("Jakarta", "Bandung", "Jakarta", "Surabaya", "Bandung", "Jakarta");

        // Count number of List element using Map
        Map<String, Integer> hitungKota = new TreeMap<>();
        for (String kota : logAkses) {
            hitungKota.merge(kota, 1, Integer::sum);
        }
        System.out.println("Frekuensi akses per kota (terurut): " + hitungKota);

        // Grouping data
        Map<String, List<String>> grupDivisi = new HashMap<>();

        // Create a new List of IT doesnt exist
        grupDivisi.computeIfAbsent("IT", k -> new ArrayList<>()).add("Andi");
        grupDivisi.computeIfAbsent("IT", k -> new ArrayList<>()).add("Budi");
        grupDivisi.computeIfAbsent("HR", k -> new ArrayList<>()).add("Citra");

        System.out.println("Anggota per divisi: " + grupDivisi);

        System.out.println("---------------------");

        // Create a price list
        Map<String, Integer> daftarSembako = new HashMap<>();
        daftarSembako.put("Beras 5kg", 72000);
        daftarSembako.put("Minyak Goreng", 34000);
        daftarSembako.put("Gula Pasir", 17500);
        daftarSembako.put("Telur 1kg", 28000);
        daftarSembako.put("Kopi Sachet", 15000);

        // Costumer shopping cart
        List<String> cart = List.of(
                "Beras 5kg",
                "Telur 1kg",
                "Kopi Sachet",
                "Telur 1kg",     // Pelanggan membeli 2kg telur
                "Sabun Mandi"    // Barang yang belum terdaftar di katalog
        );

        int totalPayment = 0;

        System.out.println("=== Struk Belanja ===");
        for (String item : cart) {
            // Mengecek apakah barang ada di dalam Map katalog
            if (daftarSembako.containsKey(item)) {
                int price = daftarSembako.get(item);
                totalPayment += price;
                System.out.println(item + " -> Rp " + price);
            } else {
                System.out.println(item + " -> (Barang tidak ditemukan di sistem)");
            }
        }

        System.out.println("---------------------");
        System.out.println("Total Bayar: Rp " + totalPayment);

        System.out.println("---------------------");

        // Create student attendance list
        List<String> catatanAbsen = List.of(
                "Hadir", "Hadir", "Izin", "Hadir",
                "Sakit", "Hadir", "Alpha", "Izin", "Hadir"
        );

        // Create a Map for counting status
        Map<String, Integer> rekapKehadiran = new HashMap<>();

        // Count attendance status
        for (String status : catatanAbsen) {
            int jumlahSaatIni = rekapKehadiran.getOrDefault(status, 0);
            rekapKehadiran.put(status, jumlahSaatIni + 1);
        }

        // Display attendance status summary
        System.out.println("=== Rekap Kehadiran Kelas Hari Ini ===");
        for (Map.Entry<String, Integer> data : rekapKehadiran.entrySet()) {
            System.out.println(data.getKey() + " : " + data.getValue() + " siswa");
        }

        System.out.println("---------------------");

        // Key: Plat Nomor Kendaraan (String), Value: Jam Masuk dalam format 24 jam (Integer)
        Map<String, Integer> dataParkir = new HashMap<>();

        // 1. Kendaraan masuk area parkir
        dataParkir.put("KB 1234 AB", 8);   // Masuk pukul 08:00
        dataParkir.put("KB 5678 CD", 10);  // Masuk pukul 10:00
        dataParkir.put("KB 9012 EF", 11);  // Masuk pukul 11:00

        System.out.println("Kendaraan sedang parkir: " + dataParkir.size() + " unit\n");

        // 2. Simulasi kendaraan keluar pada pukul 13:00
        String platKeluar = "KB 1234 AB";
        int jamKeluar = 13;
        int tarifPerJam = 3000;

        if (dataParkir.containsKey(platKeluar)) {
            // Ambil jam masuk sekaligus hapus data kendaraan dari daftar parkir menggunakan remove()
            int jamMasuk = dataParkir.remove(platKeluar);
            int lamaParkir = jamKeluar - jamMasuk;
            int totalBiaya = lamaParkir * tarifPerJam;

            System.out.println("=== Struk Parkir Keluar ===");
            System.out.println("Plat Nomor  : " + platKeluar);
            System.out.println("Lama Parkir : " + lamaParkir + " jam (Pukul " + jamMasuk + ":00 - " + jamKeluar + ":00)");
            System.out.println("Total Bayar : Rp " + totalBiaya);
        } else {
            System.out.println("Plat nomor " + platKeluar + " tidak terdaftar di area parkir.");
        }

        System.out.println("\nSisa kendaraan parkir: " + dataParkir.keySet());
    }
}
