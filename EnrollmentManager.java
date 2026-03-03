import java.util.ArrayList;

public class EnrollmentManager {
    private final ArrayList<Enrollment> enrollments;
    private int nextId = 1;

    private final CourseManager courseManager; 

    public EnrollmentManager(CourseManager courseManager) {
        this.enrollments = new ArrayList<>();
        this.courseManager = courseManager;
    }

    public void enrollStudent(String studentId, String courseCode, String semester) {
        if (studentId == null || courseCode == null || semester == null) {
            System.out.println("Invalid enroll request.");
            return;
        }

        Course c = (courseManager == null) ? null : courseManager.findCourse(courseCode);
        if (c == null) {
            System.out.println("Course not found (cannot enroll): " + courseCode);
            return;
        }
        int current = getEnrollmentCount(courseCode);
        if (current >= c.getMaxEnrollment()) {
            System.out.println("Course at capacity. Cannot enroll in " + courseCode);
            return;
        }
        
        for (Enrollment e : enrollments) {
            if (e.getStudentId().equals(studentId) && e.getCourseCode().equals(courseCode)
                    && e.getSemester().equalsIgnoreCase(semester)) {
                System.out.println("Student already enrolled in this course for that semester.");
                return;
            }
        }

        String id = String.format("E%03d", nextId++);
        enrollments.add(new Enrollment(id, studentId, courseCode, semester));
        System.out.println("Enrolled! enrollmentId=" + id);
    }

    public boolean dropEnrollment(String enrollmentId) {
        Enrollment e = findEnrollment(enrollmentId);
        if (e == null) return false;
        return enrollments.remove(e);
    }

    public Enrollment findEnrollment(String enrollmentId) {
        if (enrollmentId == null) return null;
        for (Enrollment e : enrollments) {
            if (e.getEnrollmentId().equals(enrollmentId)) return e;
        }
        return null;
    }

    public ArrayList<Enrollment> getEnrollmentsByStudent(String studentId) {
        ArrayList<Enrollment> out = new ArrayList<>();
        if (studentId == null) return out;
        for (Enrollment e : enrollments) {
            if (e.getStudentId().equals(studentId)) out.add(e);
        }
        return out;
    }

    public ArrayList<Enrollment> getEnrollmentsByCourse(String courseCode) {
        ArrayList<Enrollment> out = new ArrayList<>();
        if (courseCode == null) return out;
        for (Enrollment e : enrollments) {
            if (e.getCourseCode().equals(courseCode)) out.add(e);
        }
        return out;
    }

    public void assignGrade(String enrollmentId, String grade) {
        Enrollment e = findEnrollment(enrollmentId);
        if (e == null) {
            System.out.println("Enrollment not found: " + enrollmentId);
            return;
        }
        if (!isValidGrade(grade)) {
            System.out.println("Invalid grade. Must be A, B, C, D, or F.");
            return;
        }
        e.setGrade(grade.toUpperCase());
    }

    private boolean isValidGrade(String g) {
        if (g == null) return false;
        String x = g.toUpperCase();
        return x.equals("A") || x.equals("B") || x.equals("C") || x.equals("D") || x.equals("F");
    }

    public double calculateStudentGpa(String studentId) {
        ArrayList<Enrollment> list = getEnrollmentsByStudent(studentId);
        double sum = 0.0;
        int counted = 0;

        for (Enrollment e : list) {
            if (e.getGrade() != null) {
                sum += e.getGradePoints();
                counted++;
            }
        }
        if (counted == 0) return 0.0;
        return sum / counted;
    }

    public ArrayList<String> getStudentsInCourse(String courseCode) {
        ArrayList<String> ids = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getCourseCode().equals(courseCode)) {
                if (!ids.contains(e.getStudentId())) ids.add(e.getStudentId());
            }
        }
        return ids;
    }

    public int getEnrollmentCount(String courseCode) {
        return getEnrollmentsByCourse(courseCode).size();
    }

    public void printAllEnrollments() {
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments.");
            return;
        }
        for (Enrollment e : enrollments) System.out.println(e);
    }

    public ArrayList<Enrollment> getAllEnrollmentsCopy() {
        return new ArrayList<>(enrollments);
    }
}