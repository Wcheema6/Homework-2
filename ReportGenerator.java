import java.util.ArrayList;

public class ReportGenerator {

    public void generateStudentReport(String studentId, StudentManager sm, EnrollmentManager em, CourseManager cm) {
        Student s = sm.findStudent(studentId);
        if (s == null) {
            System.out.println("Student not found: " + studentId);
            return;
        }
        System.out.println("=== Student Report ===");
        System.out.println(s);

        ArrayList<Enrollment> list = em.getEnrollmentsByStudent(studentId);
        if (list.isEmpty()) {
            System.out.println("No enrollments.");
        } else {
            System.out.println("Courses:");
            for (Enrollment e : list) {
                Course c = cm.findCourse(e.getCourseCode());
                System.out.println("- " + e.getCourseCode() + " (" + (c == null ? "?" : c.getCourseName()) + ") Grade=" + e.getGrade());
            }
        }
        System.out.printf("Calculated GPA (from enrollments): %.2f%n", em.calculateStudentGpa(studentId));
    }

    public void generateCourseReport(String courseCode, CourseManager cm, EnrollmentManager em) {
        Course c = cm.findCourse(courseCode);
        if (c == null) {
            System.out.println("Course not found: " + courseCode);
            return;
        }
        System.out.println("=== Course Report ===");
        System.out.println(c);

        ArrayList<Enrollment> list = em.getEnrollmentsByCourse(courseCode);
        System.out.println("Enrollment count: " + list.size());

        double sum = 0.0;
        int graded = 0;
        for (Enrollment e : list) {
            if (e.getGrade() != null) {
                sum += e.getGradePoints();
                graded++;
            }
        }
        double avg = (graded == 0) ? 0.0 : (sum / graded);
        System.out.printf("Average grade points (graded only): %.2f%n", avg);
    }

    public void generateMajorReport(String major, StudentManager sm) {
        System.out.println("=== Major Report: " + major + " ===");
        ArrayList<Student> list = sm.getStudentsByMajor(major);
        for (Student s : list) System.out.println(s);
        System.out.printf("Average GPA (major): %.2f%n", sm.getAverageGpaByMajor(major));
    }

    public void generateHonorRollReport(StudentManager sm, double minGpa) {
        System.out.println("=== Honor Roll (GPA >= " + minGpa + ") ===");
        ArrayList<Student> list = sm.getHonorStudents(minGpa);
        for (Student s : list) System.out.println(s);
        System.out.println("Count: " + list.size());
    }
}