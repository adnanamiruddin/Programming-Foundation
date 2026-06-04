import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
// import java.util.HashMap;
import java.util.InputMismatchException;
// import java.util.Map;
import java.util.Scanner;

import model.Customer;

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

  // public static String validateCustomerByAgeAndIncome(int age, double income) {
  // String status = "Not Eligible";
  // if (age >= MIN_AGE) {
  // if (income >= MIN_INCOME_TO_ELIGIBLE) {
  // status = "Eligible";
  // } else if (income >= MIN_INCOME && income <= MIN_INCOME_TO_ELIGIBLE) {
  // status = "Manual Review";
  // }
  // }

  // if (age == -1 || income == -1) {
  // status = "***Error Line";
  // }

  // return status;
  // }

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

  public static ArrayList<Customer> getCustomerDataFromCsv(String fileName) {
    ArrayList<Customer> customerData = new ArrayList<>();

    try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
      String line;
      // Skip header
      reader.readLine();

      while ((line = reader.readLine()) != null) {
        String[] customerPerLine = line.split(",");
        String name = customerPerLine[0];
        int age;
        double salary;
        try {
          age = Integer.parseInt(customerPerLine[1]);
          salary = Double.parseDouble(customerPerLine[2]);
        } catch (Exception e) {
          age = -1;
          salary = -1;
        }
        Customer customer = new Customer(name, age, salary);
        customerData.add(customer);
      }
    } catch (IOException e) {
      System.out.println(String.format("File not found: %s", fileName));
    } catch (Exception e) {
      System.out.println("Internal error");
    }

    return customerData;
  }

  public static void displayCustomersResult(String name, String status) {
    System.out.println(String.format("Name: %s -> %s", name, status));
  }

  public static void printSummary(HashMap<String, Integer> summary) {
    printDecoration();
    System.out.println("Summary:");
    System.out.println(summary);
  }

  public static void updateSummary(HashMap<String, Integer> summary, String decision) {
    summary.put(decision, summary.get(decision) + 1);
  }

  public static void printDecoration() {
    System.out.println("=".repeat(99));
  }
}
