public class RiskCustomer {
  public String assess(Customer customer) {
    String decision = "";
    if (customer.age < 21) {
      decision = "Not Eligible";
    } else if (customer.salary >= 8_000_000) {
      decision = "Eligible";
    } else if (customer.salary >= 3_000_000) {
      decision = "Manual Review";
    } else {
      decision = "Not Eligible";
    }
    return decision;
  }
}
