import java.util.ArrayList;
import java.util.Arrays;

public class BigO {
  public static void main(String[] args) {
    ArrayList<String> applicants = new ArrayList<>(Arrays.asList("Rina", "Budi", "Andi", "Sari"));
    // applicants.addAll(Arrays.asList("Rina", "Budi", "Andi", "Sari"));

    ArrayList<String> existingLoans = new ArrayList<>();
    existingLoans.addAll(Arrays.asList("Budi", "Budi", "Sari"));

    for (String apl : applicants) {
      boolean isHasExistingLoans = false;
      for (String exl : existingLoans) {
        if (apl.equals(exl)) {
          isHasExistingLoans = true;
          break;
        }
      }

      if (isHasExistingLoans) {
        System.out.println(String.format("%s (punya existing loan) --> Manual Review", apl));
      } else {
        System.out.println(String.format("%s (tidak punya existing loan) --> Normal", apl));
      }
    }
  }
}
