import java.util.InputMismatchException;
import java.util.Scanner;

public class Day2Demo5 {
  public static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    CustomerHelper.printDecoration();
    System.out.println("Hai, selamat datang di welcome");
    CustomerHelper.printDecoration();

    try {
      while (true) {
        Object[] customerData = CustomerHelper.inputCustomerData();
        String name = (String) customerData[0];
        int age = (int) customerData[1];
        int incomeInt = (int) customerData[2];

        String status = CustomerHelper.validateCustomerByAgeAndIncome(age, incomeInt);
        CustomerHelper.printCustomerResult(name, status);

        if (CustomerHelper.isNotContinue()) {
          System.out.println("Program berhenti");
          break;
        }
      }
    } catch (InputMismatchException e) {
      CustomerHelper.printDecoration();
      System.out.println(
          String.format("Input error: %s", e.getMessage() != null ? e.getMessage() : "Masukkan input yang benar!"));
      CustomerHelper.printDecoration();
      sc.nextLine();
    }

    sc.close();
  }
}
