import java.util.Scanner;

public class Day1Demo7 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    final int MIN_AGE = 21;
    final int MIN_INCOME = 3000000;

    System.out.print("Enter your name: ");
    String name = sc.nextLine();
    System.out.print("Enter your age: ");
    int age = sc.nextInt();
    System.out.print("Enter your income: ");
    float income = sc.nextFloat();
    int incomeInt = (int) income;

    boolean isEligible = false;
    if (age >= MIN_AGE && incomeInt >= MIN_INCOME) {
      isEligible = true;
    }

    System.out.println(
        isEligible ? String.format("Hi %s, you are eligible", name)
            : String.format("Hi %s, sorry you are not eligible", name));

    sc.close();
  }
}
