import java.util.*;

public class Day3Demo1 {
  public static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    if (args.length < 1) {
      System.out.println("Usage: Java Day2Demo6.java <filename>");
      return;
    } else {
      String filename = args[0];
      List<Map<String, Object>> customerData = CustomerHelper.getCustomerDataFromCsv(filename);

      if (customerData.size() == 0) {
        return;
      }

      CustomerHelper.printDecoration();
      System.out.println("Hai, selamat datang di welcome Java");
      CustomerHelper.printDecoration();

      for (Map<String, Object> customer : customerData) {
        String status = CustomerHelper.validateCustomerByAgeAndIncome((int) customer.get("age"),
            (double) customer.get("salary"));
        CustomerHelper.displayCustomersResult(String.valueOf(customer.get("name")), status);
      }
    }
  }
}
