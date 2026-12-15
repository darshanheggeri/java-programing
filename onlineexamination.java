
import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String usn;
    String name;
    Integer marks;
    Result status;

    void acceptDetails(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int m = sc.nextInt();

        marks = m;

        if (marks == -1) {
            status = Result.ABSENT;
        } else if (marks >= 40) {
            status = Result.PASS;
        } else {
            status = Result.FAIL;
        }
    }

    void displayDetails() {
        int m = marks;

        System.out.println("\n----- Examination Result -----");
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + m);
        System.out.println("Result: " + status);
    }
}

public class OnlineExam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        s.acceptDetails(sc);
        s.displayDetails();

        sc.close();
    }
}
