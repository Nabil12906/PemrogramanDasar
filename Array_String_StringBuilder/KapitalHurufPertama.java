package Array_String_StringBuilder;
public class KapitalHurufPertama {
    public static void main(String[] args) {
        String kalimat = "belajar pemrograman java itu sangat menyenangkan";
        System.out.println("Kalimat asli: " + kalimat);
        String[] kumpulanKata = kalimat.split(" ");
        String hasil = "";
        for (String kata : kumpulanKata) {
            if (kata.length() > 0) {
               
                String hurufPertama = kata.substring(0, 1).toUpperCase();
                
                
                String sisaHuruf = kata.substring(1).toLowerCase();
                
                
                hasil += hurufPertama + sisaHuruf + " ";
            }
        }
        hasil = hasil.trim();
        System.out.println("Hasil       : " + hasil);
    }
}
