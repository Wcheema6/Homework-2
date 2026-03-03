public class Enrollment {
    private String enrollmentId;
    private String studentId;
    private String courseCode;
    private String grade;  
    private String semester;

    public Enrollment(String enrollmentId, String studentId, String courseCode, String semester) {
        setEnrollmentId(enrollmentId);
        setStudentId(studentId);
        setCourseCode(courseCode);
        setSemester(semester);
        this.grade = null;
    }

    public String getEnrollmentId() { return enrollmentId; }
    public void setEnrollmentId(String enrollmentId) {
        if (enrollmentId == null || enrollmentId.trim().isEmpty()) throw new IllegalArgumentException("enrollmentId required");
        this.enrollmentId = enrollmentId.trim();
    }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) throw new IllegalArgumentException("studentId required");
        this.studentId = studentId.trim();
    }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) throw new IllegalArgumentException("courseCode required");
        this.courseCode = courseCode.trim();
    }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public String getSemester() { return semester; }
    public void setSemester(String semester) {
        if (semester == null || semester.trim().isEmpty()) throw new IllegalArgumentException("semester required");
        this.semester = semester.trim();
    }

    public double getGradePoints() {
        if (grade == null) return 0.0;
        switch (grade.toUpperCase()) {
            case "A": return 4.0;
            case "B": return 3.0;
            case "C": return 2.0;
            case "D": return 1.0;
            case "F": return 0.0;
            default:  return 0.0;
        }
    }

    public boolean isPassing() {
        if (grade == null) return false;
        String g = grade.toUpperCase();
        return g.equals("A") || g.equals("B") || g.equals("C") || g.equals("D");
    }

    @Override
    public String toString() {
        return String.format("Enrollment{id='%s', student='%s', course='%s', semester='%s', grade='%s'}",
                enrollmentId, studentId, courseCode, semester, grade);
    }
}