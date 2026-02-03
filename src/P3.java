import java.util.Scanner;


public class P3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Starting: ");
        int start = scanner.nextInt();
        System.out.print("Ending: ");
        int end = scanner.nextInt();
        System.out.print("Increment: ");
        int increment = scanner.nextInt();


        if (start > end) {
            System.out.println("Error");
        } else {
            double usd = 1.82;

            System.out.println("US$         S$");
            System.out.println("--------------");
            for (int i = start; i <= end; i += increment) {
                System.out.println(i + "           " + (i * usd));
            }

            System.out.println("US$         S$");
            System.out.println("--------------");
            int j = start;
            while (j<=end) {
                System.out.println(j + "           " + (j * usd));
                j += increment;
            }

            System.out.println("US$         S$");
            System.out.println("--------------");
            int k = start;
            do {
                System.out.println(k + "           " + (k * usd));
                k += increment;
            } while (k + increment <= end + increment && k <= end);



        }
    }


}
