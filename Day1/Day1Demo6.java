import java.util.Scanner;

public class Day1Demo6 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    // String[] vocals = new String[] { "a", "i", "u", "e", "o" };

    // System.out.print("Huruf: ");
    // String character = sc.nextLine();

    // boolean isVocal = false;
    // for (String vocal : vocals) {
    // if (character.toLowerCase().equals(vocal)) {
    // isVocal = true;
    // break;
    // }
    // }
    // System.out.println(isVocal ? "Vocal" : "Konstanta");

    System.out.print("Masukkan sebuah huruf: ");
    String huruf = sc.nextLine();
    huruf = huruf.substring(0, 1).toLowerCase();
    // char hurufChar = sc.next().charAt(0);

    String vocal = "aiueo";
    System.out.println(vocal.contains(huruf) ? "Vocal" : "Konstanta");

    System.out.println("Hello".substring(0, -1));

    sc.close();
  }
}
