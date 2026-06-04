import java.util.*;

import model.Customer;
import model.RiskCustomer;

public class Day4Demo1 {
  public static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    if (args.length < 1) {
      System.out.println("Usage: Error file! Java Day2Demo6.java <filename>");
      return;
    } else {
      String filename = args[0];
      ArrayList<Customer> customerData = CustomerHelper.getCustomerDataFromCsv(filename);

      if (customerData.size() == 0) {
        return;
      }

      HashMap<String, Integer> summary = new HashMap<>();
      summary.put("Eligible", 0);
      summary.put("Not Eligible", 0);
      summary.put("Manual Review", 0);
      summary.put("***Error Line", 0);

      // HashMap<String, Integer> summary = new HashMap<>(Map.of(
      // "Eligible", 0,
      // "Not Eligible", 0,
      // "Manual Review", 0));

      CustomerHelper.printDecoration();
      System.out.println("Hai, selamat datang di welcome Java");
      CustomerHelper.printDecoration();

      for (Customer customer : customerData) {
        // String status = CustomerHelper.validateCustomerByAgeAndIncome((int)
        // customer.getAge(),
        // (double) customer.getSalary());
        RiskCustomer assessor = new RiskCustomer();
        String decision = assessor.assess(customer);
        CustomerHelper.displayCustomersResult(String.valueOf(customer.getName()), decision);
        CustomerHelper.updateSummary(summary, decision);
      }

      CustomerHelper.printSummary(summary);
    }
  }
}
