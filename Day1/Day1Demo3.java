public class Day1Demo3 {
  public static void main(String[] args) {
    int age = 22;
    int salary = 4000000;

    final int MIN_AGE = 21;
    final int MIN_SALARY = 3000000;

    System.out.println(age >= MIN_AGE);
    System.out.println(salary >= MIN_SALARY);
    // Perhatikan di Java, "and" --> &&
    System.out.println(age >= MIN_AGE && salary >= MIN_SALARY);
  }
}