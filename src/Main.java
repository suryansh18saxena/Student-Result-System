import java.util.List;
import java.util.Scanner;

public class Main {
    private static final StudentDAO studentDAO = new StudentDAO();
    private static final ResultDAO resultDAO = new ResultDAO();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> createStudent();
                    case "2" -> listStudents();
                    case "3" -> updateStudent();
                    case "4" -> deleteStudent();
                    case "5" -> addResult();
                    case "6" -> listResults();
                    case "7" -> updateResult();
                    case "8" -> deleteResult();
                    case "9" -> resultsByStudent();
                    case "0" -> { System.out.println("Exiting..."); return; }
                    default -> System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
                e.printStackTrace(System.err);
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Student Result Management ===");
        System.out.println("1. Create Student");
        System.out.println("2. List Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Add Result");
        System.out.println("6. List Results");
        System.out.println("7. Update Result");
        System.out.println("8. Delete Result");
        System.out.println("9. Show Results by Student");
        System.out.println("0. Exit");
        System.out.print("Choice: ");
    }

    private static void createStudent() throws Exception {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Course: ");
        String course = scanner.nextLine();
        Student s = new Student(name, course);
        int id = studentDAO.createStudent(s);
        System.out.println("Created student with id: " + id);
    }

    private static void listStudents() throws Exception {
        List<Student> list = studentDAO.findAll();
        System.out.println("Students:");
        list.forEach(System.out::println);
    }

    private static void updateStudent() throws Exception {
        System.out.print("Student ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        Student s = studentDAO.findById(id);
        if (s == null) { System.out.println("Not found"); return; }
        System.out.print("New name (" + s.getName() + "): ");
        String name = scanner.nextLine(); if (!name.isBlank()) s.setName(name);
        System.out.print("New course (" + s.getCourse() + "): ");
        String course = scanner.nextLine(); if (!course.isBlank()) s.setCourse(course);
        boolean ok = studentDAO.updateStudent(s);
        System.out.println(ok ? "Updated" : "Update failed");
    }

    private static void deleteStudent() throws Exception {
        System.out.print("Student ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        boolean ok = studentDAO.deleteStudent(id);
        System.out.println(ok ? "Deleted" : "Delete failed or not found");
    }

    private static void addResult() throws Exception {
        System.out.print("Student ID: ");
        int sid = Integer.parseInt(scanner.nextLine());
        Student s = studentDAO.findById(sid);
        if (s == null) { System.out.println("Student not found"); return; }
        System.out.print("Marks (0-100): ");
        int marks = Integer.parseInt(scanner.nextLine());
        String grade = GradeUtil.calculateGrade(marks);
        Result r = new Result(sid, marks, grade);
        int id = resultDAO.addResult(r);
        System.out.println("Added result id: " + id + " grade: " + grade);
    }

    private static void listResults() throws Exception {
        List<Result> list = resultDAO.findAll();
        System.out.println("Results:");
        list.forEach(System.out::println);
    }

    private static void updateResult() throws Exception {
        System.out.print("Result ID: ");
        int rid = Integer.parseInt(scanner.nextLine());
        Result r = resultDAO.findById(rid);
        if (r == null) { System.out.println("Not found"); return; }
        System.out.print("New marks (" + r.getMarks() + "): ");
        String marksStr = scanner.nextLine();
        if (!marksStr.isBlank()) {
            int marks = Integer.parseInt(marksStr);
            r.setMarks(marks);
            r.setGrade(GradeUtil.calculateGrade(marks));
        }
        boolean ok = resultDAO.updateResult(r);
        System.out.println(ok ? "Updated" : "Update failed");
    }

    private static void deleteResult() throws Exception {
        System.out.print("Result ID to delete: ");
        int rid = Integer.parseInt(scanner.nextLine());
        boolean ok = resultDAO.deleteResult(rid);
        System.out.println(ok ? "Deleted" : "Delete failed");
    }

    private static void resultsByStudent() throws Exception {
        System.out.print("Student ID: ");
        int sid = Integer.parseInt(scanner.nextLine());
        Student s = studentDAO.findById(sid);
        if (s == null) { System.out.println("Student not found"); return; }
        List<Result> list = resultDAO.findByStudentId(sid);
        System.out.println("Student: " + s);
        list.forEach(System.out::println);
    }
}
