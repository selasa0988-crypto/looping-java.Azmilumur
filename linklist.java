import java.util.LinkedList;

public class linklist {

    public static void main(String[] args) {
        // Membuat objek LinkedList bertipe String untuk menyimpan nama-nama siswa
        LinkedList<String> siswa = new LinkedList<String>();

        siswa.add("Rizki");
        siswa.add("Bagas");
        siswa.add("Dimas");
        siswa.addFirst("Azmil"); // addFirst() menyisipkan Azmil ke posisi paling awal (indeks 0)
        siswa.addLast("Fajar");  // addLast() menaruh Fajar di posisi paling ujung

        // Urutan sekarang: Azmil, Rizki, Bagas, Dimas, Fajar

        System.out.println("Data paling awal:");
        System.out.println(siswa.getFirst()); // getFirst() mengembalikan elemen pertama -> Azmil

        System.out.println("Data paling akhir:");
        System.out.println(siswa.getLast());  // getLast() mengembalikan elemen terakhir -> Fajar

        System.out.println("Data pada indeks ke-2:");
        System.out.println(siswa.get(2));     // indeks dihitung dari 0, jadi indeks 2 -> Bagas

        System.out.println("Banyaknya data:");
        System.out.println(siswa.size());     // size() menghitung total elemen -> 5

        System.out.println();
        System.out.println("Daftar seluruh siswa:");
        for (String nama : siswa) { // perulangan for-each, membaca elemen satu per satu
            System.out.println(nama);
        }

        System.out.println();
        System.out.println("Menghapus data pada indeks ke-3...");
        siswa.remove(3); // Dimas terhapus, lalu Fajar bergeser maju ke indeks 3

        System.out.println();
        System.out.println("Daftar siswa setelah dihapus:");
        for (String nama : siswa) {
            System.out.println(nama);
        }

        System.out.println();
        System.out.println("Mengubah data pada indeks ke-3...");
        siswa.set(3, "Hafiz"); // set() menimpa isi indeks 3, Fajar diganti Hafiz

        System.out.println();
        System.out.println("Daftar siswa setelah diubah:");
        for (String nama : siswa) {
            System.out.println(nama);
        }

        System.out.println();
        System.out.println("Mengosongkan seluruh data...");
        siswa.clear(); // clear() membuang semua elemen sehingga list kosong
        System.out.println("Jumlah data sekarang: " + siswa.size()); // hasilnya 0
    }
}

/*
 * Kapan memilih ArrayList dan kapan memilih LinkedList?
 *
 * ArrayList
 * - Isinya disimpan dalam array yang berurutan di memori.
 * - Cocok kalau program lebih sering MEMBACA data lewat indeks, misalnya get(100),
 *   karena posisinya bisa langsung dihitung tanpa harus menelusuri elemen lain.
 * - Kurang efisien kalau sering menyisipkan/menghapus di awal atau tengah,
 *   sebab elemen-elemen sesudahnya harus digeser satu per satu.
 *
 * LinkedList
 * - Setiap elemen berupa "node" yang saling terhubung lewat penunjuk (pointer)
 *   ke node sebelum dan sesudahnya.
 * - Cocok kalau program sering MENAMBAH atau MENGHAPUS data di bagian depan/belakang,
 *   seperti addFirst(), addLast(), removeFirst(), karena cukup mengubah sambungan node.
 * - Lebih lambat untuk get(indeks), karena harus berjalan dari ujung list
 *   sampai ke posisi yang dicari.
 *
 * Analogi sederhana:
 * ArrayList itu seperti deretan kursi bernomor di bioskop: mudah langsung ke kursi nomor 10.
 * LinkedList itu seperti barisan orang bergandengan tangan: mudah menyisipkan orang baru,
 * tapi untuk mencari orang ke-10 harus dihitung satu per satu dari depan.
 */
