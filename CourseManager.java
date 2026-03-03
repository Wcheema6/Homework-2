import java.util.ArrayList;

public class CourseManager {
    private final ArrayList<Course> courses;

    public CourseManager() {
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        if (course == null) {
            System.out.println("Cannot add null course.");
            return;
        }
        if (findCourse(course.getCourseCode()) != null) {
            System.out.println("Duplicate courseCode. Not adding: " + course.getCourseCode());
            return;
        }
        courses.add(course);
    }

    public Course findCourse(String courseCode) {
        if (courseCode == null) return null;
        for (Course c : courses) {
            if (c.getCourseCode().equals(courseCode)) return c;
        }
        return null;
    }

    public ArrayList<Course> getCoursesByInstructor(String instructor) {
        ArrayList<Course> out = new ArrayList<>();
        if (instructor == null) return out;
        for (Course c : courses) {
            if (c.getInstructor().equalsIgnoreCase(instructor)) out.add(c);
        }
        return out;
    }
    
    public ArrayList<Course> getAvailableCourses(String studentId, StudentManager sm, EnrollmentManager em) {
        ArrayList<Course> out = new ArrayList<>();
        if (studentId == null || sm == null || em == null) return out;
        if (sm.findStudent(studentId) == null) return out;

        ArrayList<Enrollment> my = em.getEnrollmentsByStudent(studentId);

        for (Course c : courses) {
            boolean alreadyEnrolled = false;
            for (Enrollment e : my) {
                if (e.getCourseCode().equals(c.getCourseCode())) {
                    alreadyEnrolled = true;
                    break;
                }
            }
            if (alreadyEnrolled) continue;

            boolean prereqsMet = true;
            for (String pre : c.getPrerequisites()) {
                boolean passed = false;
                for (Enrollment e : my) {
                    if (e.getCourseCode().equals(pre) && e.isPassing()) {
                        passed = true;
                        break;
                    }
                }
                if (!passed) {
                    prereqsMet = false;
                    break;
                }
            }
            if (prereqsMet) out.add(c);
        }
        return out;
    }

    public void printAllCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses.");
            return;
        }
        for (Course c : courses) System.out.println(c);
    }

    public int getTotalCourses() {
        return courses.size();
    }

    public ArrayList<Course> getAllCoursesCopy() {
        return new ArrayList<>(courses);
    }
}