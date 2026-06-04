import java.util.Scanner;

public class Day1Demo12 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    final int MIN_AGE = 21;
    final int MIN_INCOME = 3000000;
    final int MIN_INCOME_TO_ELIGIBLE = 8000000;

    String messageToStops = "t,n,tidak,no";

    System.out.println("=".repeat(99));
    System.out.println("Hai, selamat datang di welcome");
    System.out.println("=".repeat(99));
    while (true) {
      System.out.print("Enter your name: ");
      String name = sc.nextLine();
      System.out.print("Enter your age: ");
      int age = sc.nextInt();
      System.out.print("Enter your income: ");
      float income = sc.nextFloat();
      int incomeInt = (int) income;

      String status = "Not Eligible";
      if (age >= MIN_AGE) {
        if (incomeInt >= MIN_INCOME_TO_ELIGIBLE) {
          status = "Eligible";
        } else if (incomeInt >= MIN_INCOME && incomeInt <= MIN_INCOME_TO_ELIGIBLE) {
          status = "Manual Review";
        } else {
          status = "Not Eligible";
        }
      }

      System.out.println("=".repeat(99));
      System.out.println(String.format("Hi %s, you are %s", name, status));
      System.out.println("=".repeat(99));

      System.out.print("Apakah mau lanjut (y/t)? ");
      sc.nextLine();
      String message = sc.nextLine();

      if (messageToStops.contains(message.toLowerCase())) {
        System.out.println("Program berhenti");
        break;
      }
    }

    sc.close();
  }
}
