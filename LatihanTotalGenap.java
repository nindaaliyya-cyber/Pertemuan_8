package Pertemuan_8;

public class LatihanTotalGenap {
    public static void main(String[] args) {
        System.out.println("=== TOTAL BILANGAN GENAP 1-20 ===");

        int[] angka = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20};
        int total = 0;

        for (int i = 0; i < angka.length; i++) {

            if (angka[i] < 0) {
                continue; // Lewati angka negatif
            }

            total += angka[i];
            System.out.println("Tambah: " + angka[i] + " → Total: " + total );
            
        }
        System.out.println("---");
        System.out.println("Total akhir:" + " " + total);

    }
}