package Array_String_StringBuilder;
public class HapusSpasi {
    public static void main(String[] args) {
        String kalimatAsli = "Belajar Pemrograman Java Sangat Seru";
        StringBuilder sb = new StringBuilder(kalimatAsli);
        for (int i = sb.length() - 1; i >= 0; i--) {
            if (sb.charAt(i) == ' ') {
                sb.deleteCharAt(i);
            }
        }
        System.out.println("Kalimat Asli : " + kalimatAsli);
        System.out.println("Hasil        : " + sb.toString());
    }
}
