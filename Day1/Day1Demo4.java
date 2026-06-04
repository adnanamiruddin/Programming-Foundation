public class Day1Demo4 {
  public static void main(String[] args) {
    int age = 22;
    final int MIN_AGE = 21;

    // if (age >= MIN_AGE) {
    // System.out.println("Eligible by age");
    // } else {
    // System.out.println("Not eligible by age");
    // }

    String result = age >= MIN_AGE ? "Eligible by age" : "Not eligible by age";
    System.out.println(result);
  }
}
