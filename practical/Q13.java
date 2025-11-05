import java.io.*;

public class Q13 {
// public class FileStreamExample {
    public static void main(String[] args) {
        String byteFile = "note_bytes.dat";
        String charFile = "note_chars.txt";
        String note = "Reminder: Submit assignment by Friday.";

        // ===== Byte Stream Write =====
        try (FileOutputStream fos = new FileOutputStream(byteFile)) {
            fos.write(note.getBytes());
            System.out.println("Note saved using byte stream.");
        } catch (IOException e) {
            System.out.println("Error writing with byte stream: " + e.getMessage());
        }

        // ===== Byte Stream Read =====
        try (FileInputStream fis = new FileInputStream(byteFile)) {
            System.out.print("Reading from byte stream: ");
            int b;
            while ((b = fis.read()) != -1) {
                System.out.print((char) b);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Error reading with byte stream: " + e.getMessage());
        }

        // ===== Character Stream Write =====
        try (FileWriter fw = new FileWriter(charFile)) {
            fw.write(note);
            System.out.println("Note saved using character stream.");
        } catch (IOException e) {
            System.out.println("Error writing with character stream: " + e.getMessage());
        }

        // ===== Character Stream Read =====
        try (FileReader fr = new FileReader(charFile)) {
            System.out.print("Reading from character stream: ");
            int c;
            while ((c = fr.read()) != -1) {
                System.out.print((char) c);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Error reading with character stream: " + e.getMessage());
        }
    }
}
