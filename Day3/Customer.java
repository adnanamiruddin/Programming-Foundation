public class Customer {
  private String name;
  
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public int age;
  public double salary;
  public double existingLoan;

  public Customer(String name, int age, double salary, double existingLoan) {
    this.name = name;
    this.age = age;
    this.salary = salary;
    this.existingLoan = existingLoan;
  }

  public void showSummary() {
    System.out.println("=== Data Customer ===");
    System.out.println(String.format("Customer: %s", this.name));
    System.out.println(String.format("Age: %s", this.age));
    System.out.println(String.format("Salary: %s", this.salary));
    System.out.println(String.format("Existing Loan: %s", this.existingLoan));
    System.out.println(String.format("DBR: %f.02%%", this.calculateDbr()));
  }

  public double calculateDbr() {
    double dbr = (this.existingLoan / this.salary) * 100;
    return dbr;
  }
}
