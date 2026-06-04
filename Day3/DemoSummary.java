import java.util.HashMap;

public class DemoSummary {
  public static void main(String[] args) {
    // HashMap<String, Integer> summary = new HashMap<>(Map.of(
    // "Eligible", 0
    // "Not Eligible", 0
    // "Manual Review", 0
    // ));

    HashMap<String, Integer> summary = new HashMap<>();
    summary.put("Eligible", 0);
    summary.put("Not Eligible", 0);
    summary.put("Manual Review", 0);

    // Before
    System.out.println(summary);

    summary.put("Eligible", summary.get("Eligible") + 1);
    // After
    System.out.println(summary);
  }
}
