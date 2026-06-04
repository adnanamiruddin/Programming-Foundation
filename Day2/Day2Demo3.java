public class Day2Demo3 {
  public static final int MIN_AGE = 21;

  public static void main(String[] args) {
    System.out.println(checkAge(19));
    System.out.println(checkAge(25));
  }

  public static String checkAge(int age) {
    if (age >= MIN_AGE) {
      return "Eligible by age";
    } else {
      return "Not eligible by age";
    }
  }
}
