
import java.util.Scanner;

public class P4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("height: ");
        int height = scanner.nextInt();

        if (height <= 0  ) {
            System.out.println("Error");
        } else {
            String line = "";
            for (int i = 1; i <= height; i+=1) {
                if (i % 2 != 0) {
                    line = "AA" + line;
                } else {
                    line = "BB" + line;
                }

                System.out.println(line);
            }
        }



    }



}
