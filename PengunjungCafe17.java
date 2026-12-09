public class PengunjungCafe17 {
    static void daftarPengunjung(String... namaPengunjung) {
        // 2a: for-each
        System.out.println("Daftar Nama Pengunjung: ");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static void main(String[] args) {
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");

        // 2b: mengirim array
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);
    }
}