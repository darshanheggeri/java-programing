
import java.util.*;

class Student {
    String usn, name, branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Branch: " + branch);
        System.out.println("CGPA: " + cgpa);
    }
}

public class Main4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();

        int choice;

        do {
            System.out.println("\n1. Register Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Display All Students");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        System.out.println("USN already registered");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();

                    Student s = new Student(usn, name, branch, cgpa);

                    students.add(s);
                    map.put(usn, s);

                    System.out.println("Student registered successfully");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        map.get(usn).display();
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No student records available");
                    } else {
                        for (Student st : students) {
                            st.display();
                            System.out.println("----------------");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);

        sc.close();
    }
}
