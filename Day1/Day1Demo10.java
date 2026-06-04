import java.util.Scanner;

public class Day1Demo10 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    // String[] messageToStops = { "t", "n", "tidak", "no" };
    String messageToStops = "t,n,tidak,no";

    while (true) {
      System.out.println("Halo");
      System.out.print("Apakah mau lanjut (y/t)? ");
      String message = sc.nextLine();
      // if (message.equals("t")) {
      // System.out.println("Program berhenti");
      // break;
      // }
      // boolean isValidToSkip = false;
      // for (String messageToSkip : messageToStops) {
      // if (message.toLowerCase().equals(messageToSkip)) {
      // isValidToSkip = true;
      // break;
      // }
      // }

      // if (isValidToSkip) {
      // System.out.println("Program berhenti");
      // break;
      // }

      if (messageToStops.contains(message.toLowerCase())) {
        System.out.println("Program berhenti");
        break;
      }
    }

    sc.close();
  }
}
