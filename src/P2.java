

import java.util.Scanner;

public class P2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Salary: ");
        int salary = scanner.nextInt();
        System.out.print("merit: ");
        int merit = scanner.nextInt();

        String grade = "";

        if (salary >=  700 ) {
            if (salary < 799 && merit < 20) {
                grade = "B";
            } else {
               grade = "A";
            }
        } else if (salary >= 600 ){
            if (salary <= 649 && merit < 10) {
                grade = "C";
            } else {
                grade = "B";
            }
        } else if (salary >= 500) {
            grade = "C";
        }

        System.out.println("Grade : " + grade);



    }
}
