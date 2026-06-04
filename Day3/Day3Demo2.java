public class Day3Demo2 {
  public static void main(String[] args) {
    Customer customer1 = new Customer("Rina", 24, 8_500_500, 9_000_000);
    System.out.println(customer1.getName());
    customer1.setName("Rinan");
    System.out.println(customer1.getName());
    // System.out.println(customer1.name);
    // System.out.println(customer1.age);
    // System.out.println(customer1.salary);
    customer1.showSummary();
    // double customer1Dbr = customer1.calculateDbr();
    // System.out.println(customer1Dbr);

    RiskCustomer assessor = new RiskCustomer();
    String customer1AssessResult = assessor.assess(customer1);
    // System.out.println(String.format("%s is %s", customer1.name,
    // customer1AssessResult));
  }
}
