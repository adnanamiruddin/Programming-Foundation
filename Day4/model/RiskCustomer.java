package model;

public class RiskCustomer {
  public static final int MIN_AGE = 21;
  public static final int MIN_INCOME = 3000000;
  public static final int MIN_INCOME_TO_ELIGIBLE = 8000000;

  public String assess(Customer customer) {
    String decision = "Not Eligible";
    if (customer.getAge() >= MIN_AGE) {
      if (customer.getSalary() >= MIN_INCOME_TO_ELIGIBLE) {
        decision = "Eligible";
      } else if (customer.getSalary() >= MIN_INCOME && customer.getSalary() <= MIN_INCOME_TO_ELIGIBLE) {
        decision = "Manual Review";
      }
    }

    if (customer.getAge() == -1 || customer.getSalary() == -1) {
      decision = "***Error Line";
    }

    return decision;
  }
}
