import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Day1Demo13 {
  public static void main(String[] args) {
    // try {
    // // Buka file
    // File file = new File("data.txt");
    // // Baca file
    // Scanner reader = new Scanner(file);
    // // Tampilkan
    // while (reader.hasNextLine()) {
    // String line = reader.nextLine();
    // System.out.println(line);
    // }
    // // Tutup file
    // reader.close();
    // } catch (FileNotFoundException e) {
    // System.out.println("File tidak ditemukan");
    // }

    // try {
    // // Write file
    // FileWriter writer = new FileWriter("data2.txt");
    // // Tulis
    // writer.write("Halo...\n");
    // writer.write("Halo juga...\n");
    // // Tutup file
    // writer.close();
    // } catch (IOException e) {
    // System.out.println("Ada error write file");
    // }

    try {
      // Append file
      FileWriter writer = new FileWriter("data2.txt", true);
      // Tulis
      writer.write("Tambah baris baru\n");
      // Tutup file
      writer.close();
    } catch (IOException e) {
      System.out.println("Ada error write file");
    }
  }
}
