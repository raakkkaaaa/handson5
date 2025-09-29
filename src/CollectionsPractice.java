import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class CollectionsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Collections
         */

        // ===== PERBEDAAN ARRAY VS ARRAYLIST =====
        System.out.println("=== PERBEDAAN ARRAY VS ARRAYLIST ===");

        int[] arrayInt = new int[3]; // ukuran tetap
        ArrayList<Integer> listInt = new ArrayList<>(); // dinamis

        // Isi array (hanya 3 elemen)
        arrayInt[0] = 10;
        arrayInt[1] = 20;
        arrayInt[2] = 30;
        // arrayInt[3] = 40; // ERROR jika dipaksa lebih

        // Isi ArrayList (bisa lebih dari 3)
        listInt.add(10);
        listInt.add(20);
        listInt.add(30);
        listInt.add(40);
        listInt.add(50);

        System.out.println("Panjang array: " + arrayInt.length);
        System.out.println("Ukuran ArrayList: " + listInt.size());
        System.out.println("Perbedaan: Array ukurannya tetap, ArrayList fleksibel.\n");

        // ===== GENERICS DASAR =====
        System.out.println("=== GENERICS DASAR ===");

        ArrayList rawList = new ArrayList(); // tanpa generics
        rawList.add("Teks");
        rawList.add(123);
        rawList.add(45.6);

        ArrayList<String> listString = new ArrayList<>();
        listString.add("Satu");
        listString.add("Dua");

        ArrayList<Double> listDouble = new ArrayList<>();
        listDouble.add(3.14);
        listDouble.add(2.71);

        System.out.println("RawList: " + rawList);
        System.out.println("List String: " + listString);
        System.out.println("List Double: " + listDouble + "\n");

        // ===== OPERASI CRUD PADA ARRAYLIST =====
        System.out.println("=== OPERASI CRUD PADA ARRAYLIST ===");
        ArrayList<String> daftarMahasiswa = new ArrayList<>();

        // Create
        daftarMahasiswa.add("Budi");
        daftarMahasiswa.add("Ani");
        daftarMahasiswa.add("Siti");
        daftarMahasiswa.add("Rudi");
        daftarMahasiswa.add("Joko");
        daftarMahasiswa.add(2, "Agus");

        System.out.println("Daftar mahasiswa: " + daftarMahasiswa);

        // Read
        System.out.println("Mahasiswa pertama: " + daftarMahasiswa.get(0));
        System.out.println("Mahasiswa terakhir: " + daftarMahasiswa.get(daftarMahasiswa.size() - 1));
        System.out.println("Apakah ada 'Siti'? " + daftarMahasiswa.contains("Siti"));
        System.out.println("Index 'Rudi': " + daftarMahasiswa.indexOf("Rudi"));
        System.out.println("Jumlah mahasiswa: " + daftarMahasiswa.size());

        // Update
        daftarMahasiswa.set(1, "Ani Updated");
        System.out.println("Setelah update: " + daftarMahasiswa);

        // Delete
        daftarMahasiswa.remove(0);
        daftarMahasiswa.remove("Siti");
        System.out.println("Setelah hapus: " + daftarMahasiswa);
        daftarMahasiswa.clear();
        System.out.println("Apakah kosong? " + daftarMahasiswa.isEmpty() + "\n");

        // ===== ITERASI ARRAYLIST =====
        System.out.println("=== ITERASI ARRAYLIST ===");
        ArrayList<Integer> angka = new ArrayList<>();
        Collections.addAll(angka, 10, 20, 30, 40, 50);

        System.out.print("For loop: ");
        for (int i = 0; i < angka.size(); i++) System.out.print(angka.get(i) + " ");
        System.out.println();

        System.out.print("For-each: ");
        for (int a : angka) System.out.print(a + " ");
        System.out.println();

        System.out.print("While: ");
        int idx = 0;
        while (idx < angka.size()) {
            System.out.print(angka.get(idx) + " ");
            idx++;
        }
        System.out.println();

        System.out.print("Iterator: ");
        Iterator<Integer> it = angka.iterator();
        while (it.hasNext()) System.out.print(it.next() + " ");
        System.out.println("\n");

        // ===== ARRAYLIST DENGAN TIPE DATA KOMPLEKS =====
        System.out.println("=== ARRAYLIST DENGAN TIPE DATA KOMPLEKS ===");
        ArrayList<String[]> dataMahasiswa = new ArrayList<>();
        dataMahasiswa.add(new String[]{"Budi", "123", "Informatika"});
        dataMahasiswa.add(new String[]{"Ani", "124", "Sistem Informasi"});
        dataMahasiswa.add(new String[]{"Rudi", "125", "Teknik Komputer"});

        System.out.println("Nama\tNIM\tJurusan");
        for (String[] mhs : dataMahasiswa) {
            System.out.println(mhs[0] + "\t" + mhs[1] + "\t" + mhs[2]);
        }
        System.out.println();

        // ===== UTILITY METHODS COLLECTIONS =====
        System.out.println("=== UTILITY METHODS COLLECTIONS ===");
        ArrayList<Integer> numbers = new ArrayList<>();
        Collections.addAll(numbers, 64, 34, 25, 12, 22, 11, 90);

        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers);

        Collections.reverse(numbers);
        System.out.println("Reversed: " + numbers);

        Collections.shuffle(numbers);
        System.out.println("Shuffled: " + numbers);

        System.out.println("Max: " + Collections.max(numbers));
        System.out.println("Min: " + Collections.min(numbers));
        System.out.println("Frequency of 22: " + Collections.frequency(numbers, 22) + "\n");

        // ===== SEARCHING DAN SORTING =====
        System.out.println("=== SEARCHING DAN SORTING ===");
        ArrayList<String> buah = new ArrayList<>();
        Collections.addAll(buah, "Apel", "Jeruk", "Mangga", "Pisang", "Anggur");

        Collections.sort(buah);
        System.out.println("Buah sorted: " + buah);

        int idxBinary = Collections.binarySearch(buah, "Mangga");
        System.out.println("Binary search 'Mangga': " + idxBinary);

        int idxLinear = linearSearch(buah, "Pisang");
        System.out.println("Linear search 'Pisang': " + idxLinear + "\n");

        // ===== ARRAYLIST 2D =====
        System.out.println("=== ARRAYLIST 2D ===");
        ArrayList<ArrayList<Integer>> matrix2D = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < i + 2; j++) row.add((i + 1) * (j + 1));
            matrix2D.add(row);
        }
        printMatrix2D(matrix2D);
        System.out.println();

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("=== SKENARIO APLIKASI NYATA ===");
        ArrayList<String[]> daftarBuku = new ArrayList<>();
        daftarBuku.add(new String[]{"Java Dasar", "Andi", "2020", "tersedia"});
        daftarBuku.add(new String[]{"Algoritma", "Budi", "2019", "tersedia"});
        daftarBuku.add(new String[]{"Database", "Citra", "2021", "tersedia"});
        daftarBuku.add(new String[]{"Jaringan", "Dedi", "2022", "tersedia"});
        daftarBuku.add(new String[]{"AI", "Eka", "2023", "tersedia"});

        pinjamBuku(daftarBuku, "Algoritma");
        kembalikanBuku(daftarBuku, "Algoritma");
        String[] bukuDicari = cariBuku(daftarBuku, "Database");
        if (bukuDicari != null) {
            System.out.println("Buku ditemukan: " + bukuDicari[0] + " oleh " + bukuDicari[1]);
        }

        System.out.println("Daftar buku tersedia:");
        for (String[] b : daftarBuku) {
            if (b[3].equals("tersedia")) {
                System.out.println("- " + b[0] + " (" + b[2] + ")");
            }
        }
    }

    // ===== HELPER METHODS =====
    public static void printArrayList(ArrayList<?> list, String title) {
        System.out.println(title + ": " + list);
    }

    public static int linearSearch(ArrayList<String> list, String target) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(target)) return i;
        }
        return -1;
    }

    public static void printMatrix2D(ArrayList<ArrayList<Integer>> matrix) {
        for (ArrayList<Integer> row : matrix) {
            for (int val : row) System.out.print(val + "\t");
            System.out.println();
        }
    }

    public static boolean pinjamBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] b : daftarBuku) {
            if (b[0].equalsIgnoreCase(judul) && b[3].equals("tersedia")) {
                b[3] = "dipinjam";
                return true;
            }
        }
        return false;
    }

    public static boolean kembalikanBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] b : daftarBuku) {
            if (b[0].equalsIgnoreCase(judul) && b[3].equals("dipinjam")) {
                b[3] = "tersedia";
                return true;
            }
        }
        return false;
    }

    public static String[] cariBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] b : daftarBuku) {
            if (b[0].equalsIgnoreCase(judul)) return b;
        }
        return null;
    }

    public static double hitungRataRata(ArrayList<Integer> values) {
        if (values.isEmpty()) return 0.0;
        int sum = 0;
        for (int v : values) sum += v;
        return (double) sum / values.size();
    }
}
