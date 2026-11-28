package Array_String_StringBuilder;
import java.util.Arrays;
public class CekAnagram {
  public static void main(String[] args) {
        String kata1 = "listen";
        String kata2 = "silent";
        System.out.println("Kata 1: " + kata1);
        System.out.println("Kata 2: " + kata2);
        String k1 = kata1.replaceAll("\\s", "").toLowerCase();
        String k2 = kata2.replaceAll("\\s", "").toLowerCase();
        if (k1.length() != k2.length()) {
            System.out.println("\nHasil: BUKAN Anagram (Panjang kata berbeda)");
        } else {
            char[] arrayChar1 = k1.toCharArray();
            char[] arrayChar2 = k2.toCharArray(); 
            Arrays.sort(arrayChar1);
            Arrays.sort(arrayChar2);
            boolean isAnagram = Arrays.equals(arrayChar1, arrayChar2);
            if (isAnagram) {
                System.out.println("\nHasil: KEDUA KATA ADALAH ANAGRAM!");
            } else {
                System.out.println("\nHasil: BUKAN Anagram (Huruf tidak cocok)");
            }
        }
    }  
}
