import java.util.ArrayList;

public class GradeManager {
    private ArrayList<Student> students;


    public GradeManager() {
        this.students = new ArrayList<Student>();
    }

    public void addStudent(String name) {
        Student stu = new Student(name);
        students.add(stu);
    }

    public boolean removeStudent(String name) {
        for (Student student: students) {
            if (student.getName().equals(name)) {
                students.remove(student);
            }return true;
        }return false;
    }

    public boolean addGrade(String name, double grade) {
        for (Student student: students) {
            if (student.getName().equals(name)) {
                student.getGrades().add(grade);
                return true;
            }
            }return false;

    }

    public double calculateAverage(Student student) {
        if (student.getGrades().isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (Double grade : student.getGrades()) {
            total += grade;
        }
        return total / student.getGrades().size();
    }


    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student found!");
        }
        for(Student student: students) {

            System.out.println("Student: " + student.getName() + " | Average: " + calculateAverage(student));
        }
    }
}

