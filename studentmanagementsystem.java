
import java.util.Scanner;

public class StudentManagementSystem {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String name, regNo, course;

        System.out.print("Enter student name: ");
        name = input.nextLine();

        System.out.print("Enter registration number: ");
        regNo = input.nextLine();

        System.out.print("Enter course: ");
        course = input.nextLine();

        System.out.println("\n--- STUDENT DETAILS ---");
        System.out.println("Name: " + name);
        System.out.println("Registration Number: " + regNo);
        System.out.println("Course: " + course);

        input.close();
    }
}
