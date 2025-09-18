import java.io.File;
import java.util.Scanner;

public class FileInputExample {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("input1.txt"));
        while (sc.hasNextLine()) {
            System.out.println("Read: " + sc.nextLine());
        }
        sc.close();
    }
}
