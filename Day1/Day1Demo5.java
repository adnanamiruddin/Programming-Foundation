import java.util.Scanner;

public class Day1Demo5 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter your name: ");
    String name = sc.nextLine();
    System.out.print("Enter your age: ");
    int age = sc.nextInt();

    System.out.printf("Name: %s \n", name);
    System.out.printf("Age: %d", age);

    sc.close();
  }
}
