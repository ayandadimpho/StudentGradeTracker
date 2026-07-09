import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        GradeManager gradeManager = new GradeManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("--- Student Grade Tracker ---");
            System.out.println("1. Add student");
            System.out.println("2. Remove student");
            System.out.println("3. Add Grade");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.println("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice) {
                case 1:
                    System.out.println("Enter student name: ");
                    String name = scanner.nextLine();
                    gradeManager.addStudent(name);
                    System.out.println(name +" successfully added");
                    break;

                case 2:
                    System.out.println("Enter student name: ");
                    String n = scanner.nextLine();
                    boolean removed = gradeManager.removeStudent(n);
                    if (removed) {
                        System.out.println(n + " removed successfully!");
                    }
                    else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 3:
                    System.out.println("What is the student's name: ");
                    String studentName = scanner.nextLine();
                    System.out.println("What is the student's grade: ");
                    double grade = scanner.nextDouble();
                    scanner.nextLine();

                    boolean status = gradeManager.addGrade(studentName, grade);
                    if (status) {
                        System.out.println(studentName +"'s  grade added!");
                    }
                    else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    gradeManager.displayAllStudents();
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }


}
