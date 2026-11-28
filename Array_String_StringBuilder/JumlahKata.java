package Array_String_StringBuilder;
public class JumlahKata {
  public static void main(String[] args) {
        String kalimat = "Belajar pemrograman Java itu sangat menyenangkan";
        System.out.println("Kalimat: \"" + kalimat + "\"");
        String[] kumpulanKata = kalimat.trim().split("\\s+");
        int jumlahKata = kumpulanKata.length;
        if (kalimat.trim().isEmpty()) {
            jumlahKata = 0;
        }
        System.out.println("Jumlah kata: " + jumlahKata);
    }  
}
