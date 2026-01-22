
public class Course {

    String courseName;
    int enrollments;

    static int maxCapacty = 100;

    String[] enrolledStudents;

    Course(String courseName) {
        this.courseName = courseName;
        enrollments = 0;
        this.enrolledStudents = new String[maxCapacty];
    }

    static void setMaxCapacity(int maxCapacty) {
        Course.maxCapacty = maxCapacty;
    }

    void enrollStudents(String studentName) {
        enrolledStudents[enrollments] = studentName;
        enrollments++;
    }

    void unenrollStudents(String studentName) {
        System.out.println("Student Removed");
        enrollments--;
    }

}
