public class Student {
    private int studentId;
    private String name;
    private String course;

    public Student() {}
    public Student(int studentId, String name, String course) {
        this.studentId = studentId; this.name = name; this.course = course;
    }
    public Student(String name, String course) {
        this.name = name; this.course = course;
    }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    @Override
    public String toString() {
        return "Student{id=" + studentId + ", name='" + name + "', course='" + course + "'}";
    }
}
