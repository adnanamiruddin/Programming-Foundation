import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class CustomerHelper {
  public static final int MIN_AGE = 21;
  public static final int MIN_INCOME = 3000000;
  public static final int MIN_INCOME_TO_ELIGIBLE = 8000000;

  public static Scanner sc = new Scanner(System.in);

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

  public static List<Map<String, Object>> getCustomerDataFromCsv(String fileName) {
    List<Map<String, Object>> customerData = new ArrayList<>();

    try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

      String line;
      // Skip header
      reader.readLine();

      while ((line = reader.readLine()) != null) {
        String[] customerPerLine = line.split(",");
        Map<String, Object> customer = new HashMap<>();
        customer.put("name", customerPerLine[0]);
        customer.put("age", Integer.parseInt(customerPerLine[1]));
        customer.put("salary", Integer.parseInt(customerPerLine[2]));
        customerData.add(customer);
      }
    } catch (IOException e) {
      System.out.println(String.format("File not found: %s", fileName));
    }

    return customerData;
  }

  public static void displayCustomersResult(String name, String status) {
    System.out.println(String.format("Name: %s -> %s", name, status));
  }

  public static void printDecoration() {
    System.out.println("=".repeat(99));
  }
}
