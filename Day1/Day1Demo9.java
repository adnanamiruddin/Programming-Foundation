public class Day1Demo9 {
  public static void main(String[] args) {
    int count = 1;
    while (count <= 5) {
      if (count == 3) {
        count++;
        continue;
      }
      System.out.println(count);
      count++;
    }
  }
}
