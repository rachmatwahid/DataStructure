import java.util.*;

public class LearnSet {
    static void main() {
        // HashSet menyimpan data unik tanpa menjamin urutan masuk
        Set<String> emailTerdaftar = new HashSet<>();

        // 1. add() - Menambahkan elemen ke dalam Set
        System.out.println("Tambah andi@mail.com : " + emailTerdaftar.add("andi@mail.com")); // true
        System.out.println("Tambah budi@mail.com : " + emailTerdaftar.add("budi@mail.com")); // true
        System.out.println("Tambah citra@mail.com: " + emailTerdaftar.add("citra@mail.com")); // true

        // Mencoba memasukkan email yang sama (duplikat otomatis ditolak)
        System.out.println("Tambah andi@mail.com : " + emailTerdaftar.add("andi@mail.com")); // false

        // 2. size() - Jumlah elemen tetap 3, bukan 4
        System.out.println("\nTotal peserta unik: " + emailTerdaftar.size());

        // 3. contains() - Mengecek keberadaan data dengan sangat cepat O(1)
        if (emailTerdaftar.contains("budi@mail.com")) {
            System.out.println("Status: budi@mail.com sudah terdaftar.");
        }

        // 4. remove() - Menghapus elemen tertentu
        emailTerdaftar.remove("citra@mail.com");

        // Menampilkan seluruh isi Set
        System.out.println("Daftar akhir: " + emailTerdaftar);

        // LinkedHashSet mempertahankan urutan elemen saat pertama kali dimasukkan
        Set<String> kelasJava = new LinkedHashSet<>(List.of("Andi", "Budi", "Citra", "Dewi"));
        Set<String> kelasPython = new LinkedHashSet<>(List.of("Citra", "Dewi", "Eko", "Fajar"));

        // 1. Irisan (Intersection): Mencari mahasiswa yang mengambil KEDUA kelas
        Set<String> ambilKeduanya = new LinkedHashSet<>(kelasJava);
        ambilKeduanya.retainAll(kelasPython);
        System.out.println("Ambil Java & Python : " + ambilKeduanya); // [Citra, Dewi]

        // 2. Gabungan (Union): Menggabungkan seluruh mahasiswa tanpa duplikat
        Set<String> semuaMahasiswa = new LinkedHashSet<>(kelasJava);
        semuaMahasiswa.addAll(kelasPython);
        System.out.println("Semua mahasiswa unik: " + semuaMahasiswa); // [Andi, Budi, Citra, Dewi, Eko, Fajar]

        // 3. Selisih (Difference): Mahasiswa yang HANYA mengambil Java
        Set<String> hanyaJava = new LinkedHashSet<>(kelasJava);
        hanyaJava.removeAll(kelasPython);
        System.out.println("Hanya ambil Java    : " + hanyaJava); // [Andi, Budi]


        // TreeSet otomatis mengurutkan jadwal keberangkatan (format HHMM) dan menghapus duplikat
        NavigableSet<Integer> jadwalKereta = new TreeSet<>(
            List.of(1330, 815, 1045, 1600, 815, 1920, 630)
        );

        System.out.println("Semua jadwal terurut : " + jadwalKereta);
        // Output: [630, 815, 1045, 1330, 1600, 1920]

        int jamDatangPenumpang = 1100;

        // 1. ceiling(): Jadwal paling cepat yang >= 1100
        System.out.println("Kereta berikutnya    : " + jadwalKereta.ceiling(jamDatangPenumpang)); // 1330

        // 2. floor(): Jadwal terakhir yang sudah lewat <= 1100
        System.out.println("Kereta terlewat      : " + jadwalKereta.floor(jamDatangPenumpang));   // 1045

        // 3. subSet(): Mengambil seluruh jadwal antara jam 08:00 (inklusi) hingga 16:00 (eksklusi)
        NavigableSet<Integer> jadwalSiang = jadwalKereta.subSet(800, true, 1600, false);
        System.out.println("Jadwal 08:00 - 15:59 : " + jadwalSiang); // [815, 1045, 1330]
    }
}
