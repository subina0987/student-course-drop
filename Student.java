import java.util.ArrayList;
public class Student {
    private String name;
    private long id;
    private ArrayList<String> courses;
    public Student(String name, long id) {
        this.name = name;
        this.id = id;
        this.courses = new ArrayList<>();
    }
    public void addCourse(String course) {
        courses.add(course);
        System.out.println(course + " added.");
    }
    public void dropCourse(String course) {
        if (courses.contains(course)) {
            courses.remove(course);
            System.out.println(course + " dropped successfully.");
        } else {
            System.out.println("Course not found: " + course);
        }
    }
    public void displayCourses() {
        System.out.println("Courses enrolled by " + name + ": " + courses);
    }
    public static void main(String[] args) {
        Student s1 = new Student("ram", 2117240070315L);

        s1.addCourse("Mathematics");
        s1.addCourse("Java Programming");
        s1.addCourse("Database Systems");
        System.out.println("\nBefore dropping:");
        s1.displayCourses();
        s1.dropCourse("Java Programming");

        System.out.println("\nAfter dropping:");
        s1.displayCourses();

        s1.dropCourse("Physics"); // Trying to drop a course not enrolled
    }
}