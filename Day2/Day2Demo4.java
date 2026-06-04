import java.util.InputMismatchException;
import java.util.Scanner;

public class Day2Demo4 {
  public static final int MIN_AGE = 21;
  public static final int MIN_INCOME = 3000000;
  public static final int MIN_INCOME_TO_ELIGIBLE = 8000000;

  public static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    printDecoration();
    System.out.println("Hai, selamat datang di welcome");
    printDecoration();

    try {
      while (true) {
        Object[] customerData = inputCustomerData();
        String name = (String) customerData[0];
        int age = (int) customerData[1];
        int incomeInt = (int) customerData[2];

        String status = validateCustomerByAgeAndIncome(age, incomeInt);
        printCustomerResult(name, status);

        if (isNotContinue()) {
          System.out.println("Program berhenti");
          break;
        }
      }
    } catch (InputMismatchException e) {
      printDecoration();
      System.out.println(
          String.format("Input error: %s", e.getMessage() != null ? e.getMessage() : "Masukkan input yang benar!"));
      printDecoration();
      sc.nextLine();
    }

    sc.close();
  }

  public static Object[] inputCustomerData() {
    System.out.print("Enter your name: ");
    String name = sc.nextLine();
    if (!name.matches("^[A-Za-z ]+$")) {
      throw new InputMismatchException("Input nama hanya boleh huruf");
    }
    System.out.print("Enter your age: ");
    int age = sc.nextInt();
    System.out.print("Enter your income: ");
    float income = sc.nextFloat();
    int incomeInt = (int) income;
    return new Object[] { name, age, incomeInt };
  }

  public static String validateCustomerByAgeAndIncome(int age, int income) {
    String status = "Not Eligible";
    if (age >= MIN_AGE) {
      if (income >= MIN_INCOME_TO_ELIGIBLE) {
        status = "Eligible";
      } else if (income >= MIN_INCOME && income <= MIN_INCOME_TO_ELIGIBLE) {
        status = "Manual Review";
      }
    }
    return status;
  }

  public static void printCustomerResult(String name, String status) {
    printDecoration();
    System.out.println(String.format("Hi %s, you are %s", name, status));
    printDecoration();
  }

  public static boolean isNotContinue() {
    String messageToStops = "t,n,tidak,no";

    System.out.print("Apakah mau lanjut (y/t)? ");
    sc.nextLine();
    String message = sc.nextLine();

    if (messageToStops.contains(message.toLowerCase())) {
      return true;
    }
    return false;
  }

  public static void printDecoration() {
    System.out.println("=".repeat(99));
  }
}
