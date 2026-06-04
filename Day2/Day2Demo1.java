import java.util.InputMismatchException;
import java.util.Scanner;

public class Day2Demo1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    try {
      System.out.print("Enter age: ");
      int age = sc.nextInt();
      System.out.println(String.format("Next year: %d", age + 1));
    } catch (InputMismatchException e) {
      System.out.println("Please enter a valid number");
    }

    sc.close();
  }
}