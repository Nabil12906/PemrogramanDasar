package Array_String_StringBuilder;
public class BandingkanWaktu {
    public static void main(String[] args) {
        int jumlahLoop = 100000;
        long startTimeString = System.nanoTime();
        String str = "";
        for (int i = 0; i < jumlahLoop; i++) {
            str += i; 
        }
        long endTimeString = System.nanoTime();
        long durasiString = endTimeString - startTimeString;
        long startTimeSB = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < jumlahLoop; i++) {
            sb.append(i); 
        }
        long endTimeSB = System.nanoTime();
        long durasiSB = endTimeSB - startTimeSB;
        System.out.println("--- Hasil Pengujian (100.000 Angka) ---");
        System.out.println("Waktu String (+=)           : " + (durasiString / 1_000_000.0) + " ms (" + durasiString + " ns)");
        System.out.println("Waktu StringBuilder (append): " + (durasiSB / 1_000_000.0) + " ms (" + durasiSB + " ns)");
        System.out.println("\nKesimpulan: StringBuilder jauh lebih cepat karena bersifat mutable (dapat diubah langsung tanpa alokasi memori berulang).");
    }
}
